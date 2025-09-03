import java.util.*;
public class bo {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int no=inp.nextInt();
        int revno=0;
        while(no>0){
            int rem= no% 10;
            revno= revno*10+rem;
            no= no / 10;
        }
        System.out.print(revno);
    }
}
