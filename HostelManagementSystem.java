package hostel; 

 

import java.sql.*; 

import java.util.Scanner; 

 

public class HostelManagementSystem { 

 

    static final String URL = "jdbc:mysql://localhost:3306/hostel_db"; 

    static final String USER = "root"; 

    static final String PASS = "your_password"; 

 

    static Connection conn; 

 

    public static void main(String[] args) { 

        try { 

            conn = DriverManager.getConnection(URL, USER, PASS); 

            Scanner sc = new Scanner(System.in); 

 

            while (true) { 

                System.out.println("\n--- HOSTEL MANAGEMENT SYSTEM ---"); 

                System.out.println("1. Add Student"); 

                System.out.println("2. View Students"); 

                System.out.println("3. Add Room"); 

                System.out.println("4. View Rooms"); 

                System.out.println("5. Allocate Room"); 

                System.out.println("6. Exit"); 

 

                System.out.print("Enter choice: "); 

                int ch = sc.nextInt(); 

 

                switch (ch) { 

                    case 1: 

                        addStudent(sc); 

                        break; 

                    case 2: 

                        viewStudents(); 

                        break; 

                    case 3: 

                        addRoom(sc); 

                        break; 

                    case 4: 

                        viewRooms(); 

                        break; 

                    case 5: 

                        allocateRoom(sc); 

                        break; 

                    case 6: 

                        System.out.println("Exiting..."); 

                        conn.close(); 

                        return; 

                    default: 

                        System.out.println("Invalid choice!"); 

                } 

            } 

 

        } catch (Exception e) { 

            e.printStackTrace(); 

        } 

    } 

 

    static void addStudent(Scanner sc) throws SQLException { 

        System.out.print("Enter Name: "); 

        sc.nextLine(); 

        String name = sc.nextLine(); 

 

        System.out.print("Enter Age: "); 

        int age = sc.nextInt(); 

 

        System.out.print("Enter Course: "); 

        sc.nextLine(); 

        String course = sc.nextLine(); 

 

        String query = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)"; 

        PreparedStatement ps = conn.prepareStatement(query); 

 

        ps.setString(1, name); 

        ps.setInt(2, age); 

        ps.setString(3, course); 

 

        ps.executeUpdate(); 

        System.out.println("Student Added Successfully!"); 

    } 

 

    static void viewStudents() throws SQLException { 

        String query = "SELECT * FROM students"; 

        Statement st = conn.createStatement(); 

        ResultSet rs = st.executeQuery(query); 

 

        System.out.println("\n--- STUDENT LIST ---"); 

        while (rs.next()) { 

            System.out.println( 

                rs.getInt("id") + " | " + 

                rs.getString("name") + " | " + 

                rs.getInt("age") + " | " + 

                rs.getString("course") 

            ); 

        } 

    } 

 

    static void addRoom(Scanner sc) throws SQLException { 

        System.out.print("Enter Room Number: "); 

        int roomNo = sc.nextInt(); 

 

        System.out.print("Enter Capacity: "); 

        int cap = sc.nextInt(); 

 

        String query = "INSERT INTO rooms(room_number, capacity, occupied) VALUES (?, ?, 0)"; 

        PreparedStatement ps = conn.prepareStatement(query); 

 

        ps.setInt(1, roomNo); 

        ps.setInt(2, cap); 

 

        ps.executeUpdate(); 

        System.out.println("Room Added Successfully!"); 

    } 

 

    static void viewRooms() throws SQLException { 

        String query = "SELECT * FROM rooms"; 

        Statement st = conn.createStatement(); 

        ResultSet rs = st.executeQuery(query); 

 

        System.out.println("\n--- ROOM LIST ---"); 

        while (rs.next()) { 

            System.out.println( 

                rs.getInt("room_id") + " | Room No: " + 

                rs.getInt("room_number") + " | Capacity: " + 

                rs.getInt("capacity") + " | Occupied: " + 

                rs.getInt("occupied") 

            ); 

        } 

    } 

 

    static void allocateRoom(Scanner sc) throws SQLException { 

        System.out.print("Enter Room ID: "); 

        int roomId = sc.nextInt(); 

 

        String checkQuery = "SELECT capacity, occupied FROM rooms WHERE room_id=?"; 

        PreparedStatement ps1 = conn.prepareStatement(checkQuery); 

        ps1.setInt(1, roomId); 

 

        ResultSet rs = ps1.executeQuery(); 

 

        if (rs.next()) { 

            int capacity = rs.getInt("capacity"); 

            int occupied = rs.getInt("occupied"); 

 

            if (occupied < capacity) { 

                String update = "UPDATE rooms SET occupied = occupied + 1 WHERE room_id=?"; 

                PreparedStatement ps2 = conn.prepareStatement(update); 

                ps2.setInt(1, roomId); 

                ps2.executeUpdate(); 

 

                System.out.println("Room Allocated Successfully!"); 

            } else { 

                System.out.println("Room is Full!"); 

            } 

        } else { 

            System.out.println("Room Not Found!"); 

        } 

    } 

}