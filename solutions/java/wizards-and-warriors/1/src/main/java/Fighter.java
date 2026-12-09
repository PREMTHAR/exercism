class Fighter {

    boolean isVulnerable() {
        return true;
    }

    int getDamagePoints(Fighter fighter) {
        return 1;
    }
}

// TODO: define the Warrior class
class Warrior extends Fighter { 

    @Override
    public String toString() {
        return "Fighter is a Warrior";
    }

    boolean isVulnerable() {
        return false;
    }

    int getDamagePoints(Fighter fighter) { 
        return fighter.isVulnerable() ? 10 : 6;
    }
}

// TODO: define the Wizard class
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

    boolean isVulnerable() {
        return vulnerableStatus;
    }

    int getDamagePoints(Fighter fighter) { 
        return getDamagePoints;
    }
}