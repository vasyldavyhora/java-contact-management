// Vasyl Davyhora

import java.util.Objects;
public class User<T> implements Comparable<User<?>> {

private final String firstName;
private final String surName;
private T contact;

  public User(String firstName, String surName, T contact) {

    if (firstName == null || firstName.isEmpty() == true) {
      throw new InvalidNameException("Name could not be empty!");
    }
    if (surName == null || surName.isEmpty() == true) {
      throw new InvalidNameException("Name could not be empty!");
    }

    this.firstName = firstName;
    this.surName = surName;
    this.contact = contact;

  }

  public String getFirstName(){
    return firstName;
  }
  public String getSurName(){
    return surName;
  }
  public T getContact(){
    return contact;
  }
  public void setFirstName(String firstName){
    this.firstName=firstName;
  }

  public void setSurName(String surName){
    this.surName=surName;
  }
  public void setContact(T contact){
    this.contact=contact;
  }
  @Override
  public boolean equals(Object o) {
    if (!(o instanceof User<?>))
      return false;
    User<?> user = (User<?>) o;

    if (this.firstName.equals(user.firstName) && this.surName.equals(user.surName)) {
      return true;
    } else {
      return false;
    }
  }

  @Override
  public int compareTo(User<?> u) {

    int result = this.firstName.compareTo(u.firstName);

    if (result == 0) {
      result = this.surName.compareTo(u.surName);
    }
    return result;
  }
  @Override
  public int hashCode(){
    return Objects.hash(firstName, surName);
  }
  @Override
  public String toString(){
    return "First Name: "+firstName +'\n'+"Surname: "+surName+'\n'+"Contact: "+contact;
  }
}
