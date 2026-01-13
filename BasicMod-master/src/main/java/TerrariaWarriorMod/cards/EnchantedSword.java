package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class EnchantedSword extends BaseCard {
    public static final String ID = makeID("EnchantedSword");
    private static final CardStats info = new CardStats(
            CardColor.RED, //TODO: 替换为你的角色颜色
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );

    public EnchantedSword() {
        super(ID, info);
        setDamage(8, 3); // 基础8，升级+3 -> 11
        this.cardsToPreview = new EnchantedSwordBeam(); // 修复: 直接赋值给 cardsToPreview 字段
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. 造成物理伤害
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));

        // 2. 生成剑气加入手牌
        AbstractCard beam = new EnchantedSwordBeam();
        if (this.upgraded) {
            beam.upgrade(); // 如果附魔剑升级了，生成的剑气也升级
        }
        addToBot(new MakeTempCardInHandAction(beam, 1));
    }
}
