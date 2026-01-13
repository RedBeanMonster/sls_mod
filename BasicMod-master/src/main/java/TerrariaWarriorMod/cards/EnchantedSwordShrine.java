package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.character.MyCharacter;
import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class EnchantedSwordShrine extends BaseCard {
    public static final String ID = makeID("EnchantedSwordShrine"); // 需对应图片 EnchantedSwordShrine.png

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.NONE,
            1 // 基础费用
    );

    private static final int MAGIC = 3; // 生成数量

    public EnchantedSwordShrine() {
        super(ID, info);

        setMagic(MAGIC);
        setSelfRetain(true); // 保留
        setExhaust(true);    // 消耗
        setCostUpgrade(0);   // 升级后费用变为 0

        this.cardsToPreview = new SwordBeam(); // 预览衍生物
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 将 3 张剑气加入手牌
        addToBot(new MakeTempCardInHandAction(new SwordBeam(), magicNumber));
    }
}