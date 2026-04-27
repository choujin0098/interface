import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Vehicle> myList = new ArrayList<>();
        myList.add(new Jeep("Wrangle", 5, 4, 100));
        myList.add(new Hovercraft( "Hoovermax",8,120,0,5.5));
        myList.add(new Frigate("Freedom", 56, 200, 2500.00));
        PoliceCar policeCar =  new PoliceCar("Patrol Unit", 5, 100, 4, "HN-2006-12", true);
        myList.add(policeCar);
        PoliceCar policeCar2 = new PoliceCar("Patrol Unit", 5, 180, 4, "PD-2007-08", false);
        myList.add(policeCar2);
        System.out.print("There is all vehicle.");
        for(Vehicle i : myList){
            System.out.println(i);
        }
        System.out.println("Police Car Demo");
        PoliceCar myPoliceCar = (PoliceCar) myList.get(3);
        myPoliceCar.drive();
        myPoliceCar.soundHorn();
        myPoliceCar.activatedLightBar();
        System.out.println("Badge Number: " + myPoliceCar.getBadgeNumber());
        System.out.println("Has Light Bar: " + myPoliceCar.hasLightBar());
        System.out.println("Number of Wheels: " + myPoliceCar.getNumWheels());
        PoliceCar myPoliceCar2 = (PoliceCar) myList.get(4);
        myPoliceCar2.drive();
        myPoliceCar2.soundHorn();
        myPoliceCar2.activatedLightBar();
        System.out.println("Badge Number: " + myPoliceCar2.getBadgeNumber());
        System.out.println("Has Light Bar: " + myPoliceCar2.hasLightBar());
        System.out.println("Number of Wheels: " + myPoliceCar2.getNumWheels());
        List<IsEmergency> emergenciyCars = new ArrayList<>();
        emergenciyCars.add(myPoliceCar2);
        emergenciyCars.add(myPoliceCar);
        for(IsEmergency emergency : emergenciyCars){
            emergency.soundHorn();
        }
    }
}