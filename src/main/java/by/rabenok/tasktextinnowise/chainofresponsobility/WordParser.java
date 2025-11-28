package by.rabenok.tasktextinnowise.chainofresponsobility;

import by.rabenok.tasktextinnowise.composite.SymbolLeaf;
import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextComposite;
import by.rabenok.tasktextinnowise.composite.TextType;

public class WordParser extends AbstractTextParser {

  @Override
  public TextComposite parse(String word) {
    TextComposite textComposite = new TextComposite();
    textComposite.setType(TextType.WORD);
    char[] letters = word.toCharArray();
    for (char letter : letters) {
      TextComponent textComponent = new SymbolLeaf(letter,TextType.LETTER);
      textComposite.add(textComponent);
      System.out.println(letter);
    }
    return textComposite;
  }
}
