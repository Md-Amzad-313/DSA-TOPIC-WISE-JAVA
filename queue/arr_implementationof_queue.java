package queue;

public class arr_implementationof_queue {

    public static class array{
        int f=-1;
        int r=-1;
        int size=0;
        int[] arr=new int[5];

        public void add(int val){
            if(r==arr.length-1){
                System.out.println("queie is full!!");
                return;
            }
            if(f==-1){
                f=r=0;
                arr[0]=val;
            }
            else{
                arr[++r]=val;
            }
            size++;

        }
        public int remove(){
            if(size==0){
                System.out.println("queue is empty!");
                return -1;
            }
            f++;
            size--;
            return arr[f-1];
        }
        public int peek(){
            if(size==0){
                System.out.println("queue is empty!");
                return -1;
            }
            System.out.println();
            return arr[f];
        }
        public boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
        public void display(){
            if(size==0){
                System.out.println("queue is empty! ");
            }
            else{
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
        }

    }
    public static void main(String[] args) {
        array a=new array();
        a.display();
        System.out.println(a.remove());
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.display();
        System.out.println(a.peek());
        a.remove();
        a.display();

    }
}
