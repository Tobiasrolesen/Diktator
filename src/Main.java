import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Leader Putin = new MilitaryDictator("Putin", "Rusland", 21, "lieutenant colonel");
        Leader Trump = new PoliticalDictator("Trump", "USA", 6, "Republican Party");

        ArrayList<Leader> leaders = new ArrayList<>();
        leaders.add(Trump);
        leaders.add(Putin);

        for (Leader leader : leaders){
            leader.printDictator();
            leader.giveSpeech();

            if (leader instanceof PowerActions powerActions){
                powerActions.holdParade();
                powerActions.repressOpposition();
                powerActions.implementPolicy();
            }


        }

    }
}