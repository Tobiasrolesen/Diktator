public class MilitaryDictator extends Leader implements PowerActions{
    String militaryRank;

    public MilitaryDictator(String name, String country, int yearsInPower, String militaryRank) {
        super(name, country, yearsInPower);
        this.militaryRank = militaryRank;
    }
    @Override
    public void giveSpeech() {
        System.out.println(name + " Jeg snakker med militæret");
    }

    @Override
    public void implementPolicy() {
        System.out.println(name + " Jeg er en militær diktator");
    }

    @Override
    public void repressOpposition() {
        System.out.println(name + " Trump er dum");
    }

    @Override
    public void holdParade() {
        System.out.println(name + " Her er en parade");
    }

    public void printDictator(){
        super.printDictator();
        System.out.println("Militær rank" + militaryRank);
    }
}
