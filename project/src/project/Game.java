package project;

public class Game {
    private static final int MAX_SIZE = 18;
    private static final int WATER_GROWTH = 2;

    private final Tree tree;
    private final Screen screen;

    public Game(Tree tree) {
        this.tree = tree;
        this.screen = new Screen(tree);

        while (true) {
            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();
            Screen.print("");
            Screen.print("Выберите режим игры:");
            Screen.print("1 - Визуальная новелла");
            Screen.print("2 - Кража подарков");
            Screen.print("3 - Полить ёлку");
            Screen.print("0 - Назад");

            String choice = Screen.input("> ").trim();

            if ("1".equals(choice)) {
                startVisualNovel();
            } else if ("2".equals(choice)) {
                startStealGift();
            } else if ("3".equals(choice)) {
                waterTree();
            } else if ("0".equals(choice)) {
                break;
            } else {
                Screen.print("Неверный выбор. Попробуйте снова.");
                Screen.input("Нажмите Enter...");
            }
        }
    }

    private String giftWord(int count) {
        int mod100 = count % 100;
        int mod10 = count % 10;

        if (mod100 >= 11 && mod100 <= 14) {
            return "подарков";
        }
        if (mod10 == 1) {
            return "подарок";
        }
        if (mod10 >= 2 && mod10 <= 4) {
            return "подарка";
        }
        return "подарков";
    }

    public void waterTree() {
        Screen.clear();
        screen.printModel();
        screen.printTreeInfo();

        int currentSize = tree.getSize();

        if (currentSize >= MAX_SIZE) {
            screen.printTreePhrase("Спасибо, но я уже выросла до самого потолка! Больше воды мне не нужно.");
            screen.printPlayerPhrase("Какая же ты большая.");
            Screen.input("Нажмите Enter, чтобы вернуться в меню...");
            return;
        }

        int newSize = currentSize + WATER_GROWTH;
        if (newSize > MAX_SIZE) {
            newSize = MAX_SIZE;
        }

        tree.setSize(newSize);
        tree.setState(State.Joy);

        Screen.clear();
        screen.printModel();
        screen.printTreeInfo();
        screen.printSystemNotification("Размер увеличен до " + newSize);
        screen.printTreePhrase("Ой, какая прохладная вода! Я чувствую, как расту и веселею!");
        screen.printPlayerPhrase("Расти большой и красивой.");
        Screen.input("Нажмите Enter, чтобы вернуться в меню...");
    }

    public void startVisualNovel() {
        Screen.clear();
        screen.printModel();
        screen.printTreeInfo();
        screen.printTreePhrase("Привет... Как хорошо, что ты зашёл в этот тихий вечер.");
        screen.printPlayerPhrase("Привет! Я решил проведать тебя.");
        Screen.input("Нажмите Enter...");

        Screen.clear();
        screen.printModel();
        screen.printTreeInfo();
        screen.printTreePhrase("Скажи, а зачем ты пришёл ко мне?");
        Screen.print("1 - Я пришёл полюбоваться тобой");
        Screen.print("2 - Ты сегодня такая красивая");
        Screen.print("3 - Я пришёл забрать твои подарки");
        Screen.print("4 - Просто мимо проходил");

        String answer1 = Screen.input("> ").trim();

        if ("1".equals(answer1)) {
            tree.setState(State.Joy);
            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();
            screen.printTreePhrase("Ой, как приятно! Мои ветки сразу повеселели.");
            screen.printPlayerPhrase("Тебе очень идёт это настроение.");
        } else if ("2".equals(answer1)) {
            tree.setState(State.Confusion);
            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();
            screen.printTreePhrase("Ч-что? Ты это серьёзно?.. У меня даже гирлянда засмущалась.");
            screen.printPlayerPhrase("Конечно, я говорю искренне.");
        } else if ("3".equals(answer1)) {
            tree.setState(State.Sorrow);
            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();
            screen.printTreePhrase("Ох... Я так надеялась, что ты пришёл просто поговорить.");
            screen.printPlayerPhrase("Ладно-ладно, я пошутил.");
        } else {
            tree.setState(State.Normal);
            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();
            screen.printTreePhrase("Понятно... Всё равно я рада, что ты задержался.");
            screen.printPlayerPhrase("У тебя здесь очень уютно.");
        }

        Screen.input("Нажмите Enter...");

        Screen.clear();
        screen.printModel();
        screen.printTreeInfo();
        screen.printTreePhrase("А что тебе больше всего нравится в зимних праздниках?");
        Screen.print("1 - Снег и тёплый свет");
        Screen.print("2 - Подарки и сюрпризы");
        Screen.print("3 - Тишина и одиночество");

        String answer2 = Screen.input("> ").trim();

        if ("1".equals(answer2)) {
            tree.setState(State.Joy);
            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();
            screen.printTreePhrase("Как чудесно! Я тоже люблю, когда вокруг всё сияет.");
            screen.printPlayerPhrase("А ещё здорово смотреть на тебя.");
        } else if ("2".equals(answer2)) {
            tree.setState(State.Amaze);
            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();
            screen.printTreePhrase("Подарки? Ох! Только не говори, что ты положил глаз на мои...");
            screen.printPlayerPhrase("Я просто пошутил, не волнуйся.");
        } else {
            tree.setState(State.Sorrow);
            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();
            screen.printTreePhrase("Одиночество... Знакомое чувство. Но теперь ты здесь.");
            screen.printPlayerPhrase("Я побуду с тобой ещё немного.");
        }

        tree.setState(State.Confusion);
        Screen.input("Нажмите Enter...");

        Screen.clear();
        screen.printModel();
        screen.printTreeInfo();
        screen.printTreePhrase("Спасибо, что выслушал меня. Заходи ещё!");
        screen.printPlayerPhrase("Обязательно зайду.");
        Screen.input("Нажмите Enter, чтобы вернуться в меню...");
    }

    public void startStealGift() {
        Screen.clear();
        screen.printModel();
        screen.printTreeInfo();

        if (!(tree instanceof StealGiftInterface)) {
            screen.printSystemNotification("Это дерево не охраняет подарки");
            screen.printTreePhrase("У меня нет подарков, которые можно украсть.");
            Screen.input("Нажмите Enter, чтобы вернуться в меню...");
            return;
        }

        StealGiftInterface guard = (StealGiftInterface) tree;

        while (true) {
            StealGiftInterface.Gift[] gifts = guard.getGifts();

            if (gifts.length == 0) {
                Screen.clear();
                screen.printModel();
                screen.printTreeInfo();
                screen.printSystemNotification("Подарков не осталось");
                screen.printTreePhrase("Ты забрал всё, что у меня было...");
                screen.printPlayerPhrase("Ладно ты, не растраивайся. Я принесу тебе другие подарки на новый год!");

                tree.setState(State.Amaze);
                Screen.input("Нажмите Enter...");

                Screen.clear();
                screen.printModel();
                screen.printTreeInfo();
                screen.printTreePhrase("Правда!?\nУраа, тогда давай поскорее увидемся снова!");
                screen.printPlayerPhrase("Ага");
                Screen.input("Нажмите Enter, чтобы вернуться в меню...");
                break;
            }

            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();

            if (tree.getState() == State.Sorrow) {
                screen.printTreePhrase(
                    "Опять ты пытаешься обокрасть меня ;(\nУ меня осталось только: "
                    + gifts.length + " " + giftWord(gifts.length)
                );
            } else {
                screen.printTreePhrase("Попробуй украсть мои подарки :3\nУ меня их: " + gifts.length);
            }

            Screen.print("");
            Screen.print("Выберите подарок:");

            for (int i = 0; i < gifts.length; i++) {
                Screen.print((i + 1) + " - " + gifts[i]);
            }
            Screen.print("0 - Назад");

            String choice = Screen.input("> ").trim();

            if ("0".equals(choice)) {
                break;
            }

            int index;
            try {
                index = Integer.parseInt(choice) - 1;
            } catch (NumberFormatException e) {
                Screen.print("Введите номер подарка.");
                Screen.input("Нажмите Enter...");
                continue;
            }

            if (index < 0 || index >= gifts.length) {
                Screen.print("Неверный выбор.");
                Screen.input("Нажмите Enter...");
                continue;
            }

            boolean refusedLastGift = gifts.length == 1 && tree.getState() == State.Sorrow;

            StealGiftInterface.Gift target = gifts[index];
            StealGiftInterface.StealResult result = guard.StealGift(target);

            Screen.clear();
            screen.printModel();
            screen.printTreeInfo();

            if (result == StealGiftInterface.StealResult.SUCCESS) {
                tree.setState(State.Sorrow);
                Screen.clear();
                screen.printModel();
                screen.printTreeInfo();
                screen.printSystemNotification("Украдено: " + target);
                screen.printTreePhrase("Ах! Ты стащил " + target + "!");
                screen.printPlayerPhrase("Спасибо за подарочек!");
            } else if (refusedLastGift) {
                Screen.clear();
                screen.printModel();
                screen.printTreeInfo();
                screen.printSystemNotification("Ёлка не отдаёт последний подарок");
                screen.printTreePhrase("Нет... Это мой последний подарок!\nЯ не отдам его, пока мне так грустно ;(");
                screen.printPlayerPhrase("Ладно, попробую тебя сначала развеселить.");
            } else {
                tree.setState(State.Amaze);
                Screen.clear();
                screen.printModel();
                screen.printTreeInfo();
                screen.printSystemNotification("Кража не удалась");
                screen.printTreePhrase("Не выйдет! Я внимательно слежу за своими подарками.");
                screen.printPlayerPhrase("В следующий раз получится.");
            }

            Screen.input("Нажмите Enter...");
        }
    }
}