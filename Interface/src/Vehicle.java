public class Vehicle {
    protected String name;
    protected int maxSpeed;
    protected int maxPessenager;

    public Vehicle(String name, int maxPessenager,int maxSpeed){
        this.name = name;
        this.maxPessenager = maxPessenager;
        this.maxSpeed = maxSpeed;
    }
    public String getName(){return name;}
    public void setName(String name){this.name = name;}
    public int getMaxPessenager(){return maxPessenager;}
    public void setName(int maxPessenager){this.maxPessenager = maxPessenager;}
    public int getMaxSpeed(){return maxSpeed;}
    public void setMaxspeed(int maxSpeed){this.maxSpeed = maxSpeed;}
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }
}
