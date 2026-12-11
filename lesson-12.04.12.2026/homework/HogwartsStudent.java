public class HogwartsStudent extends Wizard {
    private House house;
    private int housePoints = 0;
    private int knowledgeLevel = 0;
    private final static int MAX_KNOWLEDGE_LEVEL = 100;

    public HogwartsStudent(String name, int age, int mana, int spellPower, House house) {
        super(name, age, mana, spellPower);
        setHouse(house);
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    public int getHousePoints() {
        return housePoints;
    }

    public void setHousePoints(int housePoints) {
        this.housePoints = MyMath.max(housePoints, 0);
    }

    public int getKnowledgeLevel() {
        return knowledgeLevel;
    }

    public void setKnowledgeLevel(int knowledgeLevel) {
        this.knowledgeLevel = MyMath.min(MyMath.max(knowledgeLevel, 0), MAX_KNOWLEDGE_LEVEL);
    }

    public void addHousePoints(int points) {
        if (points <= 0) return;

        setHousePoints(getHousePoints()+points);
    }

    public void removeHousePoints(int points) {
        if (points <= 0) return;

        setHousePoints(getHousePoints()-points);
    }

    public void increaseKnowledge(int amount) {
        if (amount <= 0) return;
        setKnowledgeLevel(getKnowledgeLevel()+amount);
    }

    public String study() {
        if (super.getMana() < 10 || getKnowledgeLevel() >= MAX_KNOWLEDGE_LEVEL) {
            return String.format(
                "%s, попытка учиться не удалась =)",
                super.getName()
            );
        }

        super.setMana(super.getMana()-10);
        increaseKnowledge(10);
        addHousePoints(5);

        return String.format(
            "%s, вы успешно сходили на занятие!",
            super.getName()
        );
    }

    @Override
    public String getRole() {
        return "Студент";
    }

    @Override
    public String toString() {
        return String.format(
            "%s%nФакультет - %s,%nЗаработанные баллы - %d,%nУровень знаний - %d",
            super.toString(),
            getHouse(),
            getHousePoints(),
            getKnowledgeLevel()
        );
    }
}