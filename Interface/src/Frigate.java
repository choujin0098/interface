public class Frigate extends Vehicle implements seaVessel{
    private double displacement;
    public Frigate(String name, int maxPessenager, int maxSpeed, double displacement){
        super(name, maxPessenager, maxSpeed);
        this.displacement = displacement;
    }
    @Override
    public void launch() {
        System.out.println(name + " frigate is launching from harbor");
    }
    public void fireGun(){
        System.out.println(name + " frigate: Firing main gun");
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
