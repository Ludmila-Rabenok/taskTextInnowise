package by.rabenok.tasktextinnowise.chainofresponsobility;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextComposite;
import by.rabenok.tasktextinnowise.composite.TextType;

public class ParagraphParser extends AbstractTextParser {
  private static final String REGEX_SENTENCE = "[.!?]\\s+";

  public ParagraphParser() {
    this.successor = new SentenceParser();
  }

  @Override
  public TextComposite parse(String paragraph) {
    TextComposite textComposite = new TextComposite();
    textComposite.setType(TextType.PARAGRAPH);
    String[] sentences = paragraph.split(REGEX_SENTENCE);
    for (String sentence : sentences) {
      TextComponent textComponent = successor.parse(sentence);
      textComposite.add(textComponent);
      System.out.println(sentence);
    }
    return textComposite;
  }
}
