package models.attacks;

import enums.AttackType;
import enums.LogType;
import models.entities.BaseEntity;
import utils.Logger;

public class SuperAttack extends BaseAttack {
    @Override
    public int getStaminaCost() {
        return 30;
    }
    @Override
    public int getDamage() {
        return 60;
    }
    @Override
    public AttackType getType() {
        return AttackType.SUPER;
    }

    @Override
    public void execute(BaseEntity entity, BaseEntity target) {
        if(!this.canAttack(entity)) {
            Logger.logInfo("%s has no enough stamina to attack", entity.name);
            return;
        }
        target.health -= this.getDamage();
        Logger.logAttack("%s hits %s for %d damage!",entity.name, target.name, this.getDamage());
    }
}
