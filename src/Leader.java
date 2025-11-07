public abstract class Leader {
    protected String name;
    protected String country;
    protected int yearsInPower;

    public Leader(String name, String country, int yearsInPower) {
        this.name = name;
        this.country = country;
        this.yearsInPower = yearsInPower;
    }

    public void giveSpeech() {
    }

    public void printDictator(){
        System.out.println("Name: " + name);
        System.out.println("Country: " + country);
        System.out.println("Years in power: " + yearsInPower);
    }
}
