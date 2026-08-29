
import java.util.Scanner;

void main() {

    Scanner myObj = new Scanner(System.in);
    String PSchoice = "go";

    voidcat vcat1 = new voidcat();
    vcat1.voidcatName = "Steve";
    vcat1.phaseShift();
    voidcat vcat2 = new voidcat();
    vcat2.voidcatName = "Doug";
    vcat2.phaseShift();
    voidcat vcat3 = new voidcat();
    vcat3.voidcatName = "Phil";
    vcat3.phaseShift();

    System.out.println("Welcome to the Intergalactic Menagerie!");
    System.out.println("These are our void cats over here.");
    System.out.println("Inside the exhibit the first void cat, " + vcat1.voidcatName + ", appears. It is colored " + vcat1.voidcatColor + ".");
    System.out.println("Behind " + vcat1.voidcatName + ", another one appears. This one is " + vcat2.voidcatColor + " in color, its name is " + vcat2.voidcatName + ".");
    System.out.println("In the distance you can see a third void cat, a " + vcat3.voidcatColor + " one, named " + vcat3.voidcatName + ".");
    System.out.println("If you feed them a berry they will phase shift.");
    System.out.println("Will you feed one of them?");
    System.out.println("1. " + vcat1.voidcatName);
    System.out.println("2. " + vcat2.voidcatName);
    System.out.println("3. " + vcat3.voidcatName);
    System.out.println("4. Leave the Void Cats");
    System.out.println("(Select a Number)");

    while (!PSchoice.equals("4")) {
        PSchoice = myObj.next();
        if (PSchoice.equals("1")) {
            vcat1.phaseShift();
            System.out.println("You see " + vcat1.voidcatName + " shift its color to " + vcat1.voidcatColor + ".");
        } else if (PSchoice.equals("2")) {
            vcat2.phaseShift();
            System.out.println(vcat2.voidcatName + "'s color shifts to " + vcat2.voidcatColor + ".");
        } else if (PSchoice.equals("3")) {
            vcat3.phaseShift();
            System.out.println("You watch " + vcat3.voidcatName + " phase out and come back " + vcat3.voidcatColor + ".");
        } else if (PSchoice.equals("4")) {
            System.out.println("thank you");
        } else{
            System.out.println("I said pick a number between 1 and 4! Try Again");
        }
    }

    System.out.println("Thank you for visiting the Intergalactic Menagerie!");

}