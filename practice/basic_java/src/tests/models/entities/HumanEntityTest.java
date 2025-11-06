package tests.models.entities;

import enums.EntityType;
import models.entities.HumanEntity;
import models.entities.OgreEntity;
import org.junit.*;
import static org.junit.jupiter.api.Assertions.*;
public class HumanEntityTest {
    private HumanEntity entity;
    private OgreEntity target;

    @Before
    public void setUp(){
        entity = new HumanEntity();
        target = new OgreEntity();
    }
    @Test
    public void shouldReturnExceptedEntityType(){
        EntityType entityType = entity.getType();
        assertEquals(EntityType.HUMAN, entityType);
    }

    @Test
    public void attackShouldFailWhenNotEnoughMana(){
        entity.spell(target);
        assertEquals(300, target.health);
    }

    @Test
    public void shouldAttackAnTargetEntity(){
        entity.attack(target);
        assertEquals(285, target.health);
    }

    @Test
    public void shouldSuperAttackAnTargetEntity(){
        entity.superAttack(target);
        assertEquals(240, target.health);
    }

}
