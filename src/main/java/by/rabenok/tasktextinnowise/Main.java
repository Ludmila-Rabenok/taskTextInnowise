package by.rabenok.tasktextinnowise;

import by.rabenok.tasktextinnowise.chainofresponsobility.AbstractTextParser;
import by.rabenok.tasktextinnowise.chainofresponsobility.TextParser;
import by.rabenok.tasktextinnowise.composite.TextComposite;

public class Main {
  public static void main(String[] args) {
    Text textClass = new Text();
    String text = textClass.text;
    AbstractTextParser parser = new TextParser();
    TextComposite composite = parser.parse(text);
  }
}