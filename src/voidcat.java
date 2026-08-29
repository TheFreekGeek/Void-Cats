import java.util.Random;

public class voidcat {
    String voidcatName;
    int voidcatCL = 0;
    String voidcatColor;
    Random rand = new Random();

    public void color() {
        String[] vColor = {"red", "blue", "green", "orange", "black", "white"};
        Random random = new Random();
        int randomIndex = random.nextInt(vColor.length);
        String randVcolor = vColor[randomIndex];
        voidcatColor = randVcolor;

    }
    public void genVcat() {
        voidcatCL = rand.nextInt(100);
    }

    public void phaseShift() {
        color();
        genVcat();
    }
}