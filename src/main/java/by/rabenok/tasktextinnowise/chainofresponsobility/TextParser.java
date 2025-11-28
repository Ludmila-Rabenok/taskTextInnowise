package by.rabenok.tasktextinnowise.chainofresponsobility;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextComposite;
import by.rabenok.tasktextinnowise.composite.TextType;

public class TextParser extends AbstractTextParser {
  private static final String REGEX_PARAGRAPH = "(?=(\\t| {4}))";

  public TextParser() {
    this.successor = new ParagraphParser();
  }

  @Override
  public TextComposite parse(String text) {
    TextComposite textComposite = new TextComposite();
    textComposite.setType(TextType.TEXT);
    String[] paragraphs = text.split(REGEX_PARAGRAPH);
    for (String paragraph : paragraphs) {
      TextComponent textComponent = successor.parse(paragraph);
      textComposite.add(textComponent);
      System.out.println(paragraph);
    }
    return textComposite;
  }
}
