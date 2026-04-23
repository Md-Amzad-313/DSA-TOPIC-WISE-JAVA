package leetcode;

public class twosum {
    public static void main(String[] args) {
        int []num ={1,2,3,4,5,6,7,8};
        int target=8;
        for(int i=0;i<num.length;i++){
           for(int j=i;j<num.length;j++){
               if(num[i]+num[j]==target){
                   System.out.println("the value of i is "+i +","+ j);
               }
           }
        }

    }
}
