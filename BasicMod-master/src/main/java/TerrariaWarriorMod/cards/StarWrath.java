package TerrariaWarriorMod.cards;

import TerrariaWarriorMod.character.MyCharacter;
import TerrariaWarriorMod.powers.SwordBeamDamagePower;
import TerrariaWarriorMod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;

public class StarWrath extends BaseCard {
    public static final String ID = makeID("StarWrath");

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            2 // 费用
    );

    private static final int DAMAGE_BOOST = 3;

    public StarWrath() {
        super(ID, info);
        setMagic(DAMAGE_BOOST);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. 施加增加伤害的能力
        addToBot(new ApplyPowerAction(p, p, new SwordBeamDamagePower(p, magicNumber)));

        // 2. 开启 AOE 模式 (通过一个自定义动作来修改已施加的能力)
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                AbstractPower power = p.getPower(SwordBeamDamagePower.POWER_ID);
                if (power instanceof SwordBeamDamagePower) {
                    ((SwordBeamDamagePower) power).setAOE(true);
                }
                this.isDone = true;
            }
        });
    }

    @Override
    public void upgrade() {
        if (!upgraded) {
            upgradeName();
            this.isInnate = true; // 升级后固有
            this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
            initializeDescription();
        }
    }
}