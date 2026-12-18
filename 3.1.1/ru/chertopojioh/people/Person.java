package ru.chertopojioh.people;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Person {

  private final Name name;
  private final Person father;

  public Person(String name) {
    this(null, new Name(name));
  }

  public Person(Name name) {
    this(null, name);
  }

  public Person(Person father, String name) {
    this(father, new Name(name));
  }

  public Person(Person father, Name name) {
    this.father = father;
    this.name = Objects.requireNonNull(name);
  }

  public Person getFather() {
    return father;
  }

  public Name getName() {
    return name;
  }

  public String getFirstName() {
    return name.getFirstName();
  }

  public String getLastName() {
    if (!Name.isBlank(name.getLastName())) {
      return name.getLastName();
    }
    return father == null ? null : father.getLastName();
  }

  public String getMiddleName() {
    if (!Name.isBlank(name.getMiddleName())) {
      return name.getMiddleName();
    }
    String fatherName = father == null ? null : father.getFirstName();
    if (Name.isBlank(fatherName)) {
      return null;
    }
    char last = fatherName.charAt(fatherName.length() - 1);
    if (last == 'й' || last == 'ь') {
      return fatherName.substring(0, fatherName.length() - 1) + "евич";
    }
    return fatherName + "ович";
  }

  @Override
  public String toString() {
    return Stream.of(getLastName(), getFirstName(), getMiddleName())
        .filter(part -> !Name.isBlank(part))
        .collect(Collectors.joining(" "));
  }
}
