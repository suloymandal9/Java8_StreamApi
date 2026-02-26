
//https://www.youtube.com/watch?v=-RHvF37el-A&t=72s

//git init
//        git add .
//        git commit -m "Initial commit"
//        git remote add origin https://github.com/suloymandal9/Java8_StreamApi.git
//        git branch -M main
//        git push -u origin main


package StreamApiCheat;

import java.util.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Java8MethodCheatSheet {

    public static void main(String args[]){

        List<Employee> emp= EmployeeDataBase.getAllEmployees();

//  forEach

    //        emp.forEach(e->System.out.println(e.getName()+":"+e.getSalary()));
    //        emp.forEach(System.out::println);

//  filter all employee who are in development and salary greater than 80k
//   filter

    //          emp.stream()
    //                  .filter(e->e.getDept()=="Development")
    //                  .forEach(e->System.out.println(e.getName()));

    //        emp.stream()
    //                .filter(e->e.getDept().equals("Development")
    //                        && e.getSalary()>80000)
    //                .forEach(e->System.out.println(e.getName()));

    //        Map<Integer,String> devEmp= emp.stream()
    //                .filter(e->e.getDept().equals("Development")
    //                        && e.getSalary()>80000)
    //                .collect(Collectors.toMap(Employee::getId,Employee::getName));
    //        System.out.println(devEmp);


//map
//distinct()
//        Differences between Java 8 Map() Vs flatMap() :
//
//        map() | flatMap() |
//                --- | --- |
//                It processes stream of values. | It processes stream of stream of values.
//                It does only mapping. | It performs mapping as well as flattening.
//        It’s mapper function produces single value for each input value. | It’s mapper function produces multiple values for each input value.
//                It is a One-To-One mapping. | It is a One-To-Many mapping.
//                Data Transformation : From Stream<T> to Stream<R> | Data Transformation : From Stream<Stream<T> to Stream<R>
//        Use this method when the mapper function is producing a single value for each input value. | Use this method when the mapper function is producing multiple values for each input value.


//        emp.forEach(e->System.out.println(e.getDept()));

        emp.stream()
                .map(e->e.getDept())
                .collect(Collectors.toSet());
//                .forEach(System.out::println);

        emp.stream()
                .map(Employee::getDept)
                .distinct()
                .collect(Collectors.toList());
//                .forEach(System.out::println);


//flatMap()
//want to fetch only project name from projectList inside emplyee table

        List<String> projects = emp.stream()
                .flatMap(e->e.getProjects().stream())
                .map(p->p.getName())
                .distinct()
                .sorted()
                .collect(Collectors.toList());

//        System.out.println(projects);


//sorted()
//sort employee  based on salary ascending

//        emp.stream()
//                .sorted(Comparator.comparing(e->e.getSalary()))
//                .collect(Collectors.toList())
//                .forEach(e->System.out.println(e.getName()));

//        List<String>sal=emp.stream()
//                .sorted(Comparator.comparing(e->e.getSalary()))
//                .map(e->e.getName())
//                .collect(Collectors.toList());
//        System.out.println(sal);

        List<Employee> sal=emp.stream()
                .sorted(Comparator.comparing(e->e.getSalary()))
                .collect(Collectors.toList());
//        System.out.println(sal);


//descending

        List<Employee> sal2=emp.stream()
                .sorted( Collections.reverseOrder( Comparator.comparing(e->e.getSalary())))
                .collect(Collectors.toList());

//        highest salary
        sal2.get(0);
//        System.out.println(sal2);


//min & max
        Optional<Employee> highestPaidEmp= emp.stream()
                .max(Comparator.comparingDouble(e->e.getSalary()));

//        System.out.println(highestPaidEmp.get());



//i want to group emplyee based on gender
//grouping by

        Map<String,List<Employee>> employeeGroup =emp.stream()
                .collect(Collectors.groupingBy(e->e.getGender()));


//        System.out.println(employeeGroup);


        Map<String,List<String>> empGrpName=emp.stream()
                .collect(Collectors.groupingBy(Employee::getGender,
                        Collectors.mapping(Employee::getName,
                                Collectors.toList())));

//        System.out.println(empGrpName);


//Gender -> [count]
        Map<String, Long> employeeGroupCountMap = emp.stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//        System.out.println(employeeGroupCountMap);



//findFirst

        Optional<Employee> first=emp.stream()
                .filter(e->e.getDept().equals("Development"))
                .findFirst();

        if(first.isPresent()){
//            System.out.println(first.get().getName());
        }

//        first.ifPresent(e->System.out.println(e.getName()));


        Employee first2=emp.stream()
                .filter(e->e.getDept().equals("Development"))
                .findFirst()
                .orElseThrow(()->new IllegalArgumentException("emp not found"));

//        System.out.println(first2.getName());


//findAny()

//       findFirst() returns the first element in encounter order.
//       findAny() returns any element and is mainly useful for parallel streams where performance matters.

        Employee findAnyElement = emp.stream()
                .filter(e -> e.getDept().equals("Development"))
                .findAny()
                .orElseThrow(()->new IllegalArgumentException("Employee not found "));

        // System.out.println(findAnyElement);


//anyMatch(Predicate) , allMatch(Predicate) , noneMatch(Predicate)

        boolean developmentEmpAnyMatch = emp.stream()
                .anyMatch(e -> e.getDept().equals("Development"));
        //System.out.println("is there any employee match from development dept "+developmentEmpAnyMatch);


        boolean developmentEmpAllMatch = emp.stream()
                .allMatch(e -> e.getSalary()>50000);//55000
        //System.out.println(developmentEmpAllMatch); //false


        boolean isNoneMatch = emp.stream()
                .noneMatch(e -> e.getDept().equals("abc"));
        //System.out.println(isNoneMatch);


//llmit(long)

        List<String>emp3 =emp.stream()
                .filter(e->e.getSalary()>80000)
                .map(e->e.getName())
                .limit(3)
                .collect(Collectors.toList());

//        System.out.println(emp3);


        emp.stream()
                .sorted(Collections.reverseOrder( Comparator.comparing(e->e.getSalary())))
                .map(e->e.getName())
                .limit(4)
                .forEach(System.out::println);
    }

}
