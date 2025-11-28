package by.rabenok.tasktextinnowise.composite;

public interface TextComponent {

  void add(TextComponent textComponent);
  String action();

  int count();
}