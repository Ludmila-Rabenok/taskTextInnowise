package by.rabenok.tasktextinnowise.parser;

import by.rabenok.tasktextinnowise.composite.impl.TextComposite;

public abstract class AbstractTextParser {
  protected AbstractTextParser successor;

  public abstract TextComposite parse(String text);
}