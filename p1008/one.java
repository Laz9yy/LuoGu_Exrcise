package LuoGu_Exrcise.p1008;

public class one {
    public static boolean injury(int num1,int num2,int num3){
        int[] yu=new int[9];
        yu[0]=num1%100/10;
        yu[1]=num2%100/10;
        yu[2]=num3%100/10;
        yu[3]=num1%10;
        yu[4]=num2%10;
        yu[5]=num3%10;
        yu[6]=num1/100;
        yu[7]=num2/100;
        yu[8]=num3/100;
        int[] num=new int[10];
        for(int i=0;i<9;i++){
            int a=yu[i];
            if(a==0){
                return false;
            }
            if(num[a]==0){
               num[a]++; 
            }else{
                return false;
            }
        }
        return true;
    }
   public static void main(String[] args){
        for(int temp=123;temp<333;temp++){
            if(injury(temp, temp*2, temp*3)){
                System.out.printf("%d %d %d\n",temp,temp*2,temp*3);
            }
        }
    }
}
