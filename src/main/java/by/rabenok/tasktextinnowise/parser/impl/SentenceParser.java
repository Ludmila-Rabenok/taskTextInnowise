package by.rabenok.tasktextinnowise.parser.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.impl.TextComposite;
import by.rabenok.tasktextinnowise.composite.TextType;
import by.rabenok.tasktextinnowise.parser.AbstractTextParser;

public class SentenceParser extends AbstractTextParser {
  private static final String REGEX_LEXEME = "\\s+";

  public SentenceParser(AbstractTextParser parser) {
    this.successor = parser;
  }
  @Override
  public TextComposite parse(String sentence) {
    TextComposite textComposite = new TextComposite();
    textComposite.setType(TextType.SENTENCE);
    String[] lexemes = sentence.split(REGEX_LEXEME);
    for (String lexeme : lexemes) {
      TextComponent textComponent = successor.parse(lexeme);
      textComposite.add(textComponent);
    }
    return textComposite;
  }
}