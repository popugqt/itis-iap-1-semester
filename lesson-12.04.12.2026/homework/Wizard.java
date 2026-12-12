public abstract class Wizard {
    private final String name;
    private int age;
    private int mana;
    private int spellPower;
    private static int totalWizards;
    private final static int MAX_MANA = 100;
    private final static int MAX_SPELL_POWER = 50;

    public Wizard() {
        this("Unknown");
    }

    public Wizard(String name) {
        this(name, 11, 50, 10);
    }

    public Wizard(String name, int age, int mana, int spellPower) {
        this.name = name;
        setAge(age);
        setMana(mana);
        setSpellPower(spellPower);

        totalWizards++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = MyMath.max(age, 0);
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = MyMath.min(MyMath.max(mana, 0), MAX_MANA);
    }

    public int getSpellPower() {
        return spellPower;
    }

    public void setSpellPower(int spellPower) {
        this.spellPower = MyMath.min(MyMath.max(spellPower, 0), MAX_SPELL_POWER);
    }

    public static int getTotalWizards() {
        return totalWizards;
    }

    public String castSpell(String spellName) {
        if (getMana() < 10) {
            return String.format(
                "%s, вам не удалось применить заклинание!",
                getName()
            );
        }

        setMana(getMana()-10);
        setSpellPower(getSpellPower()+5);

        return String.format(
            "%s применил %s!",
            getName(),
            spellName
        );
    }

    public String castSpell() {
        return castSpell("Lumos");
    }

    public String castSpell(String spellName, int power) {
        if (getMana() < power || power <= 0) {
            return String.format(
                "%s, вам не удалось применить заклинание!",
                getName()
            );
        }

        setMana(getMana()-power);
        setSpellPower(getSpellPower()+power);

        return String.format(
            "%s применил %s!",
            getName(),
            spellName
        );
    }

    public String rechargeMana(int amount) {
        if (getMana() == MAX_MANA || amount <= 0) {
            return String.format(
                "%s, вам не удалось восстановить ману!",
                getName()
            );
        }

        setMana(getMana() + amount);
        return String.format(
            "%s, вы успешно восстановили %d единиц маны!",
            getName(),
            amount
        );
    }

    public String getStatus() {
        if (mana == 0) {
            return "Магическая энергия исчерпана";
        } else if (mana <= 20) {
            return "Уставший";
        } else if (mana <= 50) {
            return "В хорошем состоянии";
        } else {
            return "Готов к приключениям";
        }
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return String.format(
            "--- Информация ---%n%nИмя - %s,%nВозраст - %d,%nРоль - %s,%nМана - %d,%nСила заклинания - %d,%nСтатус - %s",
            getName(),
            getAge(),
            getRole(),
            getMana(),
            getSpellPower(),
            getStatus()
        );
    }
}