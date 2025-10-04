package Entities.Enemies;

public class Rawr extends Enemy {
    protected static double hpScale = 1.5, damageScale = 1.0;

    public Rawr(String name) {
        super(name, hpScale, damageScale);
    }
}
