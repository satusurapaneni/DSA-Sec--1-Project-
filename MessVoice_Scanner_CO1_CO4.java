import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Interactive Scanner version of MessVoice.
 * Covers CO1 to CO4 from the project page.
 */
public class MessVoice_Scanner_CO1_CO4 {

    // CO1: Count complaint words and report repeated words.
    static void analyzeComplaintWords(String[] words) {
        if (words.length == 0) {
            System.out.println("No complaint words entered.");
            return;
        }

        Map<String, Integer> frequency = new HashMap<>();

        for (String word : words) {
            String cleanWord = word.toLowerCase();
            frequency.put(cleanWord, frequency.getOrDefault(cleanWord, 0) + 1);
        }

        String mostFrequentWord = "";
        int highestFrequency = 0;
        boolean foundRepeatedWord = false;

        System.out.print("Repeated complaint words: ");

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();

            if (count > 1) {
                System.out.print(word + " (" + count + " times) ");
                foundRepeatedWord = true;
            }

            if (count > highestFrequency) {
                highestFrequency = count;
                mostFrequentWord = word;
            }
        }

        if (!foundRepeatedWord) {
            System.out.print("none");
        }

        System.out.println();
        System.out.println("Repeated word found: " + (foundRepeatedWord ? "yes" : "no"));
        System.out.println("Most common complaint word: " + mostFrequentWord);
        System.out.println("Frequency: " + highestFrequency);
    }

    // CO2: Recursively check a coupon code for palindrome structure.
    static boolean isPalindrome(String code) {
        return checkPalindrome(code, 0, code.length() - 1);
    }

    private static boolean checkPalindrome(String code, int left, int right) {
        while (left < right && !Character.isLetterOrDigit(code.charAt(left))) {
            left++;
        }

        while (left < right && !Character.isLetterOrDigit(code.charAt(right))) {
            right--;
        }

        if (left >= right) {
            return true;
        }

        if (Character.toLowerCase(code.charAt(left))
                != Character.toLowerCase(code.charAt(right))) {
            return false;
        }

        return checkPalindrome(code, left + 1, right - 1);
    }

    // CO3: Merge two already sorted feedback date arrays.
    static int[] mergeFeedbackDates(int[] firstForm, int[] secondForm) {
        int[] merged = new int[firstForm.length + secondForm.length];
        int first = 0;
        int second = 0;
        int result = 0;

        while (first < firstForm.length && second < secondForm.length) {
            if (firstForm[first] <= secondForm[second]) {
                merged[result++] = firstForm[first++];
            } else {
                merged[result++] = secondForm[second++];
            }
        }

        while (first < firstForm.length) {
            merged[result++] = firstForm[first++];
        }

        while (second < secondForm.length) {
            merged[result++] = secondForm[second++];
        }

        return merged;
    }

    // CO4: Count keyword occurrences using KMP.
    static int countKeywordOccurrences(String text, String phrase) {
        if (phrase.isEmpty()) {
            throw new IllegalArgumentException("Keyword phrase cannot be empty.");
        }

        int[] prefixTable = buildPrefixTable(phrase);
        int textIndex = 0;
        int phraseIndex = 0;
        int occurrences = 0;

        while (textIndex < text.length()) {
            if (text.charAt(textIndex) == phrase.charAt(phraseIndex)) {
                textIndex++;
                phraseIndex++;

                if (phraseIndex == phrase.length()) {
                    occurrences++;
                    phraseIndex = prefixTable[phraseIndex - 1];
                }
            } else if (phraseIndex > 0) {
                phraseIndex = prefixTable[phraseIndex - 1];
            } else {
                textIndex++;
            }
        }

        return occurrences;
    }

    private static int[] buildPrefixTable(String phrase) {
        int[] prefixTable = new int[phrase.length()];
        int prefixLength = 0;
        int index = 1;

        while (index < phrase.length()) {
            if (phrase.charAt(index) == phrase.charAt(prefixLength)) {
                prefixTable[index++] = ++prefixLength;
            } else if (prefixLength > 0) {
                prefixLength = prefixTable[prefixLength - 1];
            } else {
                index++;
            }
        }

        return prefixTable;
    }

    static int[] readArray(Scanner scanner, String label) {
        System.out.println(label + " as space-separated integers:");
        String line = scanner.nextLine().trim();

        if (line.isEmpty()) {
            return new int[0];
        }

        String[] parts = line.split("\\s+");
        int[] values = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            values[i] = Integer.parseInt(parts[i]);
        }

        return values;
    }

    static String[] readWords(Scanner scanner) {
        System.out.println("Enter complaints separated by commas:");
        System.out.println("Example: cold, hot, not good, food quality");
        String line = scanner.nextLine().trim();

        if (line.isEmpty()) {
            return new String[0];
        }

        String[] complaints = line.split(",");

        for (int i = 0; i < complaints.length; i++) {
            complaints[i] = complaints[i].trim();
        }

        return complaints;
    }

    static boolean isSorted(int[] values) {
        for (int i = 1; i < values.length; i++) {
            if (values[i] < values[i - 1]) {
                return false;
            }
        }
        return true;
    }

    static void printMenu() {
        System.out.println("\nMESSVOICE MENU");
        System.out.println("1. Check repeated complaint words");
        System.out.println("2. Check palindrome coupon code");
        System.out.println("3. Merge two feedback forms");
        System.out.println("4. Check repeated keyword phrase");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            while (true) {
                printMenu();
                int choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice == 0) {
                    System.out.println("MessVoice closed.");
                    break;
                }

                try {
                    switch (choice) {
                        case 1:
                            String[] words = readWords(scanner);
                            analyzeComplaintWords(words);
                            break;

                        case 2:
                            System.out.println("Enter a coupon code:");
                            String couponCode = scanner.nextLine();
                            System.out.println("Palindrome: " + isPalindrome(couponCode));
                            break;

                        case 3:
                            int[] firstForm = readArray(scanner, "Enter dates from feedback form A");
                            int[] secondForm = readArray(scanner, "Enter dates from feedback form B");

                            if (!isSorted(firstForm) || !isSorted(secondForm)) {
                                System.out.println("Both arrays must be sorted before merging.");
                            } else {
                                System.out.println("Merged dates: "
                                        + Arrays.toString(mergeFeedbackDates(firstForm, secondForm)));
                            }
                            break;

                        case 4:
                            System.out.println("Enter the feedback text:");
                            String feedback = scanner.nextLine();
                            System.out.println("Enter the keyword or phrase:");
                            String keyword = scanner.nextLine();

                            int occurrences = countKeywordOccurrences(feedback, keyword);
                            System.out.println("Occurrences: " + occurrences);
                            System.out.println("Keyword repeated: " + (occurrences > 1 ? "yes" : "no"));
                            System.out.println("Keyword found: " + (occurrences > 0 ? "yes" : "no"));
                            break;

                        default:
                            System.out.println("Choose a number from 0 to 4.");
                    }
                } catch (NumberFormatException error) {
                    System.out.println("Please enter valid numbers.");
                } catch (IllegalArgumentException error) {
                    System.out.println("Invalid input: " + error.getMessage());
                }
            }
        } finally {
            scanner.close();
        }
    }
}
