package by.rabenok.tasktextinnowise.composite.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Objects;

public class SymbolLeaf implements TextComponent {
  private static final Logger LOGGER = LogManager.getLogger();
  private final char symbol;
  private final TextType type;

  public SymbolLeaf(char symbol, TextType type) {
    this.symbol = symbol;
    this.type = type;
  }

  @Override
  public void add(TextComponent textComponent) {
    LOGGER.error("SymbolLeaf does not contain child components. You can't add TextComponent.");
    throw new UnsupportedOperationException("SymbolLeaf does not contain child components. You can't add TextComponent.");

  }

  @Override
  public List<TextComponent> getChildrenComponent() {
    LOGGER.error("SymbolLeaf does not contain child components. You can't get TextComponent.");
    throw new UnsupportedOperationException("SymbolLeaf does not contain child components. You can't get TextComponent.");
  }

  @Override
  public int count() {
    return 1;
  }

  @Override
  public String toString() {
    return String.valueOf(symbol);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    SymbolLeaf that = (SymbolLeaf) o;
    return symbol == that.symbol && type == that.type;
  }

  @Override
  public int hashCode() {
    return Objects.hash(symbol, type);
  }
}