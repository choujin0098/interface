public class Hovercraft extends Vehicle implements landVehicle,seaVessel{
    private int numWheels;
    private double displacement;
    public Hovercraft(String name, int maxPessenager, int maxSpeed, int numWheels, double displacement){
        super(name, maxPessenager, maxSpeed);
        this.numWheels = numWheels;
        this.displacement = displacement;
    }
    @Override
    public void drive() {
        System.out.println(name + "is driving on load");
    }
    @Override
    public void launch() {
        System.out.println(name + " is launching into water");
    }
    public void enterLand(){
        System.out.println(name + "is entering land mode");
    }
    public void enterSea() {
        System.out.println(name + " is entering sea mode.");
    }
    @Override
    public int getNumWheels() {
        // TODO Auto-generated method stub
        return numWheels;
    }
    @Override
    public void setNumWheels(int numWheels) {
        this.numWheels = numWheels;
    }
    @Override
    public double getDisplacement() {
        // TODO Auto-generated method stub
        return displacement;
    }
    @Override
    public void setDisplacement(double displacement) {
        this.displacement = displacement;
    }
}
