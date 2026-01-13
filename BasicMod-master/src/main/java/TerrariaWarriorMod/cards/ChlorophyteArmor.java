package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.character.MyCharacter;
import TerrariaWarriorMod.powers.ChlorophyteArmorPower;

import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class ChlorophyteArmor extends BaseCard {
    public static final String ID = makeID("ChlorophyteArmor");

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.POWER, // 确认为 POWER 类型
            CardRarity.RARE,
            CardTarget.SELF,
            1
    );

    private static final int MAGIC = 3; // 基础数值
    private static final int UPG_MAGIC = 2; // 升级 +2 (变为5)

    public ChlorophyteArmor() {
        super(ID, info);
        setMagic(MAGIC, UPG_MAGIC);
        this.cardsToPreview = new SwordBeam();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new ChlorophyteArmorPower(p, magicNumber)));
    }
}
