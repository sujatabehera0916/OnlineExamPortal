import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Student {

    Scanner sc = new Scanner(System.in);

    public void addStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            String sql = "INSERT INTO student VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, course);

            int i = ps.executeUpdate();

            if(i > 0)
                System.out.println("Student Added Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    public void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM student";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println("-----------------------");
                System.out.println("Student ID : " + rs.getInt(1));
                System.out.println("Name       : " + rs.getString(2));
                System.out.println("Course     : " + rs.getString(3));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}