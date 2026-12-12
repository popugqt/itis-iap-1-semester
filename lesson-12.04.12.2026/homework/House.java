public enum House {
    Gryffindor("Гриффиндор"), Slytherin("Слизерин"), Ravenclaw("Когтевран"), Hufflepuff("Пуффендуй");
    private final String name;

    House(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}