public class Vampire extends HorrorCharacter implements Transformable {
    private boolean isTransformed;

    public Vampire(String name, int health, Vulnerability[] vulnerabilities){
        super(name, health, vulnerabilities);
        isTransformed = false;
    }

    @Override
    public void attack(){
        if(!isTransformed)
            System.out.println("The vampire attacks!");
        else
            System.out.println("The bat attacks!");
    }

    @Override
    public void flee(){
        if(!isTransformed)
            System.out.println("The vampire flees!");
        else
            System.out.println("The bat flees!");
    }

    @Override
    public void transform() {
        isTransformed = !isTransformed;
    }

    @Override
    public String toString() {
        return "Vampire{" +
                "isTransformed=" + isTransformed +
                super.toString() +
                '}';
    }
}
