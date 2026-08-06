import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();
        Exam exam = new Exam();
        BatchResult batch = new BatchResult();
        Result result = new Result();

        while(true) {

            System.out.println("\n===== ONLINE EXAM SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Exam");
            System.out.println("4. View Exams");
            System.out.println("5. Batch Insert Result");
            System.out.println("6. View Results");

            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch(ch) {

                case 1:
                    s.addStudent();
                    break;

                case 2:
                    s.viewStudents();
                    break;

                case 3:
                    exam.addExam();
                    break;
                case 4:
                    exam.viewExams();
                    break;

                case 5:
                    batch.addResults();
                    break;

                case 6:
                    result.viewResults();
                    break;

                case 7:
                    System.out.println("Thank You");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        }

    }
}