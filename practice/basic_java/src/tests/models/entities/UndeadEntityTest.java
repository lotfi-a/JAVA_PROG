package tests.models.entities;

import enums.EntityType;
import models.entities.HumanEntity;
import models.entities.UndeadEntity;
import org.junit.*;
import static org.junit.jupiter.api.Assertions.*;

public class UndeadEntityTest {
    private UndeadEntity entity;
    private HumanEntity target;

    @Before
    public void setUp(){
        entity = new UndeadEntity();
        target = new HumanEntity();
    }

    @Test
    public void shouldReturnExceptedEntityType(){
        EntityType entityType = entity.getType();
        assertEquals(EntityType.UNDEAD, entityType);
    }
    @Test
    public void attackShouldFailWhenNotEnoughStamina(){
        entity.attack(target);
        assertEquals(100, target.health);
    }

    @Test
    public void shouldAttackAnTargetEntity(){
        entity.spell(target);
        assertEquals(86, target.health);
    }

    @Test
    public void superAttackShouldFailWhenNotEnoughStamina(){
        entity.superAttack(target);
        assertEquals(100, target.health);
    }
}
