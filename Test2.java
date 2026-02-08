package Java8Features;
import com.Student.Students;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Test2 {
    public static void main(String[] args) {
        // b using for each method which in internally use foreach loop but it contain consumer which functional interface
        List<String> list = Arrays.asList("parth","om","pooja","spoorti","tushar");
        list.forEach(lis->System.out.println(lis));

        Map<String, Integer> mapp =Map.of("parth",5,"is",3,"garteter",100);
        mapp.forEach((k,v)->System.out.println("ke.....y"+k+"Value...."+v));

        Map<Integer, Students> mappp=Map.of(1,new Students(201,"parth",12));
        mappp.forEach((k,v)->System.out.println(k+"---"+v.age+" "+v.rollno+" "+v.name));

    }

}
