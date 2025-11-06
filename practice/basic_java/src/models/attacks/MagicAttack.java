package models.attacks;

import enums.AttackType;
import enums.LogType;
import models.entities.BaseEntity;
import utils.Logger;

public class MagicAttack extends BaseAttack {
    @Override
    public int getStaminaCost() {
        return 15;
    }
    public int getManaCost(){
        return 10;
    }
    @Override
    public int getDamage() {
        return 14;
    }
    @Override
    public AttackType getType() {
        return AttackType.MAGIC;
    }
    public boolean canSpell(int mana){
        return mana >= this.getManaCost();
    }
    @Override
    public void execute(BaseEntity entity, BaseEntity target) {
        if(!this.canSpell(entity.mana)) {
            Logger.logInfo("%s has no enough mana to attack", entity.name);
            return;
        }
        target.health -= this.getDamage();
        Logger.logAttack( "%s hits %s for %d damage!",entity.name, target.name, this.getDamage());
    }
}
