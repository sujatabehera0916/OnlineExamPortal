import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class BatchResult {

    Scanner sc = new Scanner(System.in);

    public void addResults() {

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            // Disable auto commit
            con.setAutoCommit(false);

            String sql = "INSERT INTO result(student_id, exam_id, marks, grade) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("How many student results do you want to insert? ");
            int n = sc.nextInt();

            for(int i = 1; i <= n; i++) {

                System.out.println("\nEnter Result " + i);

                System.out.print("Student ID: ");
                int studentId = sc.nextInt();

                System.out.print("Exam ID: ");
                int examId = sc.nextInt();

                System.out.print("Marks: ");
                int marks = sc.nextInt();

                sc.nextLine();

                System.out.print("Grade: ");
                String grade = sc.nextLine();

                ps.setInt(1, studentId);
                ps.setInt(2, examId);
                ps.setInt(3, marks);
                ps.setString(4, grade);

                // Add to batch
                ps.addBatch();
            }

            // Execute all inserts together
            ps.executeBatch();

            // Save permanently
            con.commit();

            System.out.println("\nAll Results Inserted Successfully.");
            System.out.println("Transaction Committed.");

        } catch (Exception e) {

            try {
                if(con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back.");
                }
            } catch(Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();

        }

    }
}