package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.character.MyCharacter;
import TerrariaWarriorMod.util.CardStats;
import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static TerrariaWarriorMod.BasicMod.characterPath;
import static TerrariaWarriorMod.BasicMod.makeID;

public class BeamSword extends BaseCard {
    public static final String ID = makeID("BeamSword"); // 图片名需与此ID后缀一致，即 BeamSword.png

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1 // 能耗
    );

    private static final int DAMAGE = 9;
    private static final int UPG_DAMAGE = 3;

    public BeamSword() {
        super(ID, info);

        // 设置基础伤害和升级后的伤害增量
        setDamage(DAMAGE, UPG_DAMAGE);

        // 预览衍生物卡牌 (确保 SwordBeam 类存在)
        this.cardsToPreview = new SwordBeam();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 造成伤害
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_HEAVY));

        // 生成剑气加入手牌
        addToBot(new MakeTempCardInHandAction(new SwordBeam(), 1));
    }
}
