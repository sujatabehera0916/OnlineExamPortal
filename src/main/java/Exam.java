import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Exam {

    Scanner sc = new Scanner(System.in);

    public void addExam() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Exam ID: ");
            int examId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Total Marks: ");
            int totalMarks = sc.nextInt();

            String sql = "INSERT INTO exam VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, examId);
            ps.setString(2, subject);
            ps.setInt(3, totalMarks);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Exam Added Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewExams() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM exam";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("--------------------------");
                System.out.println("Exam ID      : " + rs.getInt(1));
                System.out.println("Subject      : " + rs.getString(2));
                System.out.println("Total Marks  : " + rs.getInt(3));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}