class Mythreads extends Thread{
    public void run(){
        System.out.println("Hello My Thread1");
    }
}

public class Main{
    public static void main(String ...args){
        Mythreads mythreads = new Mythreads();
        mythreads.start();
    } 
}