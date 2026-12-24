package project;

import java.util.Arrays;
import ru.sevenasp.escapecodes.Color;

public enum State {
    Normal("Обычное", new String[] {
        Color.RED_FG.toString(),
        Color.YELLOW_FG.toString(),
        Color.BLUE_FG.toString(),
        Color.WHITE_FG.toString()
    }),
    Amaze("Удивление", new String[] {
        Color.RED_FG.toString(),
        Color.YELLOW_FG.toString()
    }),
    Sorrow("Грусть", new String[] {
        Color.BLUE_FG.toString()
    }),
    Joy("Радость", new String[] {
        Color.YELLOW_FG.toString()
    }),
    Confusion("Смущение", new String[] {
        Color.RED_FG.toString()
    });

    private final String state;
    private final String[] colors;

    State(String state, String[] colors) {
        this.state = state;
        this.colors = Arrays.copyOf(colors, colors.length);
    }

    public String getState() {
        return state;
    }

    public String[] getColors() {
        return Arrays.copyOf(colors, colors.length);
    }

    @Override
    public String toString() {
        return state;
    }
}