package project;

import ru.sevenasp.escapecodes.Color;

import java.util.Arrays;

public class PinkYolka extends Yolka implements StealGiftInterface {
    private Gift[] gifts;

    public PinkYolka(String name, int size, State state, Gift[] gifts) {
        super(name, size, state);
        super.setColor(Color.bgRgb(145, 19, 141));

        this.gifts = Arrays.copyOf(gifts, gifts.length);
    }

    public PinkYolka(String name, int size, Gift[] gifts) {
        this(name, size, State.Joy, gifts);
    }

    @Override
    public Gift[] getGifts() {
        return Arrays.copyOf(gifts, gifts.length);
    }

    @Override
    public StealResult StealGift(Gift gift) throws IllegalArgumentException {
        if (gift == null) {
            throw new IllegalArgumentException("Подарок не должен быть пустым");
        }

        if (gifts.length == 1 && getState() == State.Sorrow) {
            return StealResult.FAIL;
        }

        if (Arrays.asList(gifts).contains(gift)) {
            if (gifts.length == 1) {
                gifts = new Gift[]{};
            } else {
                int i = 0;
                Gift[] newGifts = new Gift[gifts.length - 1];

                for (Gift giftTarget : gifts) {
                    if (!giftTarget.equals(gift)) {
                        newGifts[i++] = giftTarget;
                    }
                }

                gifts = newGifts;
            }

            return StealResult.SUCCESS;
        }

        return StealResult.FAIL;
    }
}