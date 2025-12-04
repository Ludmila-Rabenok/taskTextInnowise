package by.rabenok.tasktextinnowise.composite.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TextCompositeTest {
  @Mock
  TextComponent comp1;
  @Mock
  TextComponent comp2;
  TextComposite composite;

  @BeforeEach
  void setUp() {
    composite = new TextComposite();
    composite.add(comp1);
    composite.add(comp2);
  }

  @AfterEach
  void tearDown() {
    composite = null;
  }

  @Test
  void shouldCount() {
    when(comp1.count()).thenReturn(4);
    when(comp2.count()).thenReturn(5);

    int actual = composite.count();

    assertEquals(9, actual);
  }

  @Test
  void shouldToString() {
    when(comp1.toString()).thenReturn("To ");
    when(comp2.toString()).thenReturn("String");

    String actual = composite.toString();

    assertEquals("To String", actual);
  }
}