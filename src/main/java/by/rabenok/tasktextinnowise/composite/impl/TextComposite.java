package by.rabenok.tasktextinnowise.composite.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TextComposite implements TextComponent {
  private final List<TextComponent> components = new ArrayList<>();
  private TextType type;

  public TextType getType() {
    return type;
  }

  public void setType(TextType type) {
    this.type = type;
  }

  public void add(TextComponent textComponent) {
    components.add(textComponent);
  }

  @Override
  public List<TextComponent> getChildrenComponent() {
    return components;
  }

  @Override
  public int count() {
    int counter = 0;
    for (TextComponent component : components) {
      counter += component.count();
    }
    return counter;
  }

  @Override
  public String toString() {
    String text = "";
    for (TextComponent component : components) {
      text += component.toString();
    }
    return text;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    TextComposite composite = (TextComposite) o;
    return Objects.equals(components, composite.components) && type == composite.type;
  }

  @Override
  public int hashCode() {
    return Objects.hash(components, type);
  }
}