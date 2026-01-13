package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class EnchantedSwordBeam extends BaseCard {
    public static final String ID = makeID("EnchantedSwordBeam");
    private static final CardStats info = new CardStats(
            CardColor.COLORLESS, // 衍生卡通常用无色，或者你也可以用角色色
            CardType.ATTACK,
            CardRarity.SPECIAL,
            CardTarget.ENEMY,
            0
    );

    public EnchantedSwordBeam() {
        super(ID, info);
        setDamage(3, 2); // 基础3伤害，升级后5伤害
        setExhaust(true); // 消耗
        setEthereal(true); // 虚无
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
        addToBot(new DrawCardAction(1));
    }
}

