package ru.chertopojioh.people;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class Name {

  private final String firstName;
  private final String lastName;
  private final String middleName;

  public Name(String firstName) {
    this(firstName, null, null);
  }

  public Name(String firstName, String lastName) {
    this(firstName, lastName, null);
  }

  public Name(String firstName, String lastName, String middleName) {
    if (isBlank(firstName) && isBlank(lastName) && isBlank(middleName)) {
      throw new IllegalArgumentException("Имя должно содержать хотя бы одну непустую часть");
    }
    this.firstName = firstName;
    this.lastName = lastName;
    this.middleName = middleName;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getMiddleName() {
    return middleName;
  }

  static boolean isBlank(String value) {
    return value == null || value.isBlank();
  }

  @Override
  public String toString() {
    return Stream.of(lastName, firstName, middleName)
        .filter(part -> !isBlank(part))
        .collect(Collectors.joining(" "));
  }
}
