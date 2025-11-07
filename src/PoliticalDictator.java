public class PoliticalDictator extends Leader implements PowerActions{
    String partyName;

    public PoliticalDictator(String name, String country, int yearsInPower, String partyName) {
        super(name, country, yearsInPower);
        this.partyName = partyName;
    }

    @Override
    public void giveSpeech() {
        System.out.println(name + " Jeg er politisk ansvarlig");
    }

    @Override
    public void implementPolicy() {
        System.out.println(name + " For folkets skyld angriber vi");
    }

    @Override
    public void repressOpposition() {
        System.out.println(name + " De andre vil ødelægge nationen");
    }

    @Override
    public void holdParade() {
        System.out.println(name + " Den flotteste parade køre gennem byen");
    }

    public void printDictator() {
        super.printDictator();
        System.out.println("Politisk parti er: " + partyName);
    }
}

