import java.util.Random;

public class Theme {
    private static String[] themes = {
        "Rank yourselves by how spicy you like food.",
        "Rank yourselves by how introverted you are.",
        "Rank yourselves by how early you wake up.",
        "Rank yourselves by how fast you reply to messages.",
        "Rank yourselves by how much you love anime."
    };

    public static String getRandomTheme() {
        Random random = new Random();
        return themes[random.nextInt(themes.length)];
    }
}
