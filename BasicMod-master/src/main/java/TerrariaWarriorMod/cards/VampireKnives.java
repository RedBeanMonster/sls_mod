package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.character.MyCharacter;
import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class VampireKnives extends BaseCard {
    public static final String ID = makeID("VampireKnives");

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1 // 1 费
    );

    private static final int DAMAGE = 6;
    private static final int UPG_DAMAGE = 2; // 升级增加 2 点伤害
    private static final int HEAL = 2;
    private static final int UPG_HEAL = 1;   // 升级增加 1 点回复

    public VampireKnives() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(HEAL, UPG_HEAL); // 使用 Magic Number 存储回复量
        setExhaust(true); // 消耗
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 造成伤害
        addToBot(new DamageAction(
                m,
                new DamageInfo(p, damage, damageTypeForTurn),
                AbstractGameAction.AttackEffect.SLASH_DIAGONAL
        ));

        // 回复生命
        addToBot(new HealAction(p, p, magicNumber));
    }

    @Override
    public void upgrade() {
        if (!upgraded) {
            upgradeName();
            upgradeDamage(UPG_DAMAGE);
            upgradeMagicNumber(UPG_HEAL);
            initializeDescription();
        }
    }
}