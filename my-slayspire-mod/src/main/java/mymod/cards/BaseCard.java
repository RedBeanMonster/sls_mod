package mymod.cards;

import basemod.abstracts.CustomCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.CardStrings;

public abstract class BaseCard extends CustomCard {

    public BaseCard(String id, String name, String img, int cost, String rawDescription, CardType type, CardColor color, CardRarity rarity, CardTarget target) {
        super(id, name, img, cost, rawDescription, type, color, rarity, target);
    }

    public abstract void use(AbstractPlayer player, AbstractMonster monster); // Method to be implemented by subclasses for card effects

    public void upgrade() {
        // Logic for upgrading the card, e.g., increasing damage or reducing cost
    }
}