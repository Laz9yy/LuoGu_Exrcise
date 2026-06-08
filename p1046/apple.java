package LuoGu_Exrcise.p1046;
import java.util.Scanner;
public class apple {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] high=new int[10];
        int apples=0;
        for(int i=0;i<10;i++){
            high[i]=sc.nextInt();
        }
        int max=sc.nextInt();
        for(int i=0;i<10;i++){
            if(high[i]<=max+30){
                apples++;
            }
        }
        System.out.println(apples);
        sc.close();
    }
}
