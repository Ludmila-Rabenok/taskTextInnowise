package by.rabenok.tasktextinnowise.service.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.parser.AbstractTextParser;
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
  private static final String TEXT = "Hello.\n\nGood hello. See you letter. Buy.";
  final AbstractTextParser parser = new TextParser();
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
  void findMaxCountOfSentencesWithEqualWord() {
    Map<String, Integer> expected = new HashMap<>();
    expected.put("Good hello. ", 0);
    expected.put("Buy. ", 0);
    expected.put("See you letter. ", 0);
    expected.put("Hello. ", 0);

    Map<String, Integer> actual = textService.findMaxCountOfSentencesWithEqualWord(textComponent);

    Assertions.assertEquals(expected, actual);
  }

  @Test
  void sortSentencesASCCountOfLexeme() {
    List<String> expected = new ArrayList<>();
    expected.add("Buy. ");
    expected.add("Hello. ");
    expected.add("Good hello. ");
    expected.add("See you letter. ");

    List<String> actual = textService.sortSentencesASCCountOfLexeme(textComponent);

    Assertions.assertEquals(expected, actual);
  }

  @Test
  void shouldSwapFirstAndLastLexemeInSentence() {
    List<String> expected = new ArrayList<>();
    expected.add("Hello.  ");
    expected.add("hello.  Good ");
    expected.add("letter.  you  See ");
    expected.add("Buy.  ");

    List<String> actual = textService.swapFirstAndLastLexemeInSentence(textComponent);

    Assertions.assertEquals(expected, actual);
  }
}