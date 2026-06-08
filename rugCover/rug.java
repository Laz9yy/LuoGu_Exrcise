package LuoGu_Exrcise.rugCover;
import java.util.Scanner;
public class rug {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int num=sc.nextInt();
        int[][] rug=new int[num][4];
        for(int i=0;i<num;i++){
            for(int j=0;j<4;j++){
                rug[i][j]=sc.nextInt();
            }
        }
        int x=sc.nextInt(),y=sc.nextInt();//数据的输入
        int count=-1;
        for(int i=0;i<num;i++){
            int tempx=rug[i][0]+rug[i][2];
            int tempy=rug[i][1]+rug[i][3];
            if(x>=rug[i][0]&&x<=tempx&&y>=rug[i][1]&&y<=tempy)count=i+1;
        }
       System.out.println(count);
       sc.close();
    }
}
