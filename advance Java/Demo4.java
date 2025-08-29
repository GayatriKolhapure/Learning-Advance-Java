
// enum Status{
//     Running, Failed, Pending,Success;               // named Constant
// }

enum Laptop{
    MackBook(2000), XPS(2200), Surface, ThinkPad(1800);

    private int price;

    private Laptop(){
        price = 500;
    }

    private Laptop(int price) {
        this.price = price;
        System.out.println("In laptop "+this.name());
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }


    
}

public class Demo4 {
    public static void main(String[] args) {
        // int i = 5;
        // Status s = Status.Running;
        // Status ss[] = Status.values();
        // // System.out.println(s);
        // //  System.out.println(s.ordinal());
        // System.out.println(ss[0]);

        // for(Status j : ss) {
        //      System.out.println(j);
        // }

//use if else
        // Status s = Status.Success;

        //  if(s == Status.Failed){
        //     System.out.println("Try again....");
        // }else if(s == Status.Pending){
        //     System.out.println("Wait....");
        // }else if(s == Status.Running){
        //     System.out.println("All good....");
        // }else{
        //     System.out.println("Done.......");
        // }

        // switch (s) {
        //     case Failed:
        //         System.out.println("Try again....");
        //         break;
        //     case Pending:
        //         System.out.println("Wait....");
        //         break;
        //     case Running:
        //         System.out.println("All good....");
        //         break;
        //     default:
        //         System.out.println("Done.......");
        //         break;
        // }



        // Laptop lap[] = Laptop.values();

        for(Laptop lap: Laptop.values()) {
            System.out.println(lap + "price is: "+ lap.getPrice());
        }
        









    }
}
