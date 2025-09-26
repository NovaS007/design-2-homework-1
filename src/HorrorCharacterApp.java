import java.util.ArrayList;

public class HorrorCharacterApp {
    public static void main(String[] args) {
        /** Create a list to hold different horror characters
         */
        ArrayList<HorrorCharacter> characters = new ArrayList <> ();

        /** Define vulnerabilities for each type of horror character
         */
        Vulnerability[] basicVampireVulnerabilities = {
                Vulnerability.GARLIC,
                Vulnerability.FIRE,
                Vulnerability.SUNLIGHT
        };

        Vulnerability[] basicZombieVulnerabilities = {
                Vulnerability.FIRE,
                Vulnerability.HOLY_WATER
        };

        Vulnerability[] basicWerewolfVulnerabilities = {
                Vulnerability.SILVER,
                Vulnerability.SUNLIGHT
        };

        /** Create instances of different horror characters with their respective vulnerabilities
         */
        HorrorCharacter basicVampire = new Vampire("Vampire", 50, basicVampireVulnerabilities);
        HorrorCharacter basicZombie = new Zombie("Zombie", 20, basicZombieVulnerabilities);
        HorrorCharacter basicWerewolf = new Werewolf("Wolf", 100, basicWerewolfVulnerabilities);

        characters.add(basicVampire);
        characters.add(basicZombie);
        characters.add(basicWerewolf);

        /** Iterate through each character, display their details, and demonstrate their behaviors
         */
        for (HorrorCharacter currentCharacter : characters) {
            System.out.println(currentCharacter);
            currentCharacter.attack();
            currentCharacter.flee();

            /** If the character can transform, demonstrate the transformation and its effects
             */
            if (currentCharacter instanceof Transformable) {
                ((Transformable) currentCharacter).transform();
                System.out.println("Transformed!");
                currentCharacter.attack();
                currentCharacter.flee();
            }
        }
    }
}