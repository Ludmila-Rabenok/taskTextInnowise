package by.rabenok.tasktextinnowise.parser.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextType;
import by.rabenok.tasktextinnowise.composite.impl.TextComposite;
import by.rabenok.tasktextinnowise.parser.AbstractTextParser;

public class ParagraphParser extends AbstractTextParser {
  private static final String REGEX_SENTENCE = "(?<=[.!?])\\s*";

  public ParagraphParser(AbstractTextParser parser) {
    this.successor = parser;
  }

  @Override
  public TextComposite parse(String paragraph) {
    TextComposite textComposite = new TextComposite();
    textComposite.setType(TextType.PARAGRAPH);
    String[] sentences = paragraph.split(REGEX_SENTENCE);
    for (String sentence : sentences) {
      TextComponent textComponent = successor.parse(sentence);
      textComposite.add(textComponent);
    }
    return textComposite;
  }
}