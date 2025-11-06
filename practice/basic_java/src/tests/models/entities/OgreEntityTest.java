package tests.models.entities;

import enums.EntityType;
import models.entities.HumanEntity;
import models.entities.OgreEntity;
import org.junit.*;
import static org.junit.jupiter.api.Assertions.*;

public class OgreEntityTest {
    private OgreEntity entity;
    private HumanEntity target;

    @Before
    public void setUp() {
        entity = new OgreEntity();
        target = new HumanEntity();
    }


    @Test
    public void shouldReturnExceptedEntityType(){
        EntityType entityType = entity.getType();
        assertEquals(EntityType.OGRE, entityType);
    }
    @Test
    public void attackShouldFailWhenNotEnoughMana(){
        entity.spell(target);
        assertEquals(100, target.health);
    }

    @Test
    public void shouldAttackAnTargetEntity(){
        entity.attack(target);
        assertEquals(85, target.health);
    }

    @Test
    public void shouldSuperAttackAnTargetEntity(){
        entity.superAttack(target);
        assertEquals(40, target.health);
    }
}
