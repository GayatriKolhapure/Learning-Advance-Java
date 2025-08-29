
//errors => 3 types => 1. compile time Error (Synthetical) 2. Logical Error(bugs)  3. Runtime Error

class NavinException extends Exception{
    public NavinException(String str){
        super(str);
    }
}
class A{
    public void show() throws ClassNotFoundException{
        Class.forName("Calc");
    }
}
public class Demo6 {
    public static void main(String[] args) {
        // System.out.Println();                                                                    //Compile time error
        // System.out.println(5/0);                                                                 //Runtime error //stop the execution
        // System.out.println("BYe");

        // int i = 20;
        // int j= 0;
        // // int nums[] = new int[5];
        // // int k = 0;
        // // String str = null;
        // try {
            // j = 18/i;
            // k = nums[7];
            // System.out.println(str.length());

        //     j = 18/i;
        //     if(j == 0) 
        //         // throw new ArithmeticException("I don't want output 0");
        //         throw new NavinException("this is custome sxception");                                                                                  //custome exception


        // } catch (NavinException e) {
        //     System.out.println("Cannot divide by zero " + e);
        // } catch(ArrayIndexOutOfBoundsException e){
        //     System.out.println("Stay in limit...." + e);
        // } catch(Exception e){
        //     System.out.println(e);
        // }
       
        // System.out.println("Bye");





        A obj = new A();                                                                         //lecture no 91 Ducking about throws keyword
        try{
            obj.show();
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }




    }
}
