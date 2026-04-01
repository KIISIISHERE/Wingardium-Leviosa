
import java.util.ArrayList;
class Main{
    public static void main(String[] args) {
        //create an object of ArrayList
        ArrayList<String> animals =new ArrayList<>();
        //add elements into yhe array
        animals.add("Lion");
        animals.add("Panther");
        animals.add("Tiger");
        animals.add("Cheetah");
        System.out.println("Current Array: ");
        System.out.println(animals);
        //clear the array
        animals.clear();
        System.out.println("Empty Array");
        System.out.print(animals);
    }
}