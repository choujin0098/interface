public class PoliceCar extends Vehicle implements landVehicle, IsEmergency{
    private int  numWheels;
    private String badgeNumber;
    private boolean hasLight;
    public PoliceCar(String name, int maxPessenager,int maxSpeed, int numWheels, String badgeNumber,boolean hasLight){
        super(name, maxPessenager, maxSpeed);
        this.badgeNumber = badgeNumber;
        this.hasLight = hasLight;
        this.numWheels = numWheels;
    }
    @Override
    public void drive() {
        System.out.println(name + " police car is ");
    }
    @Override
    public int getNumWheels() {
        return numWheels;
    }

    @Override
    public void setNumWheels(int numWheels) {
        this.numWheels = numWheels;
    }
    @Override
    public void soundHorn(){
        System.out.println(name + "(policecar "+ badgeNumber + "): Police siren activated!");
    }
    public void activatedLightBar(){
        if(hasLight){
            System.out.println(name + "(Policecar" + badgeNumber + "): Light bar activated! ");
        }else{
            System.out.println(name + "Policecar("+badgeNumber+"): No light bar installed.");
        }
    }
        public String getBadgeNumber() {
        return badgeNumber;
    }

    public void setBadgeNumber(String badgeNumber) {
        this.badgeNumber = badgeNumber;
    }

    public boolean hasLightBar() {
        return hasLight;
    }

    public void setHasLightBar(boolean hasLightBar) {
        this.hasLight = hasLightBar;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", badgeNumber=%s, numWheels=%d, hasLightBar=%s",
                badgeNumber, numWheels, hasLight);
    }
}
