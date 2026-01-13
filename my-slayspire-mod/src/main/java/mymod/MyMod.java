package mymod;

import basemod.BaseMod;
import basemod.interfaces.EditCharactersSubscriber;
import basemod.interfaces.EditCardsSubscriber;
import basemod.interfaces.EditRelicsSubscriber;
import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.helpers.CardHelper;
import mymod.characters.MyCharacter;
import mymod.cards.Strike_MyChar;
import mymod.relics.StarterRelic;

public class MyMod implements EditCharactersSubscriber, EditCardsSubscriber, EditRelicsSubscriber {

    public static final String MOD_ID = "my-slayspire-mod";

    private static final String CHAR_IMG = "mymod/images/character/Solar_Flare_armor_female.png";

    // Card Backgrounds - using placeholders or the character image for now if files are missing
    // You should replace these with actual card background images
    private static final String ATTACK_CC = "mymod/images/512/bg_attack_default_gray.png";
    private static final String SKILL_CC = "mymod/images/512/bg_skill_default_gray.png";
    private static final String POWER_CC = "mymod/images/512/bg_power_default_gray.png";
    private static final String ENERGY_ORB_CC = "mymod/images/512/card_default_gray_orb.png";

    private static final String ATTACK_CC_PORTRAIT = "mymod/images/1024/bg_attack_default_gray.png";
    private static final String SKILL_CC_PORTRAIT = "mymod/images/1024/bg_skill_default_gray.png";
    private static final String POWER_CC_PORTRAIT = "mymod/images/1024/bg_power_default_gray.png";
    private static final String ENERGY_ORB_CC_PORTRAIT = "mymod/images/1024/card_default_gray_orb.png";

    private static final String CHAR_ENERGY_ORB = "mymod/images/char/default_gray_orb.png";

    public static final Color MY_COLOR = CardHelper.getColor(64.0f, 70.0f, 70.0f);

    public MyMod() {
        BaseMod.subscribe(this);

        BaseMod.addColor(MyCharacter.Enums.MY_CHARACTER_COLOR, MY_COLOR, MY_COLOR, MY_COLOR,
                MY_COLOR, MY_COLOR, MY_COLOR, MY_COLOR,
                ATTACK_CC, SKILL_CC, POWER_CC, ENERGY_ORB_CC,
                ATTACK_CC_PORTRAIT, SKILL_CC_PORTRAIT, POWER_CC_PORTRAIT,
                ENERGY_ORB_CC_PORTRAIT, CHAR_ENERGY_ORB);
    }

    public static String makeID(String idText) {
        return MOD_ID + ":" + idText;
    }

    @Override
    public void receiveEditCharacters() {
        BaseMod.addCharacter(new MyCharacter("My Character", MyCharacter.Enums.MY_CHARACTER),
                CHAR_IMG, CHAR_IMG, MyCharacter.Enums.MY_CHARACTER);
    }

    @Override
    public void receiveEditCards() {
        BaseMod.addCard(new Strike_MyChar());
    }

    @Override
    public void receiveEditRelics() {
        BaseMod.addRelicToCustomPool(new StarterRelic(), MyCharacter.Enums.MY_CHARACTER_COLOR);
    }
}