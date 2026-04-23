package strimg;

import static java.lang.Math.sqrt;

public class shortest {
    public static float getdistanca(String path){
        int x=0;
        int y=0;
        for (int i=0;i<path.length();i++){
            char dir=path.charAt(i);
            if (dir=='s'){
                y--;
            }
            else if (dir=='n')
            {
                y++;
            }
            else if (dir=='w') {
                x--;

            }
            else{
                x++;
            }
        }
        int x2=x*x;
        int y2=y*y;
        return (float)sqrt(x2+y2);

    }
    public static void main(String[] args) {
        String path="wneenesennn";
        System.out.println(getdistanca(path));

    }
}
