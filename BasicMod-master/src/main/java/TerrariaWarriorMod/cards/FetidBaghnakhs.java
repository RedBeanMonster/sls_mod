package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.character.MyCharacter;
import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class FetidBaghnakhs extends BaseCard {
    public static final String ID = makeID("FetidBaghnakhs"); // 需对应图片 FetidBaghnakhs.png

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1 // 能耗
    );

    private static final int DAMAGE = 2;
    private static final int HIT_COUNT = 5;
    private static final int UPG_HIT_COUNT = 1; // 升级增加 1 次攻击段数

    public FetidBaghnakhs() {
        super(ID, info);

        setDamage(DAMAGE); // 伤害不随升级变化
        setMagic(HIT_COUNT, UPG_HIT_COUNT); // 设置攻击次数，第二个参数为升级增量
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (int i = 0; i < magicNumber; i++) {
            // 为了视觉效果，交替使用不同的斩击特效
            AbstractGameAction.AttackEffect effect = (i % 2 == 0)
                    ? AbstractGameAction.AttackEffect.SLASH_DIAGONAL
                    : AbstractGameAction.AttackEffect.SLASH_VERTICAL;

            addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), effect));
        }
    }
}