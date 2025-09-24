import java.util.ArrayList;

public class HorrorCharacterApp {
    public static void main(String[] args) {
        ArrayList<HorrorCharacter> characters = new ArrayList <> ();

        Vulnerability[] vampireVulnerabilities = new Vulnerability[3];
        vampireVulnerabilities[0] = Vulnerability.GARLIC;
        vampireVulnerabilities[1] = Vulnerability.FIRE;
        vampireVulnerabilities[2] = Vulnerability.SUNLIGHT;


        Vulnerability[] zombieVulnerabilities = new Vulnerability[2];
        zombieVulnerabilities[0] = Vulnerability.FIRE;
        zombieVulnerabilities[1] = Vulnerability.HOLY_WATER;

        Vulnerability[] werewolfVulnerabilities = new Vulnerability[2];
        werewolfVulnerabilities[0] = Vulnerability.SILVER;
        werewolfVulnerabilities[1] = Vulnerability.SUNLIGHT;


        HorrorCharacter basicVampire = new Vampire("Vampire", 50, vampireVulnerabilities);
        HorrorCharacter basicZombie = new Zombie("Zombie", 20, zombieVulnerabilities);
        HorrorCharacter basicWerewolf = new Werewolf("Werewolf", 100, werewolfVulnerabilities);

        characters.add(basicVampire);
        characters.add(basicZombie);
        characters.add(basicWerewolf);

        for (HorrorCharacter currentCharacter : characters) {
            currentCharacter.getVulnerabilities();
            System.out.println(currentCharacter.getHealth());
            System.out.println(currentCharacter.getName());
            currentCharacter.attack();
            currentCharacter.flee();

            if (currentCharacter instanceof Transformable) {
                ((Transformable) currentCharacter).transform();
                currentCharacter.attack();
                currentCharacter.flee();
            }
        }
    }
}
