package LuoGu_Exrcise.p1089;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int Remain=0,Money_Expect=0,Money_Plus=0;
        for(int i=0;i<12;i++){
            Money_Expect=sc.nextInt();
            Money_Plus=300-Money_Expect+Money_Plus;
            if(Money_Plus>=100){
                Remain=(Money_Plus/100)*100+Remain;
                Money_Plus=Money_Plus%100;
            }
            if(Money_Plus<0){
                System.out.println(-(i+1));
                System.exit(0);
            }
        }
        System.out.println((int)(Remain*1.2)+Money_Plus);
        sc.close();
    }
}
