import java.util.*;
public class emp {
    public static void main(String[] args) {
        Scanner inp=new Scanner(System.in);
        int no=inp.nextInt();
        if(no>0 && no<=100){
            System.out.println(5);
        }
        else if(no>100 && no<=200){
            System.out.println(10);
        }
        else if( no>200 && no<=300){
            System.out.println(15);
        }
    }
}
