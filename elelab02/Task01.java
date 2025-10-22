package elelab02;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Task01 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Clg_faculty";
        String user = "root";
        String password = "Root";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            boolean exit = false;

            while (!exit) {
                System.out.println("\n===== HoD Management Menu =====");
                System.out.println("1. Insert HoD");
                System.out.println("2. Update HoD");
                System.out.println("3. Delete HoD");
                System.out.println("4. Display all HoDs");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {

                    case 1:
                        System.out.print("Enter the HoD Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter the HoD Mobile No (or leave empty): ");
                        String hod_mobileno = sc.nextLine();
                        if (hod_mobileno.isEmpty()) hod_mobileno = null;

                        System.out.print("Enter HoD Key (number): ");
                        int hod_key = sc.nextInt();
                        sc.nextLine(); 

                        String insertSQL = "INSERT INTO department_name(hod_name, hod_mobileno, hod_key) VALUES (?,?,?)";
                        PreparedStatement pstmtInsert = con.prepareStatement(insertSQL);
                        pstmtInsert.setString(1, name);
                        pstmtInsert.setString(2, hod_mobileno);
                        pstmtInsert.setInt(3, hod_key);
                        pstmtInsert.executeUpdate();
                        System.out.println("Data inserted successfully!");
                        break;

                    case 2: 
                        System.out.print("Enter HoD Key to update: ");
                        int updateKey = sc.nextInt();
                        sc.nextLine(); 

                        System.out.print("Enter new HoD Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter new HoD Mobile No (or leave empty): ");
                        String newMobile = sc.nextLine();
                        if (newMobile.isEmpty()) newMobile = null;

                        String updateSQL = "UPDATE department_name SET hod_name = ?, hod_mobileno = ? WHERE hod_key = ?";
                        PreparedStatement pstmtUpdate = con.prepareStatement(updateSQL);
                        pstmtUpdate.setString(1, newName);
                        pstmtUpdate.setString(2, newMobile);
                        pstmtUpdate.setInt(3, updateKey);
                        int rowsUpdated = pstmtUpdate.executeUpdate();
                        System.out.println(rowsUpdated + " row(s) updated.");
                        break;

                    case 3: 
                        System.out.print("Enter HoD Key to delete: ");
                        int deleteKey = sc.nextInt();
                        sc.nextLine(); 

                        String deleteSQL = "DELETE FROM department_name WHERE hod_key = ?";
                        PreparedStatement pstmtDelete = con.prepareStatement(deleteSQL);
                        pstmtDelete.setInt(1, deleteKey);
                        int rowsDeleted = pstmtDelete.executeUpdate();
                        System.out.println(rowsDeleted + " row(s) deleted.");
                        break;

                    case 4: 
                        String selectSQL = "SELECT hod_name, COALESCE(hod_mobileno,'0') AS Mobile_NO, hod_key FROM department_name";
                        ResultSet rs = con.createStatement().executeQuery(selectSQL);
                        System.out.println("\nHoD Name | Mobile No | HoD Key");
                        System.out.println("-------------------------------");
                        while (rs.next()) {
                            System.out.println(rs.getString(1) + " | " + rs.getString(2) + " | " + rs.getInt(3));
                        }
                        break;

                    case 5: 
                        exit = true;
                        break;

                    default:
                        System.out.println("Invalid option! Try again.");
                }
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }

        sc.close();
        System.out.println("Program exited.");
    }
}
