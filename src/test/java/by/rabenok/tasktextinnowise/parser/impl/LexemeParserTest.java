package by.rabenok.tasktextinnowise.parser.impl;

import by.rabenok.tasktextinnowise.composite.TextType;
import by.rabenok.tasktextinnowise.composite.impl.SymbolLeaf;
import by.rabenok.tasktextinnowise.composite.impl.TextComposite;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LexemeParserTest {
  private static final String LEXEME = "Good";

  @Test
  void shouldParse() {
    LexemeParser parser = new LexemeParser();
    TextComposite expected = new TextComposite();
    expected.add(new SymbolLeaf('G', TextType.LETTER));
    expected.add(new SymbolLeaf('o', TextType.LETTER));
    expected.add(new SymbolLeaf('o', TextType.LETTER));
    expected.add(new SymbolLeaf('d', TextType.LETTER));
    expected.add(new SymbolLeaf(' ', TextType.SPACE));
    expected.setType(TextType.LEXEME);

    TextComposite actual = parser.parse(LEXEME);
    int actualSize = actual.getChildrenComponent().size();

    assertAll(() -> assertEquals(5, actualSize),
            () -> assertEquals(expected.getChildrenComponent(), actual.getChildrenComponent()),
            () -> assertEquals(expected.getType(), actual.getType()));
  }
}