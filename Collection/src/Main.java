import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Arraylists: ");

        //Task 1. 5 eded sheher ve ya olke adi daxil et.
        List<String> cities = new ArrayList<String>();
        cities.add("Hmaburg");
        cities.add("Frankfurt");
        cities.add("Dusseldorf");
        cities.add("Marburg");
        cities.add("Berlin");

        //Task 2. Hamisini cap et
        printList(cities);

        //Task 3. 2-ci ve 4-cu elementlerin yerlerini deyis
        String target = cities.get(2);
        cities.set(2, cities.get(4));
        cities.set(4, target);

        printList(cities, "changing");

        //Task 4. 1-ci elementi sil.
        cities.remove(0);

        printList(cities, "removing");

        //Task 5. 3-cu indexe element elave et ve capa ver.
        cities.add(3, "Siegel");

        printList(cities, "adding");

        //Task 6. 4-cu indexe element set et
        cities.set(4, "Bonn");

        printList(cities, "setting");

        //Task 7. 10 uzunluqda arraylist yarat ve ededlerin cemini tap
        List<Integer> numbers = new ArrayList<Integer>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);
        numbers.add(9);
        numbers.add(10);
        System.out.println(numbers.stream().mapToInt(Integer::intValue).sum());


        System.out.println("\nLinked Lists");

        //Task 1. Tasks deyisen adli linkedlist yaradin
        List<String> tasks = new LinkedList<String>();

        //Task 2. Icine elementler elave edin
        tasks.add("Task 1");
        tasks.add("Task 2");
        tasks.add("Task 3");
        tasks.add("Task 4");

        //Task 3. Listin evveline ve sonuna task elave edin
        tasks.addFirst("Task first");
        tasks.addLast("Task last");

        printList(tasks);

        //Task 4. listin birinci ve sonuncu elementini elde edin
        System.out.println(tasks.getFirst());
        System.out.println(tasks.getLast());

        //Task 5. Listin hansisa elementini capa verin
        System.out.println(tasks.get(4));
    }

    static void printList(List<String> arr, String message){
        System.out.println("After " + message + ":");
        for(String city : arr){
            System.out.print(city + " ");
        }
        System.out.println("\n");
    }

    static void printList(List<String> arr){
        for(String city : arr){
            System.out.print(city + " ");
        }
        System.out.println("\n");
    }
}