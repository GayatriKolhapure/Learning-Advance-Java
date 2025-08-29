
//class - class =>extends
//interface - class => implements
//interface - interface => extends

// interface A{
//     int age = 44;
//     String area = "Mumbai";

//     void show();
//     void config();
// }
// interface X{
//     void run();
// }
// interface Y extends X{
    
// }
// class B implements A, Y{
//     public void show(){
//         System.out.println("In show....");
//     }
//     public void config(){
//         System.out.println("In config......");
//     }
//     public void run(){
//         System.out.println("In running state......");
//     }
// }

// interface M implements B{
//     public void config(){
//         System.out.println("In class M config....");
//     }
// }













interface Computer{
    public  void code();
}

class Laptop implements Computer{
    public void code(){
        System.out.println("code, compile, run........");
    }
}
class Desktop implements Computer{
    public void code(){
        System.out.println("code, compile, run........faster");
    }
}
class Developer{
    public void devApp(Computer comp){
        comp.code();
    }
}

public class Demo3 {
    public static void main(String[] args) {
        Computer lap = new Laptop();
        Computer desk = new Desktop();

        Developer dev = new Developer();
        dev.devApp(lap);
        
    }
}
