package by.rabenok.tasktextinnowise.parser.impl;

import by.rabenok.tasktextinnowise.composite.TextType;
import by.rabenok.tasktextinnowise.composite.impl.TextComposite;
import by.rabenok.tasktextinnowise.parser.AbstractTextParser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TextParserTest {
  private static final String TEXT = "Hello.\n\nGood morning. See you later. Bye.";
  @Mock
  AbstractTextParser paragraphParser;

  @Test
  void shouldParse() {
    TextParser parser = new TextParser(paragraphParser);
    TextComposite childComposite = new TextComposite();
    TextComposite expected = new TextComposite();
    expected.add(childComposite);
    expected.add(childComposite);
    expected.setType(TextType.TEXT);
    when(paragraphParser.parse(any(String.class))).thenReturn(childComposite);

    TextComposite actual = parser.parse(TEXT);
    int actualSize = actual.getChildrenComponent().size();

    assertAll(() -> assertEquals(2, actualSize),
            () -> assertEquals(expected.getChildrenComponent(), actual.getChildrenComponent()),
            () -> assertEquals(expected.getType(), actual.getType()));
  }
}