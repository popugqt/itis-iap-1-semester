package project;

public abstract class Tree {
    private final String name;
    private String asciiTree;
    private State state;
    private int size;

    public Tree(String name, int size, State state) {
        this.name = name;
        this.size = size;
        this.state = state;

        paintAsciiTree();
    }

    public Tree(String name, int size) {
        this(name, size, State.Normal);
    }

    public String getName() {
        return name;
    }

    public String getAsciiTree() {
        return asciiTree;
    }

    public State getState() {
        return state;
    }

    public int getSize() {
        return size;
    }

    public Tree setSize(int size) throws IllegalArgumentException {
        if (size < 1) {
            throw new IllegalArgumentException("Размер дерева не должен быть меньше 1");
        }

        this.size = size;
        paintAsciiTree();

        return this;
    }

    public Tree setAsciiTree(String asciiTree) {
        this.asciiTree = asciiTree;

        return this;
    }

    public Tree setState(State state) throws IllegalArgumentException {
        if (state == null) {
            throw new IllegalArgumentException("Настроение не должно быть пустым");
        }

        this.state = state;
        paintAsciiTree();

        return this;
    }

    protected Tree paintAsciiTree() throws RuntimeException {
        genAsciiTree();

        if (asciiTree == null) {
            throw new RuntimeException("ASCII изображение дерева не было реализовано");
        }

        String[] colors = state.getColors();
        StringBuilder painted = new StringBuilder(asciiTree.length() * 2);
        int colorIndex = 0;
        int index = 0;
        String marker = "$s";

        while (true) {
            int next = asciiTree.indexOf(marker, index);
            if (next == -1) {
                painted.append(asciiTree, index, asciiTree.length());
                break;
            }

            painted.append(asciiTree, index, next);
            painted.append(colors[colorIndex % colors.length]);
            colorIndex++;
            index = next + marker.length();
        }

        setAsciiTree(painted.toString());

        return this;
    }

    protected abstract Tree genAsciiTree();

    @Override
    public String toString() {
        return String.format(
            "Tree(name=%s, size=%d, state=%s)",
            getName(), getSize(), getState()
        );
    }
}