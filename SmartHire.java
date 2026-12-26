
public class SmartHire {

    public static void main(String[] args) {

        String[] requiredSkills = {
            "Java", "SQL", "HTML"
        };

        String[][] candidates = {
            {"Ahmed", "Java", "SQL", "HTML"},
            {"Sara", "Java", "HTML"},
            {"Ali", "SQL"}
        };

        for (int i = 0; i < candidates.length; i++) {

            double score = calculateMatchingScore(
                candidates[i], requiredSkills
            );

            System.out.println(
                candidates[i][0] + " = " + score + "%"
            );
        }
    }

    public static double calculateMatchingScore(
        String[] candidate, String[] requiredSkills) {

        if (requiredSkills.length == 0) {
            return 0.0;
        }

        boolean[] matchedSkills =
            new boolean[requiredSkills.length];

        for (int j = 1; j < candidate.length; j++) {

            for (int k = 0; k < requiredSkills.length; k++) {

                if (candidate[j].equals(requiredSkills[k])
                    && !matchedSkills[k]) {

                    matchedSkills[k] = true;
                    break;
                }
            }
        }

        int match = 0;

        for (int k = 0; k < matchedSkills.length; k++) {
            if (matchedSkills[k]) {
                match++;
            }
        }

        return (match / (double) requiredSkills.length) * 100;
    }
}
