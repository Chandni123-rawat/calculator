import java.util.Scanner;
public class arr {
    public static void main(String[] args) {
        Scanner inp=new Scanner(System.in);
        int n=inp.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            if(i%2==0){
                sum+=i;
            }
        }
        System.out.print(sum);
    }
}
