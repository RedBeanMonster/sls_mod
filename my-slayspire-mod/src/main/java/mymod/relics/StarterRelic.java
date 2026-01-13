package mymod.relics;

import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.relics.AbstractRelic;

public class StarterRelic extends CustomRelic {
    public static final String ID = "mymod:StarterRelic";

    public StarterRelic() {
        super(ID, new Texture("mymod/images/relics/starter_relic.png"), RelicTier.STARTER, LandingSound.CLINK);
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0]; // Add your description in localization file
    }

    @Override
    public void atBattleStart() {
        // Implement the effect of the relic at the start of battle
    }

    @Override
    public AbstractRelic makeCopy() {
        return new StarterRelic();
    }
}