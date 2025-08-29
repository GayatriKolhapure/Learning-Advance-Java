
// class A{
//     int age;

//     public void show(){
//         System.out.println("In A Show");
//     }

//     // class B{
//     //     public void config(){
//     //         System.out.println("In config");
//     //     }
//     // }

//     // class B{
//     //     public void show(){
//     //         System.out.println("In B show");
//     //     }
//     // }
// }




class A{
    int age;

    public void show(){
        System.out.println("In A Show");
    }

   
}

public class Demo2 {
    public static void main(String[] args) {
        // A obj = new A();
        // // obj.show();
        // A.B obj1 = obj.new B();
        // obj1.show();


        A obj = new A()
        {
            public void show(){
                System.out.println("In new Show.......");
            }
        };
        obj.show();


    }
}
