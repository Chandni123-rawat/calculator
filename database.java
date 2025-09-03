import java.util.*;
public class database {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.print("Write your name: ");
        String sc = inp.nextLine();

        System.out.print("Take the email: ");
        String em = inp.nextLine();

        System.out.print("Write your id: ");
        int id = inp.nextInt();

        System.out.print("Write your subject marks: ");
        int sb1 = inp.nextInt();
        int sb2 = inp.nextInt();
        int sb3 = inp.nextInt();
        int sb4 = inp.nextInt();
        int sb5 = inp.nextInt();

        System.out.print("Write your phone no.: ");
        long phn = inp.nextLong();

        char grade = 'F';
        int avg = (sb1 + sb2 + sb3 + sb4 + sb5) / 5;
        boolean pass = true;

        if (sb1 < 40 || sb2 < 40 || sb3 < 40 || sb4 < 40 || sb5 < 40 || avg < 40) {
            pass = false;
            grade = 'F';
        }

        if (pass) {
            switch (avg / 10) {
                case 10: 
                case 9: grade = 'A'; break;
                case 8: grade = 'B'; break;
                case 7: grade = 'C'; break;
                case 6: grade = 'D'; break;
                case 5: grade = 'E'; break;
                case 4: grade = 'P'; break;
                default: grade = 'F'; break;
            }
        }

        String passOrNot = pass ? "Pass" : "Fail";
        System.out.println("Name : " + sc);
        System.out.println("Email: " + em);
        System.out.println("Id : " + id);
        System.out.println("Total Score : " + (avg * 5));
        System.out.println("Avg : " + avg);
        System.out.println("Result : " + passOrNot);
        System.out.println("Grade : " + grade);
    }
}

