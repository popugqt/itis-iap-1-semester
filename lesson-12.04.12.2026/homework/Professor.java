public class Professor extends Wizard implements Teacher {
    private String subject;
    private int experience;
    private int lessonsCount = 0;

    public Professor(String name, int age, int mana, int spellPower, String subject, int experience) {
        super(name, age, mana, spellPower);
        setSubject(subject);
        setExperience(experience);
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = MyMath.max(experience, 0);
    }

    public int getLessonsCount() {
        return lessonsCount;
    }

    @Override
    public String teach(HogwartsStudent student) {
        if (student == null) {
            return String.format(
                "%s, вам не удалось провести занятие - студент отсутствует",
                super.getName()
            );
        }

        if (super.getMana() < 5 || student.getKnowledgeLevel() >= 100) {
            return String.format(
                "%s, вам не удалось провести занятие для студента %s",
                super.getName(),
                student.getName()
            );
        }

        super.setMana(super.getMana() - 5);
        student.increaseKnowledge(10+getExperience()/2);
        student.addHousePoints(10);
        lessonsCount++;

        return String.format(
            "%s, вы успешно провели урок для %s",
            super.getName(),
            student.getName()
        );
    }

    public String teach(HogwartsStudent[] students) {
        if (students == null || students.length == 0) {
            return String.format(
                "%s, нет студентов для проведения занятия",
                super.getName()
            );
        }

        StringBuilder sb = new StringBuilder();

        for (int i=0; i<students.length; i++) {
            sb.append(String.format(
                "%d. %s%s",
                i+1,
                teach(students[i]),
                (students.length-i-1==0?"":"\n")
            ));
        }

        return sb.toString();
    }

    @Override
    public String getRole() {
        return "Профессор";
    }

    @Override
    public String toString() {
        return String.format(
            "%s,%nПредмет преподавания - %s,%nСтаж работы - %d,%nКоличество проведенных занятий - %d",
            super.toString(),
            getSubject(),
            getExperience(),
            getLessonsCount()
        );
    }
}