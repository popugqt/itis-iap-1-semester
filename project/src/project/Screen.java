package project;

import ru.sevenasp.escapecodes.ClearScreen;
import ru.sevenasp.escapecodes.Color;
import ru.sevenasp.escapecodes.CursorShape;
import ru.sevenasp.escapecodes.TerminalMode;

import java.util.Scanner;

public class Screen {
    public static final Scanner scanner = new Scanner(System.in);
    private final Tree tree;

    private static final int SCREEN_WIDTH = 160;
    private static final int TOP_MARGIN = 3;
    private static final int LEFT_MARGIN = 2;
    private static final int TEXT_WIDTH = SCREEN_WIDTH - LEFT_MARGIN * 2;

    private static final int INFO_MARGIN_RIGHT = 5;
    private static final int INFO_MARGIN_TOP = 3;
    private static final int INFO_WIDTH = 40;

    private int treeBottomRow = TOP_MARGIN;
    private int playerStartRow = TOP_MARGIN + 1;
    private int infoLines = 0;

    public Screen(Tree tree) {
        this.tree = tree;
    }

    public static void print(String message) {
        System.out.println(message);
    }

    public static void clear() {
        System.out.print(ClearScreen.ALL);
        System.out.print("\033[H");
        System.out.flush();
    }

    public static String input(String prompt) {
        System.out.print("\n" + prompt + Color.RESET + " ");
        System.out.flush();
        return scanner.nextLine();
    }

    public static void enterAltScreen() {
        System.out.print(TerminalMode.ALT_SCREEN_1049.enable());
        System.out.print(CursorShape.BAR);
        System.out.print(ClearScreen.ALL);
        System.out.print("\033[H");
        System.out.flush();
    }

    public static void exitAltScreen() {
        System.out.print(TerminalMode.ALT_SCREEN_1049.disable());
        System.out.print(CursorShape.BLOCK);
        System.out.flush();
    }

    public void printModel() {
        String art = tree.getAsciiTree();
        if (art == null || art.isEmpty()) {
            return;
        }

        String[] lines = art.split("\n");
        int maxWidth = 0;
        for (String line : lines) {
            int len = visibleLength(line);
            if (len > maxWidth) {
                maxWidth = len;
            }
        }

        int margin = (SCREEN_WIDTH - maxWidth) / 2;
        if (margin < 0) {
            margin = 0;
        }

        int startRow = TOP_MARGIN + 1;

        for (int i = 0; i < lines.length; i++) {
            System.out.print("\033[" + (startRow + i) + ";1H\033[K");
            System.out.print(" ".repeat(margin) + lines[i]);
        }

        treeBottomRow = startRow + lines.length - 1;
        playerStartRow = treeBottomRow + 1;
        System.out.flush();
    }

    public void printTreePhrase(String phrase) {
        clearFrom(treeBottomRow + 1);

        String author = tree.getName();
        String[] lines = wrap(phrase, TEXT_WIDTH);

        printCentered(Color.GREEN_FG + author + ":" + Color.RESET);
        for (String line : lines) {
            printCentered(line);
        }

        playerStartRow = treeBottomRow + 2 + lines.length;
        System.out.flush();
    }

    public void printPlayerPhrase(String phrase) {
        clearFrom(playerStartRow);

        String[] lines = wrap(phrase, TEXT_WIDTH - 4);
        String prefix = "\n" + Color.CYAN_FG + "Ты: " + Color.RESET;

        for (int i = 0; i < lines.length; i++) {
            System.out.print("\033[" + (playerStartRow + i) + ";1H\033[K");
            if (i == 0) {
                System.out.print(" ".repeat(LEFT_MARGIN) + prefix + lines[i]);
            } else {
                System.out.print(" ".repeat(LEFT_MARGIN + 4) + lines[i]);
            }
        }

        System.out.flush();
    }

    public void printTreeInfo() {
        printInfo(
            tree.getName(),
            "Размер: " + tree.getSize(),
            "Настроение: " + tree.getState()
        );
    }

    public void printSystemNotification(String text) {
        printInfo("Уведомление", text);
    }

    public void printInfo(String title, String... texts) {
        int startCol = SCREEN_WIDTH - INFO_MARGIN_RIGHT - INFO_WIDTH + 1;
        int startRow = INFO_MARGIN_TOP;

        int titleCol = startCol + (INFO_WIDTH - visibleLength(title)) / 2;
        if (titleCol < startCol) {
            titleCol = startCol;
        }

        StringBuilder body = new StringBuilder();
        for (String text : texts) {
            String[] parts = text.split("\n");
            for (String part : parts) {
                body.append(part).append('\n');
            }
        }

        String[] lines;
        if (body.length() == 0) {
            lines = new String[0];
        } else {
            lines = body.substring(0, body.length() - 1).split("\n");
        }

        int total = 1 + lines.length;
        int maxLines = infoLines > total ? infoLines : total;

        System.out.print("\033[s");

        for (int i = 0; i < maxLines; i++) {
            System.out.print("\033[" + (startRow + i) + ";" + startCol + "H\033[K");
        }

        System.out.print("\033[" + startRow + ";" + titleCol + "H");
        System.out.print(Color.YELLOW_FG + title + Color.RESET);

        for (int i = 0; i < lines.length; i++) {
            System.out.print("\033[" + (startRow + 1 + i) + ";" + startCol + "H");
            System.out.print(lines[i]);
        }

        infoLines = total;

        System.out.print("\033[u");
        System.out.flush();
    }

    public void clearInfo() {
        if (infoLines == 0) {
            return;
        }

        int startCol = SCREEN_WIDTH - INFO_MARGIN_RIGHT - INFO_WIDTH + 1;
        int startRow = INFO_MARGIN_TOP;

        System.out.print("\033[s");

        for (int i = 0; i < infoLines; i++) {
            System.out.print("\033[" + (startRow + i) + ";" + startCol + "H\033[K");
        }

        infoLines = 0;

        System.out.print("\033[u");
        System.out.flush();
    }

    private static void clearFrom(int row) {
        System.out.print("\033[" + row + ";1H\033[J");
    }

    private static void printCentered(String text) {
        int len = visibleLength(text);
        int pad = (SCREEN_WIDTH - len) / 2;
        if (pad < 0) {
            pad = 0;
        }
        System.out.println(" ".repeat(pad) + text);
    }

    private static String[] wrap(String text, int maxWidth) {
        if (text == null || text.isEmpty()) {
            return new String[] { "" };
        }

        StringBuilder wrapped = new StringBuilder();
        StringBuilder current = new StringBuilder();

        String[] words = text.split(" ");
        for (String word : words) {
            while (word.length() > maxWidth) {
                int free = maxWidth - current.length();
                if (current.length() > 0 && free > 1) {
                    current.append(" ");
                    free--;
                }
                if (free <= 0) {
                    wrapped.append(current).append('\n');
                    current.setLength(0);
                    continue;
                }
                current.append(word.substring(0, free));
                word = word.substring(free);
                wrapped.append(current).append('\n');
                current.setLength(0);
            }

            int needed = word.length();
            if (current.length() > 0) {
                needed++;
            }

            if (current.length() + needed > maxWidth) {
                wrapped.append(current).append('\n');
                current.setLength(0);
            }

            if (current.length() > 0) {
                current.append(" ");
            }
            current.append(word);
        }

        if (current.length() > 0) {
            wrapped.append(current);
        }

        return wrapped.toString().split("\n");
    }

    private static int visibleLength(String s) {
        return s.replaceAll("\033\\[[;\\d]*m", "").length();
    }
}