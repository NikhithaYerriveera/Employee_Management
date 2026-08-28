import java.sql.*;
import java.util.Scanner;

class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;
    private String email;
    private String phone;

    public Employee(int id, String name, String department, double salary, String email, String phone) {
        this.id = id; this.name = name; this.department = department;
        this.salary = salary; this.email = email; this.phone = phone;
    }
    public Employee(String name, String department, double salary, String email, String phone) {
        this(0, name, department, salary, email, phone);
    }
    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getDepartment(){ return department; }
    public double getSalary(){ return salary; }
    public String getEmail(){ return email; }
    public String getPhone(){ return phone; }
}

class EmployeeDAO {
    public void addEmployee(Employee e) throws SQLException {
        String sql = "INSERT INTO employees(name, department, salary, email, phone) VALUES(?,?,?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1,e.getName()); ps.setString(2,e.getDepartment());
            ps.setDouble(3,e.getSalary()); ps.setString(4,e.getEmail()); ps.setString(5,e.getPhone());
            ps.executeUpdate();
        }
    }

    public void viewAllEmployees() throws SQLException {
        String sql = "SELECT * FROM employees ORDER BY id";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\nID | Name | Department | Salary | Email | Phone");
            System.out.println("---------------------------------------------------------------");
            while(rs.next()) {
                System.out.printf("%d | %s | %s | %.2f | %s | %s%n",
                    rs.getInt("id"), rs.getString("name"), rs.getString("department"),
                    rs.getDouble("salary"), rs.getString("email"), rs.getString("phone"));
            }
        }
    }

    public void searchEmployee(int id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE id=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1,id);
            try(ResultSet rs=ps.executeQuery()) {
                if(rs.next()) {
                    System.out.printf("%nID: %d%nName: %s%nDepartment: %s%nSalary: %.2f%nEmail: %s%nPhone: %s%n",
                        rs.getInt("id"),rs.getString("name"),rs.getString("department"),
                        rs.getDouble("salary"),rs.getString("email"),rs.getString("phone"));
                } else System.out.println("Employee not found.");
            }
        }
    }

    public void updateEmployee(int id, Employee e) throws SQLException {
        String sql = "UPDATE employees SET name=?, department=?, salary=?, email=?, phone=? WHERE id=?";
        try (Connection con=DatabaseConnection.getConnection();
             PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,e.getName()); ps.setString(2,e.getDepartment());
            ps.setDouble(3,e.getSalary()); ps.setString(4,e.getEmail());
            ps.setString(5,e.getPhone()); ps.setInt(6,id);
            int rows=ps.executeUpdate();
            System.out.println(rows > 0 ? "Employee updated successfully." : "Employee not found.");
        }
    }

    public void deleteEmployee(int id) throws SQLException {
        String sql="DELETE FROM employees WHERE id=?";
        try(Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,id);
            int rows=ps.executeUpdate();
            System.out.println(rows > 0 ? "Employee deleted successfully." : "Employee not found.");
        }
    }
}

public class EmployeeManagementSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final EmployeeDAO dao = new EmployeeDAO();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("========================================");

        while(true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice=Integer.parseInt(sc.nextLine());
                switch(choice) {
                    case 1 -> add();
                    case 2 -> dao.viewAllEmployees();
                    case 3 -> dao.searchEmployee(readInt("Enter Employee ID: "));
                    case 4 -> update();
                    case 5 -> dao.deleteEmployee(readInt("Enter Employee ID: "));
                    case 6 -> { System.out.println("Thank you for using EMS."); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void add() throws SQLException {
        Employee e=readEmployee();
        dao.addEmployee(e);
        System.out.println("Employee added successfully.");
    }

    private static void update() throws SQLException {
        int id=readInt("Enter Employee ID to update: ");
        Employee e=readEmployee();
        dao.updateEmployee(id,e);
    }

    private static Employee readEmployee() {
        System.out.print("Name: "); String name=sc.nextLine().trim();
        System.out.print("Department: "); String dept=sc.nextLine().trim();
        double salary=readDouble("Salary: ");
        System.out.print("Email: "); String email=sc.nextLine().trim();
        System.out.print("Phone: "); String phone=sc.nextLine().trim();
        return new Employee(name,dept,salary,email,phone);
    }

    private static int readInt(String prompt) {
        while(true) {
            try { System.out.print(prompt); return Integer.parseInt(sc.nextLine().trim()); }
            catch(NumberFormatException e){ System.out.println("Enter a valid integer."); }
        }
    }

    private static double readDouble(String prompt) {
        while(true) {
            try { System.out.print(prompt); return Double.parseDouble(sc.nextLine().trim()); }
            catch(NumberFormatException e){ System.out.println("Enter a valid salary."); }
        }
    }
}
