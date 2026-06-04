public class Food {
    // Fine Dining & Cuisine Application
    
    // Color constants
    private static final String CREAM = "#F7F0E6";
    private static final String WARM_WHITE = "#FDF8F2";
    private static final String SAFFRON = "#E8A020";
    private static final String DEEP_BROWN = "#1A1008";
    private static final String MID_BROWN = "#3D2B0F";
    private static final String RUST = "#C4541A";
    private static final String MUTED = "#8A7560";
    private static final String CARD_BG = "#FBF4EB";
    
    public static void main(String[] args) {
        // Simple console demo: list and filter dishes
        java.util.List<Dish> dishes = java.util.List.of(
            new Dish("Truffle Tagliatelle", "Hand-rolled pasta with black truffle, aged parmesan & brown butter.", "$38", "Chef's Pick", "🍝", "Italian"),
            new Dish("Saffron Risotto", "Carnaroli rice with Milanese saffron, osso buco ragù & gremolata.", "$42", "Signature", "🍚", "Italian"),
            new Dish("Miso-Glazed Salmon", "Atlantic salmon, white miso glaze, sesame broccolini & pickled ginger.", "$44", "Seasonal", "🐟", "Asian"),
            new Dish("Lamb Tagine", "Slow-braised lamb shoulder, preserved lemon, apricot & fragrant couscous.", "$49", "Popular", "🍲", "Mediterranean"),
            new Dish("Burrata & Heirloom Tomato", "Pugliese burrata, heirloom tomatoes, basil oil & sourdough crostini.", "$22", "Starter", "🧀", "Italian"),
            new Dish("Chocolate Fondant", "Dark Valrhona chocolate, salted caramel core & Madagascar vanilla gelato.", "$18", "Dessert", "🍫", "Desserts")
        );

        System.out.println("All dishes:");
        dishes.forEach(d -> System.out.println(d));

        System.out.println("\nFiltered (Italian):");
        dishes.stream().filter(d -> "Italian".equals(d.category)).forEach(System.out::println);
    }

    static class Dish {
        final String name, desc, price, tag, emoji, category;
        Dish(String name, String desc, String price, String tag, String emoji, String category) {
            this.name = name; this.desc = desc; this.price = price; this.tag = tag; this.emoji = emoji; this.category = category;
        }
        @Override public String toString() { return emoji + " " + name + " — " + price + " (" + tag + ")\n  " + desc; }
    }
}
