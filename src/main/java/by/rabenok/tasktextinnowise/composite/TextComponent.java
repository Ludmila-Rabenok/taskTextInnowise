package by.rabenok.tasktextinnowise.composite;

import java.util.List;

public interface TextComponent {

  void add(TextComponent textComponent);

  List<TextComponent> getChildrenComponent();

  int count();
}