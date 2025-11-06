package tests.models.attacks;

import enums.AttackType;
import models.attacks.MagicAttack;
import models.entities.HumanEntity;
import models.entities.UndeadEntity;
import org.junit.*;

import static org.junit.jupiter.api.Assertions.*;

public class MagicAttackTest {
    private MagicAttack magicAttack;
    private HumanEntity human;
    private UndeadEntity undead;

    @Before
    public void setUp(){
        magicAttack = new MagicAttack();
        human = new HumanEntity();
        undead = new UndeadEntity();
    }

    @Test
    public void shouldReturnExpectedAttackStaminaCost(){
        int staminaCost = magicAttack.getStaminaCost();
        assertEquals(15, staminaCost);
    }

    @Test
    public void shouldReturnExpectedAttackManaCost(){
        int manaCost = magicAttack.getManaCost();
        assertEquals(10, manaCost);
    }

    @Test
    public void shouldReturnAttackDamage(){
        int damage = magicAttack.getDamage();
        assertEquals(14, damage);
    }

    @Test
    public void shouldReturnMagicAttackType(){
        AttackType attackType = magicAttack.getType();
        assertEquals(AttackType.MAGIC, attackType);
    }

    @Test
    public void shouldCanSpell(){
        boolean canSpell = magicAttack.canSpell(undead.mana);
        assertTrue(canSpell);
    }

    @Test
    public void shouldCantSpell(){
        boolean canSpell = magicAttack.canSpell(human.mana);
        assertFalse(canSpell);
    }

    @Test
    public void doesExecuteAndReduceTargetHealth(){
        magicAttack.execute(undead, human);
        assertEquals(86, human.health);
    }

    @Test
    public void doesNotExecuteWhenCannotAttack(){
        magicAttack.execute(human, undead);
        assertEquals(100, undead.health);
    }
}