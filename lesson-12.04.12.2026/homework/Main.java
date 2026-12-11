public class Main {
    public static void main(String[] main) {
        HogwartsStudent harry = new HogwartsStudent("Гарри", 15, 30, 20, House.Gryffindor);
        HogwartsStudent ron = new HogwartsStudent("Рон", 15, 5, 10, House.Gryffindor);
        HogwartsStudent hermione = new HogwartsStudent("Гермиона", 15, 80, 35, House.Gryffindor);
        HogwartsStudent draco = new HogwartsStudent("Драко", 15, 40, 25, House.Slytherin);

        Professor mcgonagall = new Professor("Макгонагалл", 60, 50, 45, "Трансфигурация", 20);
        Professor flitwick = new Professor("Флитвик", 55, 70, 40, "Заклинания", 15);

        Wizard[] wizards = {harry, ron, hermione, draco, mcgonagall, flitwick};
        Hogwarts hogwarts = new Hogwarts("Хогвартс", wizards);

        print("=== 1. Все участники школы ===");
        print(hogwarts.displayAllWizards());

        print("=== 2. Три варианта castSpell ===");
        print(harry.castSpell());
        print(hermione.castSpell("Экспекто Патронум"));
        print(draco.castSpell("Авада Кедавра", 15));

        print("=== 3. Недостаточно маны ===");
        print(ron.castSpell());

        print("=== 4. Самостоятельное обучение ===");
        print(harry.study());
        print(ron.study());

        print("=== 5. Индивидуальное занятие ===");
        print(mcgonagall.teach(harry));

        print("=== 5. Групповое занятие ===");
        HogwartsStudent[] group = {harry, ron, hermione, draco};
        print(flitwick.teach(group));

        print("=== 6. Слабейший волшебник + восстановление ===");
        Wizard weakest = hogwarts.findWeakestWizard();
        print(String.format("Слабейший: %s (мана = %d)", weakest.getName(), weakest.getMana()));
        print(weakest.rechargeMana(20));

        print("=== 7. Лучший студент ===");
        HogwartsStudent best = hogwarts.findBestStudent();
        print(String.format("Лучший студент: %s (знания = %d)", best.getName(), best.getKnowledgeLevel()));

        print("=== 8. Баллы факультетов ===");
        print(String.format("Гриффиндор: %d", hogwarts.getHousePoints(House.Gryffindor)));
        print(String.format("Слизерин: %d", hogwarts.getHousePoints(House.Slytherin)));

        print("=== 9. Средняя мана ===");
        print(String.format("Средняя мана: %.2f", hogwarts.getAverageMana()));

        print("=== 10. Приглашенный преподаватель (анонимный класс) ===");
        Teacher guest = new Teacher() {
            @Override
            public String getSubject() {
                return "История магии";
            }

            @Override
            public String teach(HogwartsStudent student) {
                if (student == null) {
                    return "Студент отсутствует, занятие не проведено";
                }

                if (student.getKnowledgeLevel() >= 100) {
                    return String.format(
                        "%s, занятие не проведено - уровень знаний уже максимальный",
                        student.getName()
                    );
                }

                student.increaseKnowledge(20);
                student.addHousePoints(5);

                return String.format(
                    "%s, вы успешно посетили мастер-класс по %s",
                    student.getName(),
                    getSubject()
                );
            }
        };
        print(hogwarts.conductLesson(guest));

        print("=== 11. Teacher[] общий цикл ===");
        Teacher[] teachers = {mcgonagall, flitwick, guest};
        for (int i=0; i<teachers.length; i++) {
            print(String.format("--- %s ---", teachers[i].getSubject()));
            print(hogwarts.conductLesson(teachers[i]));
        }

        print("=== 12. Всего создано волшебников ===");
        print(String.format("Всего волшебников: %d", Wizard.getTotalWizards()));
    }

    public static void print(String message) {
        System.out.println(message);
    }
}