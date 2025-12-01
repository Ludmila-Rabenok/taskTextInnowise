package by.rabenok.tasktextinnowise.composite.impl;

import by.rabenok.tasktextinnowise.composite.TextComponent;
import by.rabenok.tasktextinnowise.composite.TextType;

import java.util.ArrayList;
import java.util.List;

public class TextComposite implements TextComponent {
  private final List<TextComponent> components = new ArrayList<>();
  private TextType type;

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
//    return components.stream().mapToInt(TextComponent::count).sum();
  }

  @Override
  public String toString() {
    String text = "";
    for (TextComponent component : components) {
      text += component.toString();
    }
    return text;
  }
}