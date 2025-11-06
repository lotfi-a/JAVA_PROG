package models.entities;

import enums.EntityType;
import models.attacks.BasicAttack;
import models.attacks.MagicAttack;
import models.attacks.SuperAttack;
import models.position.BasePosition;


public abstract class BaseEntity {
    private final BasicAttack basicAttack = new BasicAttack();
    private final MagicAttack magicAttack = new MagicAttack();
    private final SuperAttack superAttack = new SuperAttack();
    public int stamina;
    public int health;
    public int mana;
    public String name;
    public BasePosition position;

    public BaseEntity(int stamina, int health, int mana, String name){
        this.stamina = stamina;
        this.health = health;
        this.mana = mana;
        this.name = name;
    }

    public abstract EntityType getType();
    public void attack(BaseEntity target){
        basicAttack.execute(this, target);
    }

    public void spell(BaseEntity target){
        magicAttack.execute(this, target);
    }

    public void superAttack(BaseEntity target){
        superAttack.execute(this, target);
    }
}
