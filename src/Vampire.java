/**
 * Vampire class representing a vampire character in a horror-themed game.
 * Inherits from HorrorCharacter and implements Transformable interface.
 * The vampire can transform into a bat, affecting its attack and flee behaviors.
 */
public class Vampire extends HorrorCharacter implements Transformable {
    private boolean isTransformed;

    /** Constructor for Vampire class
     * @param name Name of the vampire
     * @param health Health of the vampire
     * @param vulnerabilities Array of vulnerabilities of the vampire
     */
    public Vampire(String name, int health, Vulnerability[] vulnerabilities){
        super(name, health, vulnerabilities);
        isTransformed = false;
    }

    /**
     * Attack method for Vampire class
     * Prints different attack messages based on transformation state
     */
    @Override
    public void attack(){
        if(!isTransformed)
            System.out.println("The vampire bites!");
        else
            System.out.println("The bat bites!");
    }

    /**
     * Flee method for Vampire class
     * Prints different flee messages based on transformation state
     */
    @Override
    public void flee(){
        if(!isTransformed)
            System.out.println("The vampire disappears!");
        else
            System.out.println("The bat flies away!");
    }

    /**
     * Transform method for Vampire class
     * Toggles the transformation state of the vampire
     */
    @Override
    public void transform() {
        isTransformed = !isTransformed;
    }

    /**
     * toString method for Vampire class
     * Returns a string representation of the vampire including transformation state
     */
    @Override
    public String toString() {
        if (!isTransformed) {
            return "The vampire is not transformed! \n" + super.toString();
        }
        else {
            return "The vampire transformed into a bat! \n" + super.toString();
        }
    }
}
