package by.rabenok.tasktextinnowise.parser.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextType;
import by.rabenok.tasktextinnowise.composite.impl.TextComposite;
import by.rabenok.tasktextinnowise.parser.AbstractTextParser;

public class TextParser extends AbstractTextParser {
  private static final String REGEX_PARAGRAPH = "\\R+";

  public TextParser(AbstractTextParser parser) {
    this.successor = parser;
  }

  @Override
  public TextComposite parse(String text) {
    TextComposite textComposite = new TextComposite();
    textComposite.setType(TextType.TEXT);
    String[] paragraphs = text.split(REGEX_PARAGRAPH);
    for (String paragraph : paragraphs) {
      TextComponent textComponent = successor.parse(paragraph);
      textComposite.add(textComponent);
    }
    return textComposite;
  }
}