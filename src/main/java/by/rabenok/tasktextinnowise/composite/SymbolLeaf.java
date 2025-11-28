package by.rabenok.tasktextinnowise.composite;

public class SymbolLeaf implements TextComponent {
  private char symbol;
  private TextType type;

  public SymbolLeaf(char symbol) {
    this.symbol = symbol;
  }

  public SymbolLeaf(char symbol, TextType type) {
    this.symbol = symbol;
    this.type = type;
  }

  @Override
  public void add(TextComponent textComponent) {
    throw new UnsupportedOperationException();
  }

  @Override
  public String action() {
    return Character.toString(symbol);
  }

  @Override
  public int count() {
    return 1;
  }

  @Override
  public String toString() {
    final StringBuilder sb = new StringBuilder("SymbolLeaf{");
    sb.append("symbol=").append(symbol);
    sb.append(", type=").append(type);
    sb.append('}');
    return sb.toString();
  }
}
