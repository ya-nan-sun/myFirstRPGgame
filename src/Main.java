
import Entities.Heroes.*;
import Entities.Enemies.*;
import Entities.Entity;
import java.util.Random;
import Utils.Announcer;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        double num = 1.0;
        for (int i = 1; i < 366; i++) {
            num *= (365.0 - i + 1.0) / 365;
            System.out.println("n = " + i + " gives " + num);
        }

        Entity fighterOne = new Knight("Michael");
        Entity fighterTwo = new Rawr("Billy Bob");

        play(fighterOne, fighterTwo);

    }

    static void play(Entity fOne, Entity fTwo) {
        Random random = new Random();
        int playerTurn = random.nextInt() % 2;

        while (fOne.getHp() != 0 && fTwo.getHp() != 0) {
            if (playerTurn == 1) {
                fOne.dealDamageTo(fTwo);
                System.out.println(fOne.getName() + " dealt " + fOne.getDamage() + " to " + fTwo.getName());
            } else if (playerTurn == 0) {
                fTwo.dealDamageTo(fOne);
                System.out.println(fTwo.getName() + " dealt " + fTwo.getDamage() + " to " + fOne.getName());
            }

            getCombattantStatus(fOne, fTwo);

            playerTurn = (playerTurn + 1) % 2;
        }

        System.out.println(((playerTurn == 1) ? fTwo.getName() : fOne.getName()) + " wins the battle");
    }

    public static void getCombattantStatus(Entity fOne, Entity fTwo) {

    }
}