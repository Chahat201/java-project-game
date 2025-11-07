import java.util.*;

public class QuestionBank {
    private static final Map<String, List<String>> questions = new HashMap<>();

    static {
        questions.put("Food", Arrays.asList(
            "Rank yourselves by how spicy you like your food.",
            "Order by who eats the fastest.",
            "Order by who skips breakfast most often."
        ));
        questions.put("Personality", Arrays.asList(
            "Rank yourselves by how talkative you are.",
            "Order by who gets angry the fastest.",
            "Order by who is most patient."
        ));
        questions.put("Habits", Arrays.asList(
            "Rank yourselves by how messy your room is.",
            "Order by who wakes up earliest.",
            "Order by who checks their phone the most."
        ));
        questions.put("Entertainment", Arrays.asList(
            "Rank yourselves by how much you love anime.",
            "Order by who watches the most movies.",
            "Rank by who listens to music most often."
        ));
    }

    public static Set<String> getCategories() {
        return questions.keySet();
    }

    public static String getRandomQuestion(String category) {
        List<String> qList = questions.get(category);
        if (qList == null || qList.isEmpty()) return "No questions available.";
        Random random = new Random();
        return qList.get(random.nextInt(qList.size()));
    }
}

