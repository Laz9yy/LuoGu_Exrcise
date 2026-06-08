package LuoGu_Exrcise.p1125;
import java.util.Scanner;
public class Main {
    public static boolean zhishu(int num){
        if(num==0||num==1)return false;
        if(num==2)return true;
        for(int i=2;i<num;i++){
            if(num%i==0)return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] character=new int[26];
        String input=sc.next();
        for(int i=0;i<input.length();i++){
            int temp=input.charAt(i)-'a';
            character[temp]++;
        }
        int max=character[0];
        for(int i=0;i<26;i++){
            if(max<=character[i]){
                max=character[i];
            }
        }
        int min=max;
        for(int i=0;i<26;i++){
            if(min>=character[i]&&character[i]!=0){
                min=character[i];
            }
        }
        if(zhishu(max-min)){
            System.out.printf("Lucky Word\n%d",max-min);
        }else{
            System.out.printf("No Answer\n0");
        }
        sc.close();
    }
}
