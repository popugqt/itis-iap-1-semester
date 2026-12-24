package project;

public interface StealGiftInterface {
    enum StealResult {SUCCESS, FAIL}
    class Gift {
        private final String name;

        public Gift(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (obj == null) {
                return false;
            }

            if (obj instanceof Gift) {
                return name.equals(obj.toString());
            }

            return false;
        }
    }

    Gift[] getGifts();
    StealResult StealGift(Gift gift);
}