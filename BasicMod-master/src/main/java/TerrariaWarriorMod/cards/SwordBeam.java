package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.character.MyCharacter;
import TerrariaWarriorMod.powers.SwordBeamDamagePower;
import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;

public class SwordBeam extends BaseCard {
    public static final String ID = makeID("SwordBeam");

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.SPECIAL,
            CardTarget.ENEMY, // 初始默认是单体
            0
    );

    private static final int DAMAGE = 4;
    private static final int UPG_DAMAGE = 2;

    public SwordBeam() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setExhaust(true);
    }

    // 辅助方法：检查是否开启了 AOE
    private boolean isAOE() {
        AbstractPlayer p = AbstractDungeon.player;
        if (p == null) return false;
        AbstractPower power = p.getPower(SwordBeamDamagePower.POWER_ID);
        return power instanceof SwordBeamDamagePower && ((SwordBeamDamagePower) power).isAOE;
    }

    @Override
    public void applyPowers() {
        boolean aoe = isAOE();
        this.isMultiDamage = aoe;
        // 关键修复：如果是 AOE 模式，将目标类型改为 ALL_ENEMY，这样就不需要选目标了
        this.target = aoe ? CardTarget.ALL_ENEMY : CardTarget.ENEMY;

        super.applyPowers();
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        boolean aoe = isAOE();
        this.isMultiDamage = aoe;
        // 关键修复：同上，确保计算伤害时目标类型也正确
        this.target = aoe ? CardTarget.ALL_ENEMY : CardTarget.ENEMY;

        super.calculateCardDamage(mo);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean aoe = isAOE();

        if (aoe) {
            // 强制刷新伤害数组，防止空指针
            this.isMultiDamage = true;
            this.calculateCardDamage(null);

            // 群体攻击
            addToBot(new DamageAllEnemiesAction(
                    p,
                    this.multiDamage,
                    this.damageTypeForTurn,
                    AbstractGameAction.AttackEffect.SLASH_HORIZONTAL
            ));
        } else {
            // 单体攻击
            addToBot(new DamageAction(
                    m,
                    new DamageInfo(p, damage, damageTypeForTurn),
                    AbstractGameAction.AttackEffect.SLASH_HORIZONTAL
            ));
        }

        addToBot(new DrawCardAction(1));
    }
}
