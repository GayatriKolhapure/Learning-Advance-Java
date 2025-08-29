
// import java.io.IOException;
// import java.util.Scanner;

// public class Demo7{
//     public static void main(String[] args) throws IOException{
//         System.out.println("Enter a number");
//         // int num = System.in.read();

//         // InputStreamReader inp = new InputStreamReader(System.in);
//         // BufferedReader bf = new BufferedReader(inp);

//         // int num = Integer.parseInt(bf.readLine()); 
//         // System.out.println(num);

//         // bf.close();

//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         System.out.println(num);
//         sc.close();

//     }
// }


//93
// public class Demo7{
// public static void main(String[] args) throws IOException {
// int i=0;
// int j = 0;

// try {
//     j = 18/i;
//     //System.out.println("Bye");
// } catch(Exception e){
//     System.out.println("Something went wrong");
//     // System.out.println("Bye");
// }finally{
//     System.out.println("Bye");
// }

//     int num = 0;
//    // BufferedReader bf= null;
//     try(BufferedReader bf = new BufferedReader(new InputStreamReader(System.in)) ) {
//         // InputStreamReader inp = new InputStreamReader(System.in);
//         // bf = new BufferedReader(new InputStreamReader(System.in));
//         num = Integer.parseInt(bf.readLine());
//         System.out.println(num);
//     }
//     // finally {
//     //     bf.close();
//     // }

//     }
// }

//95  

// //multiThreading                           //scheduler
// class A implements Runnable {
//     public void run() {
//         for (int i = 0; i < 10; i++) {
//             System.out.println("Hii");
//             try {
//                 Thread.sleep(10);
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//         }
//     }
// }

// class B implements Runnable {
//     public void run() {
//         for (int i = 0; i < 10; i++) {
//             System.out.println("Hello");
//             try {
//                 Thread.sleep(10);
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//         }
//     }
// }


class Counter{
    int cnt;
    public synchronized void increment(){
        cnt++;
    }
    
}

public class Demo7 {
    public static void main(String[] args) throws InterruptedException {
        // A obj1 = new A();
        // B obj2 = new B();

        // System.out.println(obj1.getPriority());
        // obj2.setPriority(Thread.MAX_PRIORITY);

        // obj1.start();
        // // try {
        // // Thread.sleep(5);
        // // } catch (Exception e) {
        // // e.printStackTrace();
        // // }
        // obj2.start();

        // Runnable obj1 = new A();
        // Runnable obj2 = new B();

        // Thread t1 = new Thread(obj1);
        // Thread t2 = new Thread(obj2);

        // t1.run();
        // t2.run();

        // Runnable obj1 = ()->{
        //     for (int i = 0; i < 10; i++) {
        //         System.out.println("Hii");
        //         try {
        //             Thread.sleep(10);
        //         } catch (final InterruptedException e) {
        //             e.printStackTrace();
        //         }
        //     }
        // };
        // Runnable obj2 = () -> {
        //     for (int i = 0; i < 10; i++) {
        //         System.out.println("Hello");
        //         try {
        //             Thread.sleep(10);
        //         } catch (final InterruptedException e) {
        //             e.printStackTrace();
        //         }
        //     }
        // };

        // obj1.run();
        // obj2.run();


//98

        Counter cn = new Counter();
        Runnable obj1 = ()->{
            for (int i = 0; i < 1000; i++) {
                cn.increment();
            }
        };
        Runnable obj2 = () -> {
            for (int i = 0; i < 1000; i++) {
                cn.increment();
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(cn.cnt);


    }
}
