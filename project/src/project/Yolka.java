package project;

import ru.sevenasp.escapecodes.Color;

public class Yolka extends Tree {
    protected Color color;

    public Yolka(String name, int size, State state) {
        super(name, size, state);

        setColor(Color.GREEN_BG);
    }

    public Yolka(String name, int size) {
        this(name, size, State.Normal);
    }

    protected Tree setColor(Color color) {
        this.color = color;
        paintAsciiTree();

        return this;
    }

    @Override
    public Tree setSize(int size) {
        if (size < 3) {
            throw new IllegalArgumentException("Размер дерева не должен быть меньше 3");
        }

        return super.setSize(size);
    }

    @Override
    public Tree genAsciiTree() {
        if (getSize() < 3) {
            throw new IllegalArgumentException("Высота елки должна быть больше 3!");
        }

        int height = getSize();
        int heightTrunk = height < 8 ? 1 : 2;
        int canopyHeight = height - heightTrunk;
        int maxWidth = 2 * canopyHeight - 1;

        String bgColor = (color == null) ? Color.GREEN_BG.toString() : color.toString();
        String blackFg = Color.fgRgb(0, 0, 0).toString();
        String branch = blackFg + bgColor + " " + Color.RESET;
        String gold = Color.fgRgb(255, 215, 0).toString();
        String brown = Color.bgRgb(139, 69, 19).toString();

        StringBuilder sb = new StringBuilder();

        sb.append(" ".repeat(canopyHeight - 1));
        sb.append(gold).append("★").append(Color.RESET).append('\n');

        for (int r = 2; r <= canopyHeight; r++) {
            int width = 2 * r - 1;
            int indent = canopyHeight - r;

            sb.append(" ".repeat(indent));

            if (r % 2 == 0) {
                sb.append(branch.repeat(width));
            } else {
                int balls = (r + 3) / 4;
                int totalStars = width - balls;

                int between = (r - 1) / 2;
                if (balls > 1 && (totalStars - between * (balls - 1)) % 2 != 0) {
                    between--;
                }

                int before = (totalStars - between * (balls - 1)) / 2;
                int after = before;

                sb.append(branch.repeat(before));

                for (int b = 0; b < balls; b++) {
                    sb.append('◯');
                    if (b < balls - 1) {
                        sb.append(branch.repeat(between));
                    }
                }

                sb.append(branch.repeat(after));
            }

            sb.append('\n');
        }

        String trunk = "|||";
        int trunkIndent = (maxWidth - trunk.length()) / 2;

        for (int i = 0; i < heightTrunk; i++) {
            sb.append(" ".repeat(trunkIndent))
              .append(blackFg).append(brown).append(trunk).append(Color.RESET);

            if (i < heightTrunk - 1) {
                sb.append('\n');
            }
        }

        String result = sb.toString().replace(
            "◯",
            "$s" + bgColor + "◯" + Color.RESET
        );

        return setAsciiTree(result);
    }
}