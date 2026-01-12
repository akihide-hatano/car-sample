public class Car {

    private int no;
    private int speed;

    public void setNo(int n){
        this.no = n;
    }

    public void run(int s){
        if( s < 0){
            System.out.println("速度は0以上にしてください");
            return;
        }
        this.speed = s;
    }

    //停止
    public void stop(int s){
        this.speed = 0;
    }

    //表示
    public void display(){
        System.out.println("車番" + no);
        System.out.println("速度"+ speed);
    }
}
