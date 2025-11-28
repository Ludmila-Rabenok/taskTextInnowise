package by.rabenok.tasktextinnowise.chainofresponsobility;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextComposite;
import by.rabenok.tasktextinnowise.composite.TextType;

public class SentenceParser extends AbstractTextParser{
  private static final String REGEX_WORD = "[ ,;\\s]+";///////////////

  public SentenceParser() {
    this.successor = new WordParser();
  }
  @Override
  public TextComposite parse(String sentence) {////////////////лексемы
    TextComposite textComposite = new TextComposite();
    textComposite.setType(TextType.SENTENCE);
    String[] words = sentence.split(REGEX_WORD);
    for (String word : words) {
      TextComponent textComponent = successor.parse(word);
      textComposite.add(textComponent);
      System.out.println(word);
    }
    return textComposite;
  }
}
