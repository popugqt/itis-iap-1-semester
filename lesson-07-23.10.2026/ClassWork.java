import java.util.Scanner;

public class ClassWork {

    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();

        if (args.length > 0) {
            switch (args[0]) {
                case "1" -> textEditor.getCountVowels();
                case "2" -> textEditor.checkCountVowels();
                case "3" -> textEditor.checkPalindrome();
                case "4" -> textEditor.getCountOfWords();
                case "5" -> textEditor.findSubstring();
                case "6" -> textEditor.replaceSubstring();
                case "7" -> textEditor.checkVowelColumns();
                case "8" -> textEditor.checkMaxTwoVowels();
                default -> System.out.println("Вы указали неверную команду!");
            }
        } else {
            textEditor.start();
        }
    }
}

class TextEditor {
    private String text;
    private static final char[] VOWELS = {'a', 'e', 'i', 'u', 'o', 'A', 'E', 'U', 'I', 'O'};
    private final String CLEANLETTERS = getDublicateSymbols('\n', 32);
    private static final Scanner scr = new Scanner(System.in);

    public void printBanner() {
        String symbols = getDublicateSymbols('=', 10);
        
        System.out.printf(
            "%s%s TEXT EDITOR %s%n" +
            (text!=null?"%nТекущий текст: %s%n%n":"") +
            "1. Подсчитать количество гласных%n" +
            "2. Проверить количество гласных%n" +
            "3. Проверить палиндром%n" +
            "4. Подсчитать количество слов%n" +
            "5. Найти подстроку%n" +
            "6. Заменить подстроку%n" +
            "%nДополнительные команды:%n" +
            "7. Проверить гласную в каждом столбце матрицы (ввод матрицы)%n" +
            "8. Проверить не более двух слов на гласную в каждом столбце матрицы (ввод матрицы)%n" +
            "%n0. Выход%n" +
            "%n" +
            "Выберите действие:%n> ",
            CLEANLETTERS, 
            symbols, 
            symbols, 
            this.text
        );
    }

    public void start() {
        int countInput = 0;
        boolean isClosed = false;

        while (!isClosed) {
            printBanner();

            switch (scr.nextLine().strip()) {
                case "0" -> isClosed = true;
                case "1" -> getCountVowels();
                case "2" -> {
                    checkCountVowels();
                    countInput = 1;
                }
                case "3" -> checkPalindrome();
                case "4" -> getCountOfWords();
                case "5" -> findSubstring();
                case "6" -> replaceSubstring();
                case "7" -> {
                    checkVowelColumns();
                    countInput = 1;
                }
                case "8" -> {
                    checkMaxTwoVowels();
                    countInput = 1;
                }
                default -> System.out.println("Вы указали неверную команду!");
            }

            for (int i=0; i<countInput; i++) {
                scr.nextLine();
            }
            countInput = 0;

            if (!isClosed) {
                System.out.printf("%nДля продолжения нажмите Enter...");
                scr.nextLine();
            }
        }
    }

    public void getText() {
        if (text!=null) return;

        System.out.printf(
            "%sВведите текст:%n> ", 
            CLEANLETTERS
        );
        
        text = scr.nextLine().strip();
    } 

    public void getCountVowels() {
        getText();
        int count = getCountVowels(this.text);
        
        System.out.printf(
            "%s%s%n",
            CLEANLETTERS,
            (count!=0?"Количество гласных в строке: " + count:"В строке нет гласных")
        );
    }

    public void checkCountVowels() {
        getText();
        System.out.printf("Укажите количество гласных: %n> ");

        int count = scr.nextInt();
        boolean result1 = checkCountVowels(this.text, count);
        boolean result2 = hasOnlyVowels(text);

        System.out.printf(
            "%sВведенное число %sравно количеству гласных в строке, строка состоит %sтолько из гласных%n",
            CLEANLETTERS,
            (result1?"":"не "), 
            (result2?"":"не ")
        );
    }

    public void checkPalindrome() {
        getText();
        System.out.printf(
            "%sСтрока %s палиндромом%n", 
            CLEANLETTERS, 
            (isPalindrome(text)?"является":"не является")
        );
    }

    public void getCountOfWords() {
        getText();
        int count = getCountOfWords(this.text);

        System.out.printf(
            "%sКоличество слов в строке: %s%n", 
            CLEANLETTERS, 
            count
        );
    }

    public void findSubstring() {
        getText();
        System.out.printf("Введите подстроку: %n> ");

        String Substring = scr.nextLine();
        int result = findSubstring(this.text, Substring);

        if (result==-1) {
            System.out.printf(
                "%sУказанная подстрочка не содержится в строчке%n", 
                CLEANLETTERS
            );

            return;
        }

        System.out.printf(
            "%sРезультат: %d%n", 
            CLEANLETTERS,
            result
        );
    }

    public void replaceSubstring() {
        getText();
        System.out.printf("Введите подстроку, которую хотите заменить: %n> ");
        String ogSubstring = scr.nextLine();
        System.out.printf("Введите подстроку, на что хотите заменить: %n> ");
        String newSubstring = scr.nextLine();

        if (findSubstring(this.text, ogSubstring)==-1) {
            System.out.printf(
                "%sУказанная подстрочка не содержится в строчке%n", 
                CLEANLETTERS
            );

            return;
        }

        this.text = replaceSubstring(this.text, ogSubstring, newSubstring, -1);

        System.out.printf(
            "%sРезультат: %s%n", 
            CLEANLETTERS,
            this.text
        );
    }

    public void checkVowelColumns() {
        String[][] words = getWordMatrix();

        boolean result = checkVowelColumns(words);
        System.out.printf(
            "%sРезультат: %s%n",
            CLEANLETTERS,
            result?"true":"false"
        );
    }

    public void checkMaxTwoVowels() {
        String[][] words = getWordMatrix();

        boolean result = checkMaxTwoVowels(words);
        System.out.printf(
            "%sРезультат: %s%n",
            CLEANLETTERS,
            result?"true":"false"
        );
    }

    // Получаем матрицу строк
    public static String[][] getWordMatrix(int n, int m) {
        if (n == 0 || m == 0) {
            throw new Error("Матрица не должна быть пустой");
        }

        String[][] arr = new String[n][m];
        System.out.printf("Введите матрицу из слов размера %dx%d:%n", n, m);

        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                arr[i][j] = scr.next();
            }
        }

        return arr;
    }

    // Получаем матрицу строк (без указания размера матрицы)
    public static String[][] getWordMatrix() {
        System.out.printf("Введите n: ");
        int n = scr.nextInt();
        System.out.printf("Введите m: ");
        int m = scr.nextInt();

        return getWordMatrix(n, m);
    }

    // Получаем транспонированную матрицу строк
    public static String[][] getTMatrix(String[][] arr) {
        if (arr.length == 0 || arr[0].length == 0) {
            throw new Error("Матрица не может быть пустой");
        }

        String[][] newArr = new String[arr[0].length][arr.length];

        for (int i=0; i<arr[0].length; i++) {
            for (int j=0; j<arr.length; j++) {
                newArr[i][j] = arr[j][i];
            }
        }

        return newArr;
    } 

    // (вспомогательный метод) Получаем строчку состоящую из копий символа
    public static String getDublicateSymbols(char symbol, int count) {
        StringBuilder result = new StringBuilder(symbol);

        for (int i=0; i<count-1; i++) {
            result.append(symbol);
        }

        return result.toString();
    }

    // Получаем количество гласных в слове
    public static int getCountVowels(String text) {
        int result = 0;

        for (int i=0; i<text.length(); i++) {
            for (char vowel : VOWELS) {
                if (text.charAt(i) == vowel) {
                    result++;
                    break;
                }
            }
        }

        return result;
    }

    // Проверяем количество гласных в слове
    public static boolean checkCountVowels(String text, int count) {
        return count==getCountVowels(text);
    }

    // Слово состоит только из гласных?
    public static boolean hasOnlyVowels(String text) {
        return getCountVowels(text)==text.length();
    }

    // Проверяем на палиндром
    public boolean isPalindrome(String text) {
        boolean result = true;

        for (int i=0; i<text.length()/2; i++) {
            if (text.charAt(i) != text.charAt(text.length()-i-1)) {
                result = false;
                break;
            }
        }

        return result;
    }

    // Получаем количество слов
    public static int getCountOfWords(String text) {
        int result = 0;
        boolean hasSymbl = false;
        boolean hasSpace = false;

        for (int i=0; i<text.length(); i++) {
            if (text.charAt(i) == ' ') {
                if (!hasSpace) {
                    hasSpace = true;
                    if (hasSymbl) {
                        result++;
                        hasSymbl = false;
                    }
                }
            } else {
                hasSpace = false;
                hasSymbl = true;
            }
        }

        if (text.charAt(text.length()-1) != ' ') {
            result++;
        }

        return result;
    }

    // Получаем список индексов начала всех подстрок
    public static int[] getSubstrings(String text, String sub) {
        int[] subInd = new int[text.length()/sub.length()+1];
        int lastInd = 0;

        for (int i=0; i<text.length()-sub.length()+1; i++) {
            boolean isCorrect = true;

            for (int j=0; j<sub.length(); j++) {
                if (text.charAt(i+j) != sub.charAt(j)) {
                    isCorrect = false;
                    break;
                }
            }

            if (isCorrect) {
                subInd[lastInd++] = i;
            }
        }

        if (lastInd==0) {
            return new int[] {};
        }

        System.out.printf(
            "%s%n",
            getDublicateSymbols('-', 5)
        );

        for (int i : subInd) {
            System.out.println(i);
        }

        System.out.printf(
            "%s%n%n",
            getDublicateSymbols('-', 5)
        );

        int[] arr = new int[lastInd];
        for (int i=0; i<lastInd; i++) {
            arr[i] = subInd[i];   
        }

        return arr;
    }

    // Получаем количество подстрок
    public static int countSubstring(String text, String sub) {
        return getSubstrings(text, sub).length;
    }

    // Получаем определенное количество подстрок
    public static int[] getSubstrings(String text, String sub, int count) {
        int[] substrings = getSubstrings(text, sub);

        if (count >= substrings.length) {
            return substrings;
        }

        int[] result = new int[count];

        for (int i=0; i<count; i++) {
            result[i] = substrings[i];
        }

        return result;
    }

    // Получаем индекс первой найденной подстроки
    public static int findSubstring(String text, String sub) {
        int[] substrings = getSubstrings(text, sub);

        return substrings.length!=0?substrings[0]:-1;
    }

    // Заменяем подстроку
    public static String replaceSubstring(String text, String ogString, String newString) {
        int substringId = findSubstring(text, ogString);
        int ogLen = ogString.length();
        int newLen = newString.length();

        if (substringId == -1) {
            return text;
        }

        char[] newText = new char[text.length()-ogLen+newLen];

        for (int i=0; i<newText.length; i++) {
            if (i < substringId) {
                newText[i] = text.charAt(i);
            } else if (i < substringId + newLen) {
                newText[i] = newString.charAt(i-substringId);
            } else {
                newText[i] = text.charAt(i+ogLen-newLen);
            }
        }

        return new String(newText);
    }

    // Заменяем подстроку (некоторое количество раз)
    public static String replaceSubstring(String text, String ogString, String newString, int count) {
        if (count == -1) {
            count = getSubstrings(text, ogString).length;
        }

        if (count <= 0) {
            return text;
        }

        for (int i=0; i<count; i++) {
            text = replaceSubstring(text, ogString, newString);
        }

        return text;
    }

    // Получаем количество слов начинающихся с гласной
    public static int countWordsStartsWithVowel(String[] words) {
        int count = 0;

        for (String word : words) {
            if (startsWithVowel(word)) {
                count++;
            }
        }

        return count;
    }

    // Бла бла бла
    public static boolean checkVowelColumns(String[][] words) {
        boolean result = true;
        String[][] wordsTransp = getTMatrix(words);

        for (int i=0; i<wordsTransp.length; i++) {
            if (countWordsStartsWithVowel(wordsTransp[i]) == 0) {
                result = false;
            }
        }

        return result;
    }

    // Строка начинается с гласной?
    public static boolean startsWithVowel(String word) {
        if (word.length() == 0) {
            return false;
        }

        boolean result = false;

        for (char letter : VOWELS) {
            if (letter == word.charAt(0)) {
                result = true;
                break;
            }
        }

        return result;
    }

    // Бла бла бла
    public static boolean checkMaxTwoVowels(String[][] words) {
        int count = 0;
        String[][] wordsTransp = getTMatrix(words);

        for (int i=0; i<wordsTransp.length; i++) {
            if (countWordsStartsWithVowel(wordsTransp[i]) <= 2) {
                count++;
            }
        }

        return count==wordsTransp.length;
    }
}