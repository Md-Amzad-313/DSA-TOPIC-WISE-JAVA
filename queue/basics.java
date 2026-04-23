package queue;

import java.util.*;

public class basics {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        Queue<Integer> r=new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        while (q.size()!=0){
            r.add(q.remove());
        }
        while (r.size()!=0){

            q.add(r.remove());

        }
        System.out.print(q);

    }
}
