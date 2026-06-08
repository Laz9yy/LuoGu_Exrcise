package LuoGu_Exrcise.practice;
import java.util.Scanner;
public class Cross {
    public static int[][]hourseBan={{-1,-2},{1,-2},{-1,2},{1,2},{-2,-1},{2,-1},{-2,1},{2,1}};
    public static int[][] hrouse(int x,int y){
        int[][] HoursePosition=new int[8][2];
        for(int i=0;i<8;i++){
            HoursePosition[i][0]=x+hourseBan[i][0];
            HoursePosition[i][1]=y+hourseBan[i][1];
        }
        return HoursePosition;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        int m=sc.nextInt();
        int n=sc.nextInt();
        boolean[][] ban=new boolean[200][200];
        ban[n][m]=true;
        long[][] dp=new long[y+1][x+1];
        int[][] HB;
        HB=hrouse(m, n);
        for(int i=0;i<8;i++){
            int a=HB[i][0];
            int b=HB[i][1];
            if(a>=0&&b>=0)ban[b][a]=true;
        }
        for(int i=0;i<=x;i++){
            if(ban[0][i])break;
            dp[0][i]=1;
        }
        for(int i=0;i<=y;i++){
            if(ban[i][0])break;
            dp[i][0]=1;
        }
        for(int i=1;i<=y;i++){
            for(int j=1;j<=x;j++){
                if(ban[i][j])dp[i][j]=0;
                else{
                    dp[i][j]=dp[i-1][j]+dp[i][j-1];
                }
            }
        }
        System.out.println(dp[y][x]);
        sc.close();
    }
}

