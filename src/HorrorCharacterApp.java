import java.util.ArrayList;

/** Application class to demonstrate the functionality of different horror characters.
 */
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
        HorrorCharacter basicWerewolf = new Werewolf("Wolf", 100, basicWerewolfVulnerabilities);
        HorrorCharacter basicZombie = new Zombie("Zombie", 20, basicZombieVulnerabilities);

        characters.add(basicVampire);
        characters.add(basicWerewolf);
        characters.add(basicZombie);

        /** Iterate through each character, display their details, and demonstrate their behaviors
         */
        for (HorrorCharacter currentCharacter : characters) {
            System.out.println(currentCharacter);
            currentCharacter.attack();
            currentCharacter.flee();
            System.out.println("---");

            /** If the character can transform, demonstrate the transformation and its effects
             */
            if (currentCharacter instanceof Transformable) {
                ((Transformable) currentCharacter).transform();

                if (currentCharacter instanceof Vampire) {
                    basicVampire.setName("Bat");
                    basicVampire.setHealth(30);
                }

                if (currentCharacter instanceof Werewolf) {
                    basicWerewolf.setName("Human");
                    basicWerewolf.setHealth(80);
                }

                System.out.println(currentCharacter);
                currentCharacter.attack();
                currentCharacter.flee();
                System.out.println("---");
            }
        }
    }
}