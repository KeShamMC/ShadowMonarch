package com.spykesham.shadowmonarch.player;

public class MonarchData {
    public boolean hasDiedOnce = false;
    public boolean choicePending = false;
    public boolean awakened = false;
    public boolean systemDisabled = false;

    public int hunterLevel = 1;
    public int hunterXp = 0;

    public int crystalLevel = 1;
    public int crystalXp = 0;

    public int anchorLevel = 1;
    public int anchorXp = 0;

    public int totemLevel = 1;
    public int totemXp = 0;

    public int survivalLevel = 1;
    public int survivalXp = 0;

    public int dailyDay = 1;
    public boolean dailyCompleted = false;
    public long lastDailyDay = 0;

    public int crystalsPlacedToday = 0;
    public int crystalsBrokenToday = 0;
    public int anchorsUsedToday = 0;
    public int totemsPoppedToday = 0;
    public int enemyPopsToday = 0;
    public int winsToday = 0;

    public void addHunterXp(int amount) {
        hunterXp += amount;
        while (hunterXp >= xpNeeded(hunterLevel)) {
            hunterXp -= xpNeeded(hunterLevel);
            hunterLevel++;
        }
    }

    public void addCrystalXp(int amount) {
        crystalXp += amount;
        while (crystalXp >= xpNeeded(crystalLevel)) {
            crystalXp -= xpNeeded(crystalLevel);
            crystalLevel++;
        }
    }

    public void addAnchorXp(int amount) {
        anchorXp += amount;
        while (anchorXp >= xpNeeded(anchorLevel)) {
            anchorXp -= xpNeeded(anchorLevel);
            anchorLevel++;
        }
    }

    public void addTotemXp(int amount) {
        totemXp += amount;
        while (totemXp >= xpNeeded(totemLevel)) {
            totemXp -= xpNeeded(totemLevel);
            totemLevel++;
        }
    }

    public void addSurvivalXp(int amount) {
        survivalXp += amount;
        while (survivalXp >= xpNeeded(survivalLevel)) {
            survivalXp -= xpNeeded(survivalLevel);
            survivalLevel++;
        }
    }

    public int xpNeeded(int level) {
        return 100 + level * 25;
    }

    public String rank() {
        if (hunterLevel >= 100) return "Monarch";
        if (hunterLevel >= 75) return "S";
        if (hunterLevel >= 50) return "A";
        if (hunterLevel >= 35) return "B";
        if (hunterLevel >= 20) return "C";
        if (hunterLevel >= 10) return "D";
        return "E";
    }
}
