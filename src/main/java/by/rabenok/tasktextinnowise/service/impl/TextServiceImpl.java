package by.rabenok.tasktextinnowise.service.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.service.TextService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TextServiceImpl implements TextService {
  private static final Integer ONE = 1;
  private static final Integer TWO = 2;
  private static final String DELIMITER = "";
  private static final String REGEX_PUNCTUATION_SPACE = "[\\p{P}\\s]";

  @Override
  public Map<String, Map<String, Integer>> findMaxCountOfSentencesWithEqualWord(TextComponent component) {
    Map<String, Map<String, Integer>> sentencesAndMapWithWordsAndCount = new HashMap<>();
    List<TextComponent> paragraphs = component.getChildrenComponent();
    for (TextComponent paragraph : paragraphs) {
      List<TextComponent> sentences = paragraph.getChildrenComponent();
      for (TextComponent sentence : sentences) {
        String sentenceStr = sentence.toString();
        List<TextComponent> lexemes = sentence.getChildrenComponent();
        Map<String, Integer> wordsAndCountInSentence = new HashMap<>();
        for (TextComponent lexeme : lexemes) {
          String word = lexeme.toString().replaceAll(REGEX_PUNCTUATION_SPACE, DELIMITER).toLowerCase();
          if (wordsAndCountInSentence.containsKey(word)) {
            Integer count = wordsAndCountInSentence.get(word);
            wordsAndCountInSentence.put(word, count + ONE);
          } else {
            wordsAndCountInSentence.put(word, ONE);
          }
        }
        sentencesAndMapWithWordsAndCount.put(sentenceStr, wordsAndCountInSentence);
      }
    }
    return sentencesAndMapWithWordsAndCount.entrySet()
            .stream()
            .map(entry -> Map.entry(
                    entry.getKey(),
                    entry.getValue().entrySet()
                            .stream()
                            .filter(innerEntry -> innerEntry.getValue() > TWO)
                            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
            ))
            .filter(e -> !e.getValue().isEmpty())
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
  }

  @Override
  public List<String> sortSentencesASCCountOfLexeme(TextComponent component) {
    Map<String, Integer> map = new HashMap<>();
    List<TextComponent> paragraphs = component.getChildrenComponent();
    for (TextComponent paragraph : paragraphs) {
      List<TextComponent> sentences = paragraph.getChildrenComponent();
      for (TextComponent sentence : sentences) {
        int countLexemeInSentence = sentence.getChildrenComponent().size();
        map.put(sentence.toString(), countLexemeInSentence);
      }
    }
    return map.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .toList();
  }

  @Override
  public List<String> swapFirstAndLastLexemeInSentence(TextComponent component) {
    List<String> sentencesNew = new ArrayList<>();
    List<TextComponent> paragraphs = component.getChildrenComponent();
    for (TextComponent paragraph : paragraphs) {
      List<TextComponent> sentences = paragraph.getChildrenComponent();
      for (TextComponent sentence : sentences) {
        List<String> lexemesNew = new ArrayList<>();
        List<TextComponent> lexemes = sentence.getChildrenComponent();
        if (lexemes.size() > ONE) {
          int indexLastLexeme = lexemes.size() - ONE;
          String firstLexeme = lexemes.get(0).toString();
          String lastLexeme = lexemes.get(indexLastLexeme).toString();
          lexemesNew.add(lastLexeme);
          for (int i = 1; i < lexemes.size() - ONE; i++) {
            lexemesNew.add(lexemes.get(i).toString());
          }
          lexemesNew.add(firstLexeme);
          String sentenceNew = String.join(DELIMITER, lexemesNew);
          sentencesNew.add(sentenceNew);
        } else {
          sentencesNew.add(lexemes.get(0).toString());
        }
      }
    }
    return sentencesNew;
  }
}