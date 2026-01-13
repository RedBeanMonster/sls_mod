package mymod.characters;

import basemod.abstracts.CustomPlayer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CharacterStrings;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import mymod.MyMod;
import com.evacipated.cardcrawl.modthespire.lib.SpireEnum;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.core.EnergyManager;
import com.megacrit.cardcrawl.screens.CharSelectInfo;
import java.util.ArrayList;

public class MyCharacter extends CustomPlayer {
    public static final String ID = MyMod.makeID("MyCharacter");
    private static final CharacterStrings characterStrings = CardCrawlGame.languagePack.getCharacterString(ID);

    public static class Enums {
        @SpireEnum
        public static AbstractPlayer.PlayerClass MY_CHARACTER;
        @SpireEnum(name = "MY_CHARACTER_COLOR")
        public static AbstractCard.CardColor MY_CHARACTER_COLOR;
        @SpireEnum(name = "MY_CHARACTER_COLOR") @SuppressWarnings("unused")
        public static CardLibrary.LibraryType MY_CHARACTER_LIBRARY_COLOR;
    }

    public MyCharacter(String name, AbstractPlayer.PlayerClass setClass) {
        super(name, setClass, null, null, null, (String)null);

        initializeClass(null,
                "mymod/images/char/shoulder2.png",
                "mymod/images/char/shoulder.png",
                "mymod/images/char/corpse.png",
                getLoadout(), 20.0F, -10.0F, 220.0F, 290.0F, new EnergyManager(3));
    }

    @Override
    public ArrayList<String> getStartingDeck() {
        ArrayList<String> retVal = new ArrayList<>();
        retVal.add("mymod:Strike_MyChar");
        return retVal;
    }

    @Override
    public ArrayList<String> getStartingRelics() {
        ArrayList<String> retVal = new ArrayList<>();
        retVal.add("mymod:StarterRelic");
        return retVal;
    }

    @Override
    public CharSelectInfo getLoadout() {
        return new CharSelectInfo("My Character", "My Character Description",
                75, 75, 0, 99, 5,
                this, getStartingRelics(), getStartingDeck(), false);
    }

    @Override
    public String getTitle(AbstractPlayer.PlayerClass playerClass) {
        return "My Character";
    }

    @Override
    public AbstractCard.CardColor getCardColor() {
        return Enums.MY_CHARACTER_COLOR;
    }

    @Override
    public Color getCardRenderColor() {
        return com.badlogic.gdx.graphics.Color.RED;
    }

    @Override
    public AbstractCard getStartCardForEvent() {
        return new mymod.cards.Strike_MyChar();
    }

    @Override
    public Color getCardTrailColor() {
        return com.badlogic.gdx.graphics.Color.RED;
    }

    @Override
    public int getAscensionMaxH() {
        return 20;
    }

    @Override
    public BitmapFont getEnergyNumFont() {
        return com.megacrit.cardcrawl.helpers.FontHelper.energyNumFontRed;
    }

    @Override
    public void doCharSelectScreenSelectEffect() {
        // Sound effect
    }

    @Override
    public String getCustomModeCharacterButtonSoundKey() {
        return "ATTACK_HEAVY";
    }

    @Override
    public String getVampireText() {
        return "Vampire text for MyCharacter";
    }

    @Override
    public String getLocalizedCharacterName() {
        return "My Character";
    }

    @Override
    public AbstractPlayer newInstance() {
        return new MyCharacter(this.name, this.chosenClass);
    }
}