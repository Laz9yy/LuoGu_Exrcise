package LuoGu_Exrcise.p1035;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        double s=0;
        int n=1;
        while (s<=k) {
            s+=1.0/n;
            n++;
        }
        System.out.println(n-1);
        sc.close();
    }
}
