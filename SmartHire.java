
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

            int match = 0;

            for (int j = 1; j < candidates[i].length; j++) {

                for (int k = 0; k < requiredSkills.length; k++) {

                    if (candidates[i][j].equals(requiredSkills[k])) {
                        match++;
                        break;
                    }
                }
            }

            double score = (match / 3.0) * 100;

            System.out.println(
                candidates[i][0] + " = " + score + "%"
            );
        }
    }
}
