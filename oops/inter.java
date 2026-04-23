package oops;

public class inter {
    public static void main(String[] args) {
//        Queen q1=new Queen();
//        q1.move();
        king nikhil=new king();
        nikhil.fly();

    }
}
interface chessplayer{
    void move();
    void fly();
}
class Queen implements chessplayer{
    public void move(){
        System.out.println("east,west,north south,and all diogonal");
    }
    public void fly(){
        System.out.println("never fly");
    }
}
class king implements chessplayer{
    public void move(){
        System.out.println("east,west,north south");
    }
    public void fly(){
        System.out.println("fly at everywhere");
    }
}
class poki implements chessplayer{
    public void move(){
        System.out.println("east,west");
    }
    public void fly(){
        System.out.println("fly at specific cond");
    }
}
