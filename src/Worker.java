import java.util.Arrays;
import java.util.List;


public class Worker {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(10,20,30,40,50,60,70,80,90,100);
        List<Integer> result = numbers.stream()
                .filter(n -> n >30)
                .map(n -> n * 2)
                .sorted()
                .toList();
        System.out.println(result);
    }

}
