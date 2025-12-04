package by.rabenok.tasktextinnowise.service.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.parser.AbstractTextParser;
import by.rabenok.tasktextinnowise.parser.impl.LexemeParser;
import by.rabenok.tasktextinnowise.parser.impl.ParagraphParser;
import by.rabenok.tasktextinnowise.parser.impl.SentenceParser;
import by.rabenok.tasktextinnowise.parser.impl.TextParser;
import by.rabenok.tasktextinnowise.service.TextService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class TextServiceImplTest {
  private static final String TEXT = "Hello.\n\nSee the you the later the. Good morning.";
  final AbstractTextParser parser = new TextParser(
          new ParagraphParser(
                  new SentenceParser(
                          new LexemeParser())));
  TextComponent textComponent;
  final TextService textService = new TextServiceImpl();

  @BeforeEach
  void setUp() {
    textComponent = parser.parse(TEXT);
  }

  @AfterEach
  void tearDown() {
    textComponent = null;
  }

  @Test
  void shouldFindMaxCountOfSentencesWithEqualWord() {
    Map<String, Map<String, Integer>> expected = new HashMap<>();
    Map<String, Integer> innerMap = new HashMap<>();
    innerMap.put("the", 3);
    expected.put("See the you the later the. ", innerMap);

    Map<String, Map<String, Integer>> actual = textService.findMaxCountOfSentencesWithEqualWord(textComponent);

    Assertions.assertEquals(expected, actual);
  }

  @Test
  void shouldSortSentencesASCCountOfLexeme() {
    List<String> expected = new ArrayList<>();
    expected.add("Hello. ");
    expected.add("Good morning. ");
    expected.add("See the you the later the. ");

    List<String> actual = textService.sortSentencesASCCountOfLexeme(textComponent);

    Assertions.assertEquals(expected, actual);
  }

  @Test
  void shouldSwapFirstAndLastLexemeInSentence() {
    List<String> expected = new ArrayList<>();
    expected.add("Hello. ");
    expected.add("the. the you the later See ");
    expected.add("morning. Good ");

    List<String> actual = textService.swapFirstAndLastLexemeInSentence(textComponent);

    Assertions.assertEquals(expected, actual);
  }
}