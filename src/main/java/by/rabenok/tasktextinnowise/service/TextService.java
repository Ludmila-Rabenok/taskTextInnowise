package by.rabenok.tasktextinnowise.service;

import by.rabenok.tasktextinnowise.composite.TextComponent;

import java.util.List;
import java.util.Map;

public interface TextService {
  Map<String, Map<String, Integer>> findMaxCountOfSentencesWithEqualWord(TextComponent component);

  List<String> sortSentencesASCCountOfLexeme(TextComponent component);

  List<String> swapFirstAndLastLexemeInSentence(TextComponent component);
}