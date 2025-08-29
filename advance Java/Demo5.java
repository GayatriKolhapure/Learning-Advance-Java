// lambda function works with only functional interface bec in that only one method

@FunctionalInterface
interface A {
    int show(int i, int j);
}
// class B implements A {
//     public void show(){
//         System.out.println("In B show");
//     }
// }

public class Demo5 {
    public static void main(String[] args) {
        // A obj = new B();
        // obj.show();

        // A obj = new A(){                                              //using annonymus function
        //     public void show(){
        //         System.out.println("In A Show");
        //     }
        // };
        // obj.show();


        // A obj =  i -> System.out.println("In lambda function Show => "+(i));                                         //using Lambda function      
        // obj.show(5);



        // A obj = new A(){                                                                                  //annonymus function for returning value
        //     public int show(int i, int j){
        //         return i+j;
        //     }

        // };  
        // System.out.println(obj.show(5, 2));  
        
        
        A obj = (i,j) -> i+j;                                                                           //lambda function for returning value
            
        System.out.println(obj.show(5, 2));
    }
}
