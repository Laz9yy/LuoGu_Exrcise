package LuoGu_Exrcise.practice;
import java.util.Scanner;
public class crossRiver {
    public static int[][] hrouse(int x,int y){
        int [][]HoursePosition=new int[8][2];
        int a=0,b=0;
        int c=-1,d=1,e=-1,m=2;//c控制x加减e控制y加减
        for(int i=-2;i<=2;i++){
            if(Math.abs(i)==2){
                b=0;
                for(int j=0;j<2;j++){
                  HoursePosition[a][b]=x+c*d;
                  c=c*-1;
                  b++;
                  HoursePosition[a][b]=y+e*m; 
                  a++; 
                }
                e=e*-1;
            }//坐标是2的情况
            if(Math.abs(i)==1){
                b=0;
                for(int j=0;j<2;j++){
                    HoursePosition[a][b]=x+c*m;
                  c=c*-1;
                  b++;
                  HoursePosition[a][b]=y+e*d; 
                  a++; 
                }
                e=e*-1;
            }
        }
        return HoursePosition;
    }//马出现坐标的预测
    public static boolean[][] ban;
    public static int ways=0;
    public static int[] position=new int[4];;
    public static void paths(int x,int y){
        if(x>position[0]||y>position[1]||ban[x][y]){
            return;
        }//这边路走错了 那就回到上一阶 向下走
        if(x<0||y<0)return;
        if(x==position[0]&&y==position[1]){
            ways++;
            return;
        }//找到了就再回去继续找 
        paths(x, y+1);//向右走
        paths(x+1, y);//向下走
    }//递归与回溯 寻找路径
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x,y;
        for(int i=0;i<4;i++){
            position[i]=sc.nextInt();
        }
        int [][]HP=hrouse(position[2],position[3]);//获得马出现的坐标
        ban=new boolean[100][100];//实例化ban这个布尔数组
        for(int i=0;i<8;i++){
            x=HP[i][0];
            y=HP[i][1];
            if(x>=0&&y>=0){
                ban[x][y]=true;
            }//防止出现负数的情况
        }
        paths(0, 0);
        System.out.println(ways);
        sc.close();
    }
}
