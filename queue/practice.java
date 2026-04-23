package queue;

public class practice {
    public static class queueA{
        int f=-1;
        int r=-1;
        int size=0;
        int[] arr=new int[6];

        public void add(int val){
            if(r==arr.length-1){
                System.out.println("queue is full   kya kar rahe ho bhai!!!");
                return;
            }
            if(f==-1){
                f=r=0;
                arr[r]=val;
            }
            else{
                arr[++r]=val;
            }
            size++;

        }
        public int remove(){
            if(size==0){
                System.out.println("queue is empty! ");
                return -1;
            }
            f++;
            return arr[f-1];
        }
        public int peek(){
            if(size==0){
                System.out.println("queue is empty!");
            }
            size--;
            return arr[f];
        }
        public void display(){
            if(size==0){
                System.out.println("queue is empty");
            }
            else{
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        queueA q=new queueA();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.display();
        q.remove();
        System.out.println(q.peek());
        q.display();
        q.add(3);
        q.add(4);
        q.display();
        q.add(7);
        q.display();

    }
}
