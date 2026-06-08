package LuoGu_Exrcise.p1017;
import java.util.Scanner;
public class first {
    public static int mi(int num,double input){
       double limit=Math.abs(num);
       int result=1;
       for(int i=2;Math.abs(limit)<=Math.abs(input);i++){  //注意这里的limit也要给绝对值
    
        limit*=num;
        result=i;
          
        }
        return result;
       }//找到最大位数  注意传入进来的数要取绝对值
       public static double squre(int num,int limit){
        double result=num;
        if(limit==0){
            result=1;
        }
        
        for(int i=2;i<=limit;i++){
            result*=num;
            
        }
        return result;
       }//指数函数
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char[] character=new char[36];
        for(int i=0;i<10;i++){
            character[i]=(char)('0'+i);
        }
        for(int i=10;i<36;i++){
            character[i]=(char)('A'+(i-10));
        }//上面这两个循环给出的是每一位上的字符
        double temp=0;
        double input=sc.nextDouble();
        int num=sc.nextInt();
        int weishu=mi(num, input);
        char[] result=new char[weishu];
        for(int i=weishu-1;i>=0;i--){
            for(int j=Math.abs(num)-1;j>=0;j--){
                temp=j*squre(num, i);
                if(Math.abs(temp)<=Math.abs(input)){
                    result[i]=character[j];
                    input=input-temp;
                    //result[i]=character[j];
                    break;
                }
            }
        }
        for(int i=weishu-1;i>=0;i--){
            System.out.printf("%c",result[i]);
        }
        sc.close();
    }
}
