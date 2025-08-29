
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//StreamEx-----------------------------------------------------------------109
public class Demo11 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(10_000);

        Random ran = new Random();

        for(int i=0; i<10_000; i++){
            list.add(ran.nextInt(100)); 
        }

        // int sum1 = list.stream()
        //             .map(i -> i*2)
        //             .reduce(0, (c,e) -> c+e);

        long stSeq = System.currentTimeMillis();

        int sum2 = list.stream()
                    .map(i -> {
                        try { Thread.sleep(1);} catch (Exception e) {}
                        return i*2;
                    })
                    .mapToInt(i -> i)
                    .sum();

        long endSeq = System.currentTimeMillis();

        long stSeq1 = System.currentTimeMillis();
        int sum3 = list.parallelStream()
                    .map(i -> i*2)
                    .mapToInt(i -> i)
                    .sum();

        long endSeq1 = System.currentTimeMillis();

        System.out.println(sum2+"       "+sum3);
        System.out.println("seq: "+ (endSeq - stSeq));
        System.out.println("Para: "+(endSeq1 - stSeq1));
    }
}
