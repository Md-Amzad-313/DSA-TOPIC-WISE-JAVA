
import java.util.Scanner;
public class multiarr{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r1,r2,c1,c2,i,j,k,sum;

        System.out.println("enter first matrix row:");
        r1=sc.nextInt();
        System.out.println("enter first matrix col:");
        c1=sc.nextInt();


        System.out.println("enter second matrix row:");
        r2=sc.nextInt();
        System.out.println("enter second matrix col:");
        c2=sc.nextInt();

        if(c1!=r2){
            System.out.println("matrix can not multiple");
        }

        else{
            int a1[][]=new int[r1][c1];
            int a2[][]=new int[r2][c2];
            int result[][]=new int[r1][c2];

            System.out.println("enter element of first matrix:");
            for(i=0;i<r1;i++){
                for(j=0;j<c1;j++){
                    a1[i][j]=sc.nextInt();
                }
            }

            System.out.println("enter element of second matrix:");
            for(i=0;i<r2;i++){
                for(j=0;j<c2;j++){
                    a2[i][j]=sc.nextInt();
                }
            }

            System.out.println("first matrix:");
            for(i=0;i<r1;i++){
                for(j=0;j<c1;j++){
                    System.out.print(a1[i][j]+"\t");
                }
                System.out.println("");
            }

            System.out.println("second matrix:");
            for(i=0;i<r2;i++){
                for(j=0;j<c2;j++){
                    System.out.print(a2[i][j]+"\t");
                }
                System.out.println("");
            }

            for(i=0;i<r1;i++){
                for(j=0;j<c2;j++){
                    sum=0;
                    for(k=0;k<c1;k++){
                        sum+=a1[i][k]*a2[k][j];
                    }
                    result[i][j]=sum;
                }
            }

            System.out.println("resultant matrix:");
            for(i=0;i<r1;i++){
                for(j=0;j<c2;j++){
                    System.out.print(result[i][j]+"\t");
                }
                System.out.println("");
            }
        }
    }
}