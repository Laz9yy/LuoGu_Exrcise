package LuoGu_Exrcise.p1055;
import java.util.Scanner;
public class bookCode {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String code=sc.next();
        int[] num=new int[10];
        int p=0;
        int sum=0;
        char ch='X';
        for(int i=0;i<13;i++){
            if(i!=1&&i!=5&&i!=11){
                char temp=code.charAt(i);
                if(temp!='X'){
                    num[p]=temp-'0';
                    p++;
                }else num[9]=10;
            }
        }
        for(p=0;p<9;p++){
            sum+=num[p]*(p+1);
        }
        if(sum%11==num[9]){
            System.out.println("Right");
        }else{
            String str=code.substring(0,12);
            char temp;
            if(sum%11!=10){
                temp=(char)('0'+sum%11);
            }else temp=ch;
            System.out.println(str+temp);
        }
        sc.close();
    }
}
