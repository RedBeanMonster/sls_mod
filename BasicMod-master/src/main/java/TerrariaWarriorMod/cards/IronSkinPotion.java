package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.character.MyCharacter;
import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.PlatedArmorPower;

public class IronSkinPotion extends BaseCard {
    public static final String ID = makeID("IronSkinPotion");

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1 // 1 费
    );

    private static final int BLOCK = 8;
    private static final int UPG_BLOCK = 3; // 升级 +3 格挡 (8 -> 11)

    private static final int MAGIC = 2;
    private static final int UPG_MAGIC = 1; // 升级 +1 多层护甲 (2 -> 3)

    public IronSkinPotion() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
        setMagic(MAGIC, UPG_MAGIC);
        setExhaust(true); // 消耗
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 获得格挡
        addToBot(new GainBlockAction(p, p, block));

        // 获得多层护甲
        addToBot(new ApplyPowerAction(p, p, new PlatedArmorPower(p, magicNumber), magicNumber));
    }
}
