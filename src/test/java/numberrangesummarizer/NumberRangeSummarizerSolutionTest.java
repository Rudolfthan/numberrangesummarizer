package numberrangesummarizer;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class NumberRangeSummarizerSolutionTest {

    private final NumberRangeSummarizerSolution summarizer = new NumberRangeSummarizerSolution();

    @Test
    void collect_shouldParseAndSortNumbers() {
        Collection<Integer> result = summarizer.collect("3, 1, 2, 10");
        assertEquals(Arrays.asList(1, 2, 3, 10), new ArrayList<>(result));
    }

    @Test
    void collect_shouldHandleEmptyInput() {
        assertTrue(summarizer.collect("").isEmpty());
        assertTrue(summarizer.collect(null).isEmpty());
    }

    @Test
    void summarizeCollection_shouldCombineSequentialNumbers() {
        String result = summarizer.summarizeCollection(Arrays.asList(
                1, 3, 6, 7, 8, 12, 13, 14, 15, 21, 22, 23, 24, 31));
        assertEquals("1, 3, 6-8, 12-15, 21-24, 31", result);
    }

    @Test
    void summarizeCollection_shouldWorkWithUnsortedInput() {
        String result = summarizer.summarizeCollection(Arrays.asList(5, 1, 2, 3, 4));
        assertEquals("1-5", result);
    }

    @Test
    void summarizeCollection_shouldHandleSingleValues() {
        String result = summarizer.summarizeCollection(Arrays.asList(1, 3, 5));
        assertEquals("1, 3, 5", result);
    }

    @Test
    void summarizeCollection_shouldReturnEmptyForNoInput() {
        assertEquals("", summarizer.summarizeCollection(Collections.emptyList()));
    }
}
