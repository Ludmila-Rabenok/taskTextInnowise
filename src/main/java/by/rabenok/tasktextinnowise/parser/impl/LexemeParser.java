package by.rabenok.tasktextinnowise.parser.impl;

import by.rabenok.tasktextinnowise.composite.impl.SymbolLeaf;
import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.impl.TextComposite;
import by.rabenok.tasktextinnowise.composite.TextType;
import by.rabenok.tasktextinnowise.parser.AbstractTextParser;

public class LexemeParser extends AbstractTextParser {
  private static final char SPACE = ' ';

  @Override
  public TextComposite parse(String lexeme) {
    TextComposite textComposite = new TextComposite();
    textComposite.setType(TextType.LEXEME);
    char[] lettersAndPunctuations = lexeme.toCharArray();
    for (char ch : lettersAndPunctuations) {
      if (Character.isLetterOrDigit(ch)) {
        TextComponent textComponent = new SymbolLeaf(ch, TextType.LETTER);
        textComposite.add(textComponent);
      } else {
        TextComponent textComponent = new SymbolLeaf(ch, TextType.PUNCTUATION);
        textComposite.add(textComponent);
      }
    }
    TextComponent textComponent = new SymbolLeaf(SPACE, TextType.SPACE);
    textComposite.add(textComponent);
    return textComposite;
  }
}