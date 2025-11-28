package by.rabenok.tasktextinnowise.chainofresponsobility;

import by.rabenok.tasktextinnowise.composite.TextComposite;

public abstract class AbstractTextParser {
  protected AbstractTextParser successor;

  public abstract TextComposite parse(String text);

  public void setSuccessor(AbstractTextParser successor) {
    this.successor = successor;
  }
}
