import java.util.*;
public class pa {
    public static void main(String[] args) {
        Scanner inp=new Scanner(System.in);
        int n=inp.nextInt();
        int c=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(c+" ");
                c=c+n;
            }
            System.out.println();
        }
    }
}
