package by.rabenok.tasktextinnowise.service.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.service.TextService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TextServiceImpl implements TextService {
  private static final Integer ONE = 1;
  private static final String DELIMITER = " ";
  private static final String REGEX_PUNCTUATION = "[^\\w\\s]";

  @Override
  public Map<String, Integer> findMaxCountOfSentencesWithEqualWord(TextComponent component) {
    Map<String, Integer> map = new HashMap<>();
    List<TextComponent> paragraphs = component.getChildrenComponent();
    for (TextComponent paragraph : paragraphs) {
      List<TextComponent> sentences = paragraph.getChildrenComponent();
      for (TextComponent sentence : sentences) {
        List<TextComponent> lexemes = sentence.getChildrenComponent();
        for (TextComponent lexeme : lexemes) {
          String word = lexeme.toString().replaceAll(REGEX_PUNCTUATION, "");
          if (map.containsKey(word)) {
            Integer count = map.get(word);
            map.put(word, count + ONE);
          } else {
            map.put(word, ONE);
          }
        }
      }
    }
    List<String> wordsWhichEqual = map.entrySet()
            .stream()
            .filter(x -> x.getValue() > ONE)
            .map(Map.Entry::getKey)
            .toList();
    Map<String, Integer> sentencesAndCountRepeatedWord = new HashMap<>();
    List<TextComponent> paragraphList = component.getChildrenComponent();
    for (TextComponent paragraph : paragraphList) {
      List<TextComponent> sentences = paragraph.getChildrenComponent();
      for (TextComponent sentence : sentences) {
        int countRepeatedWordInSentence = 0;
        for (String word : wordsWhichEqual) {
          if (sentence.toString().contains(word)) {
            countRepeatedWordInSentence++;
          }
        }
        sentencesAndCountRepeatedWord.put(sentence.toString(), countRepeatedWordInSentence);
      }
    }
    return sentencesAndCountRepeatedWord;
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
          int sizeLexemes = lexemes.size() - ONE;
          String firstLexeme = lexemes.get(0).toString();
          String lastLexeme = lexemes.get(sizeLexemes).toString();
          lexemesNew.add(lastLexeme);
          for (int i = 1; i < lexemes.size() - ONE; i++) {
            lexemesNew.add(lexemes.get(i).toString());
          }
          lexemesNew.add(firstLexeme);
          String sentenceNew = String.join(DELIMITER, lexemesNew);
          sentencesNew.add(sentenceNew);
        } else {
          StringBuilder sentenceNew = new StringBuilder();
          for (TextComponent textComponent : lexemes) {
            sentenceNew.append(textComponent.toString()).append(DELIMITER);
          }
          sentencesNew.add(sentenceNew.toString());
        }
      }
    }
    return sentencesNew;
  }
}