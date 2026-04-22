package codex;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class Example2 {
    static void main(String[] args) {
        //generics
        List<Integer>numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        int number = numbers.get(0);//Auto unboxing

        int num =  100;

        numbers.add(num);//AutoBoxing
//        BigDecimal bigDecimal;
    }
}
