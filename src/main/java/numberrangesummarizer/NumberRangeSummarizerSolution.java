package numberrangesummarizer;


import java.util.*;
import java.util.stream.Collectors;

/**
 * Implementation of NumberRangeSummarizer.
 * @author Tshivhase Rudolf☺️☺️☺️
 * Assumptions:
 * - Input is a comma-separated string of integers likeee "1,3,6,7,8,12,13,14,15,21,22,23,24,31".
 * - Numbers may include spaces.
 * - Duplicates are ignored.
 * - Output groups consecutive numbers into ranges, e.g. "6-8".
 */


public class NumberRangeSummarizerSolution implements NumberRangeSummarizer {

    @Override
    public Collection<Integer> collect(String input) {
        // If the input is empty or just whitespace, there are no numbers to collect.
        if (input == null || input.trim().isEmpty()) {
            return Collections.emptyList();
        }

        // Split the input string by commas, then clean up and convert each part to an integer.
        return Arrays.stream(input.split(","))
                .map(String::trim) // Remove any leading or trailing spaces.
                .filter(s -> !s.isEmpty()) // Ignore any empty strings that might result from extra commas
                .map(Integer::parseInt) // Convert the string number to an actual integer
                .distinct() // Make sure we only have unique numbers.
                .sorted() // Sort the numbers in ascending order
                .collect(Collectors.toList()); // Collect the results into a list.
    }

    /**
     * This method takes a collection of integers and summarizes them into a comma-separated string of ranges.
     * For example, a collection of {1, 2, 3, 5} would be summarized as "1-3, 5".
     */
    @Override
    public String summarizeCollection(Collection<Integer> input) {
        // If there are no numbers, there's nothing to summarize.
        if (input == null || input.isEmpty()) {
            return "";
        }

        // Make sure the numbers are sorted. This is important for finding sequential ranges.
        List<Integer> sorted = new ArrayList<>(input);
        Collections.sort(sorted);

        StringBuilder sb = new StringBuilder();
        int start = sorted.get(0); // The beginning of the current range.
        int prev = start; // The previous number we looked at.

        // Loop through the numbers to find sequential ranges.
        for (int i = 1; i < sorted.size(); i++) {
            int curr = sorted.get(i); // The current number we're looking at.
            // If the current number is not one more than the previous, the sequence is broken.
            if (curr != prev + 1) {
                // Append the range we've found so far.
                appendRange(sb, start, prev);
                sb.append(", ");
                // Start a new range.
                start = curr;
            }
            prev = curr;
        }

        // Don't forget to append the very last range.
        appendRange(sb, start, prev);
        return sb.toString();
    }

    /**
     * A helper method to append a number or a range of numbers to the StringBuilder.
     */
    private void appendRange(StringBuilder sb, int start, int end) {
        if (start == end) {
            sb.append(start);
        } else {
            sb.append(start).append("-").append(end);
        }
    }

    public static void main(String[] args) {

        //lets test
        NumberRangeSummarizer summarizer = new NumberRangeSummarizerSolution();
        String input = "1,3,6,7,8,12,13,14,15,21,22,23,24,31";
        System.out.println("Input: " + input);
        Collection<Integer> numbers = summarizer.collect(input);
        System.out.println("Collected: " + numbers);
        String summary = summarizer.summarizeCollection(numbers);
        System.out.println("Summarized: " + summary);
    }
}
