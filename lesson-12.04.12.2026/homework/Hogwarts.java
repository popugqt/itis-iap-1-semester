public class Hogwarts {
    private String name;
    private Wizard[] wizards;

    public Hogwarts(String name, Wizard[] wizards) {
        setName(name);
        setWizards(wizards);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Wizard[] getWizards() {
        return wizards;
    }

    public void setWizards(Wizard[] wizards) {
        if (wizards == null) {
            this.wizards = new Wizard[0];
            return;
        }

        this.wizards = new Wizard[wizards.length];

        for (int i=0; i<wizards.length; i++) {
            this.wizards[i] = wizards[i];
        }
    }

    public String displayAllWizards() {
        if (wizards.length == 0) {
            return "В школе нет волшебников";
        }

        StringBuilder sb = new StringBuilder();

        for (int i=0; i<wizards.length; i++) {
            sb.append(String.format(
                "%d. %s%s",
                i+1,
                wizards[i],
                (wizards.length-i-1==0?"":"\n")
            ));
        }

        return sb.toString();
    }

    public String castSpells() {
        if (wizards.length == 0) {
            return "В школе нет волшебников";
        }

        StringBuilder sb = new StringBuilder();

        for (int i=0; i<wizards.length; i++) {
            sb.append(String.format(
                "%d. %s%s",
                i+1,
                wizards[i].castSpell(),
                (wizards.length-i-1==0?"":"\n")
            ));
        }

        return sb.toString();
    }

    public double getAverageMana() {
        if (wizards.length == 0) {
            return 0;
        }

        int sum = 0;
        for (int i=0; i<wizards.length; i++) {
            sum += wizards[i].getMana();
        }

        return (double) sum / wizards.length;
    }

    public Wizard findWeakestWizard() {
        if (wizards.length == 0) {
            return null;
        }

        Wizard weakest = wizards[0];
        for (int i=1; i<wizards.length; i++) {
            if (wizards[i].getMana() < weakest.getMana()) {
                weakest = wizards[i];
            }
        }

        return weakest;
    }

    public HogwartsStudent findBestStudent() {
        HogwartsStudent best = null;

        for (int i=0; i<wizards.length; i++) {
            if (!(wizards[i] instanceof HogwartsStudent)) continue;

            HogwartsStudent student = (HogwartsStudent) wizards[i];
            if (best == null || student.getKnowledgeLevel() > best.getKnowledgeLevel()) {
                best = student;
            }
        }

        return best;
    }

    public int getHousePoints(House house) {
        if (house == null) {
            return 0;
        }

        int total = 0;
        for (int i=0; i<wizards.length; i++) {
            if (!(wizards[i] instanceof HogwartsStudent)) continue;

            HogwartsStudent student = (HogwartsStudent) wizards[i];
            if (student.getHouse() == house) {
                total += student.getHousePoints();
            }
        }

        return total;
    }

    public String rechargeAll(int amount) {
        if (wizards.length == 0) {
            return "В школе нет волшебников";
        }

        StringBuilder sb = new StringBuilder();

        for (int i=0; i<wizards.length; i++) {
            sb.append(String.format(
                "%d. %s%s",
                i+1,
                wizards[i].rechargeMana(amount),
                (wizards.length-i-1==0?"":"\n")
            ));
        }

        return sb.toString();
    }

    public String conductLesson(Teacher teacher) {
        if (wizards.length == 0) {
            return "В школе нет волшебников";
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;

        for (int i=0; i<wizards.length; i++) {
            if (!(wizards[i] instanceof HogwartsStudent)) continue;

            HogwartsStudent student = (HogwartsStudent) wizards[i];
            sb.append(String.format(
                "%d. %s%n",
                ++count,
                teacher.teach(student)
            ));
        }

        if (count == 0) {
            return "В школе нет студентов";
        }

        return sb.toString();
    }
}