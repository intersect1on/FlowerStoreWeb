package flowerstore.model;

public enum FlowerColor {
    RED("#FF0000"), GREEN("#00FF00"), BLUE("#0000FF");

    private final String hexColor;

    FlowerColor(final String hex) {
        this.hexColor = hex;
    }

    @Override
    public String toString() {
        return hexColor;
    }
}
