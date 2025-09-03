import java.util.*;
public class pal {
    public static void main(String[] args) {
        Scanner inp =new Scanner(System.in);
        int no=inp.nextInt();
        int checkno=no;
        int revno=0;
        while(no!=0){
           int rem= no%10;
           revno=revno*10+rem;
           no=no/10;
        }
        if(revno==checkno){
            System.out.println("yes a palindrome no");
        }
        else {
            System.out.println("not a palindrome no ");
        }
    }
}
