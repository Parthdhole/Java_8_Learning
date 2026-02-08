package Java8Features;

import com.Student.Emp;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FlatMap {

    public static void main(String[] args) {

        List<List<Integer>> list= List.of(List.of(1,2,4,5),
                                    List.of(5,6,8,9));
        System.out.println(list);

        System.out.println("Converting the list of list into single list");
       List<Integer> str= list.stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
       System.out.println(str);
        List<List<Integer>> seet= List.of(List.of(1,2,4,5),
                List.of(5,6,8,9));
        System.out.println("Converting the set of set into single set");
        Set<Integer> strr = seet.stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toSet());
        System.out.println(strr);


System.out.println("here we can converting the listofmaps into single list ");
        List<Map<Integer,String>> listmap=List.of(Map.of(111,"rartan"),
                                                   Map.of(222,"parth")                       );
                                                   Map.of(333,"om");
        System.out.println(listmap);
        List<Map.Entry<Integer,String>> listofmap=listmap.stream()
                .flatMap(integerStringMap -> integerStringMap.entrySet().stream())
                // here we not calling stream directly like above because it not collection it is map that contain the key value pair format data
                .collect(Collectors.toList());
        System.out.println(listofmap);

        System.out.println("We are doing this now on Emp data");
        List<Emp> employees = List.of(
                new Emp(List.of(9894804510L, 98813454546L),"parth"),
                new Emp(List.of(323455344L, 486748694L),"omm")
        );employees.forEach(emp ->System.out.println(emp.getPhone())); //but we not want just like this role numbers


        System.out.println("by using the lambda");
        List<List<Long>> allthephones=employees.stream()
                .map(emp ->emp.getPhone())
                .collect(Collectors.toList());
        System.out.println(allthephones);

        System.out.println("by using the method reference and we want single list here");

        List<Long> singlenumerslist= employees.stream()
                .map(Emp::getPhone)
                .flatMap(Collection::stream)// if we want to do 91+ add in starting in number we use map here
                .collect(Collectors.toList());
        System.out.println(singlenumerslist);

        List<String> singlenumerslist1= employees.stream()
                .map(Emp::getPhone)
                .flatMap(Collection::stream)// if we want to do 91+ add in starting in number we use map here
                .map(aLong ->"+91-0"+aLong)
                .collect(Collectors.toList());
        System.out.println(singlenumerslist1);

    }
}
