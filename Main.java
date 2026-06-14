import java.util.ArrayList;
 
public class Main{
    public static void main(String[] args){
        ArrayList<String> animals = new ArrayList<>();

        animals.add("Lion");
        animals.add("Tiger");
        animals.add("Cheetah");

        System.out.println("=====Printing current Array====");
        System.out.println(animals);

        animals.clear();
        System.out.println("=====Printing Cleared List=====");
        System.out.println("Empty Array:" + animals);

        if(animals.isEmpty()){
            System.out.println("Array is empty");
        }
        else{
            System.out.println("Array is not empty");
        }
        animals.add("Lion");
        animals.add("Tiger");
        animals.add("Cheetah");

        System.out.println("The size of the array:"+animals.size());
        System.out.println("Adding more elements:" + animals.add("Dog"));
        System.out.println(animals);

        animals.remove(2);
        System.out.println(animals);
    }
}
