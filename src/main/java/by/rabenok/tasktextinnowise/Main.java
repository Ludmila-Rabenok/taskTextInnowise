package by.rabenok.tasktextinnowise;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.parser.AbstractTextParser;
import by.rabenok.tasktextinnowise.parser.impl.LexemeParser;
import by.rabenok.tasktextinnowise.parser.impl.ParagraphParser;
import by.rabenok.tasktextinnowise.parser.impl.SentenceParser;
import by.rabenok.tasktextinnowise.parser.impl.TextParser;
import by.rabenok.tasktextinnowise.service.TextService;
import by.rabenok.tasktextinnowise.service.impl.TextServiceImpl;

public class Main {
  private static final String TEXT = "It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software likeAldus PageMaker including versions of Lorem Ipsum.\n\nIt is a long established fact that a reader will be distracted by the readable content of a page when looking at its layout. The point of using Ipsum is that it has a more-or-less normal distribution of letters, as opposed to using 'Content here, content here', making it look like readable по английски.\n\nIt is a established fact that a reader will be of a page when looking at its layout.\n\nBye.";

  public static void main(String[] args) {
    AbstractTextParser parser = new TextParser(new ParagraphParser(new SentenceParser(new LexemeParser())));
    TextComponent component = parser.parse(TEXT);
    System.out.println(component.toString());
    System.out.println(component.count());
    TextService service = new TextServiceImpl();
    service.findMaxCountOfSentencesWithEqualWord(component);
    service.sortSentencesASCCountOfLexeme(component);
    service.swapFirstAndLastLexemeInSentence(component);
  }
}