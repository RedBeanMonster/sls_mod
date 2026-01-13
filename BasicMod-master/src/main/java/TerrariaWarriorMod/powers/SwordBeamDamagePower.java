package TerrariaWarriorMod.powers;

import TerrariaWarriorMod.cards.SwordBeam;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;

public class SwordBeamDamagePower extends AbstractPower {
    public static final String POWER_ID = "TerrariaWarriorMod:SwordBeamDamagePower";
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    // 新增：标记是否为 AOE 模式
    public boolean isAOE = false;

    public SwordBeamDamagePower(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;
        this.loadRegion("strength"); // 建议替换为星星或愤怒的图标
        updateDescription();
    }

    // 新增：开启 AOE 模式的方法
    public void setAOE(boolean active) {
        this.isAOE = active;
        updateDescription();
    }

    @Override
    public void updateDescription() {
        // 基础描述
        StringBuilder sb = new StringBuilder();
        sb.append(DESCRIPTIONS[0]).append(amount).append(DESCRIPTIONS[1]);

        // 如果开启了 AOE，追加描述
        if (isAOE) {
            sb.append(DESCRIPTIONS[2]); // 对应 JSON 中的 " NL 剑气现在会攻击所有敌人。"
        }

        this.description = sb.toString();
    }

    @Override
    public float atDamageGive(float damage, DamageInfo.DamageType type, AbstractCard card) {
        if (card.cardID.equals(SwordBeam.ID)) {
            return damage + amount;
        }
        return damage;
    }
}
