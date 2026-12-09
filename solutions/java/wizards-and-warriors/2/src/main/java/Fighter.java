class Fighter {

    boolean isVulnerable() {
        return true;
    }

    int getDamagePoints(Fighter fighter) {
        return 1;
    }
}

class Warrior extends Fighter { 

    @Override
    public String toString() {
        return "Fighter is a Warrior";
    }

    @Override
    boolean isVulnerable() {
        return false;
    }

    @Override
    int getDamagePoints(Fighter fighter) { 
        return fighter.isVulnerable() ? 10 : 6;
    }
}

class Wizard extends Fighter { 

    int getDamagePoints = 3;
    boolean vulnerableStatus = true;

    @Override
    public String toString() {
        return "Fighter is a Wizard";
    }

    void prepareSpell() {
        vulnerableStatus = false;
        getDamagePoints = 12;
    }

    @Override
    boolean isVulnerable() {
        return vulnerableStatus;
    }

    @Override
    int getDamagePoints(Fighter fighter) { 
        return getDamagePoints;
    }
}