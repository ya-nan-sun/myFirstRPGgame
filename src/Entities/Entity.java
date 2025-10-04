package Entities;

public abstract class Entity {
    protected String name;
    protected int hp, damage;

    protected Entity(String name, int hp, int damage) {
        this.name = name;
        this.hp = hp;
        this.damage = damage;
    }

    public String getName() {
        return this.name;
    }
    public int getHp() {
        return this.hp;
    }
    public int getDamage() {
        return this.damage;
    }
    public void dealDamageTo(Entity target) {
        target.hp -= this.damage;
        if (target.hp < 0)
            target.hp = 0;
    }


}
