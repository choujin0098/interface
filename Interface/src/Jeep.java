public class Jeep extends Vehicle implements landVehicle{
    private int numWheels;
    public Jeep(String name,int numWheels, int maxPessenager,int maxSpeed){
        super(name,maxPessenager,maxSpeed);
        this.numWheels = numWheels; 
    }
    public void drive() {
        System.out.println(name + "is driving on off-road");
    }
    public void soundHorn(){
        System.out.println(name + "horn: Beep Beep");
    }
    @Override
    public int getNumWheels() {
        // TODO Auto-generated method stub
        return numWheels;
    }
    @Override
    public void setNumWheels(int numWheels) {
        // TODO Auto-generated method stub
        
    }
}
