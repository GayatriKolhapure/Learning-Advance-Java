//use of abstract keyword

abstract class Car{
    public abstract void drive();
    public abstract void fly();

    public void playMusic(){
        System.out.println("play music..........");
    }
}

abstract class Fortuner extends Car{

    public void drive(){
        System.out.println("Driving........");
    }
}

// class UpdatedFortuner extends Fortuner{                             // concrete class
//     public void fly(){
//         System.out.println("car is flying......");
//     }
// }


public class Demo{
    public static void main(String[] args) {
        // Car obj = new UpdatedFortuner();
        // obj.drive();
        // obj.playMusic();
        // obj.fly();


         Car obj = new Fortuner()
         {
            public void fly(){
                System.out.println("car is flying......");
            }
         };

        obj.drive();
        obj.playMusic();
        obj.fly();

    }
}