package LuoGu_Exrcise.p1017;
import java.util.Scanner;
public class newWay {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char[] character=new char[36];
        for(int i=0;i<10;i++){
            character[i]=(char)('0'+i);
        }
        for(int i=10;i<36;i++){
            character[i]=(char)('A'+(i-10));
        }//上面这两个循环给出的是每一位上的字符
        int i=0;
        int yu=0;
        int num=sc.nextInt();
        int orgin=num;
        int ji=sc.nextInt();
        char[] result=new char[100];
        if(num==0){
            System.out.printf("0=0(base%d)",ji);
        }
        while(num!=0){
            yu=num%ji;
            num=num/ji;
            if(yu<0){
                yu=yu+Math.abs(ji);
                num+=1;
            }
            result[i]=character[yu];
            i++;
        }
        System.out.printf("%d=",orgin);
        for(int j=i-1;j>=0;j--){
            System.out.printf("%c",result[j]);
        }
        System.out.printf("(base%d)",ji);
        sc.close();
    }
}
