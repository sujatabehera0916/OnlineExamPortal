import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Result {

    public void viewResults() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM result";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println("----------------------------");
                System.out.println("Student ID : " + rs.getInt("student_id"));
                System.out.println("Exam ID    : " + rs.getInt("exam_id"));
                System.out.println("Marks      : " + rs.getInt("marks"));
                System.out.println("Grade      : " + rs.getString("grade"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}