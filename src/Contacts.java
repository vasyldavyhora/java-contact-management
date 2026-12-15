// Vasyl Davyhora

import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Contacts implements UserGroup, Iterator<User<?>> {

  private HashSet<User<?>> hashSet = new HashSet<>();
  private Iterator<User<?>> iterator;

  @Override
  public void add(User<?> user) {
    if (user == null) {
      throw new UserIsNull("User cannot be null");
    } else {
      hashSet.add(user);
    }
  }

  @Override
  public boolean remove(User<?> user) {
   return hashSet.remove(user);
  }
  @Override
  public boolean search(User<?> user){
   return hashSet.contains(user);
  }

  @Override
  public User<?> getUser(String fullName) {
    for (User<?> u : hashSet) {
      if ((u.getFirstName() + " " + u.getSurName()).equals(fullName)) {
        return u;
      }
    }
    return null;
  }

  @Override
  public Set<User<?>> getGroup() {
    return hashSet;
  }

  @Override
  public Set<User<?>> getGroupBySurname() {

    TreeSet<User<?>> sortedSet = new TreeSet<>(
        Comparator.comparing((User<?> u) -> u.getSurName())
            .thenComparing(u -> u.getFirstName()));

    for (User<?> u : hashSet) {
      sortedSet.add(u);
    }
    return sortedSet;
  }

  @Override
  public String toString() {

    TreeSet<User<?>> sortedSet = new TreeSet<>();

    for (User<?> u : hashSet) {
      sortedSet.add(u);
    }
    return sortedSet.toString();
  }

  @Override
  public boolean hasNext() {
    if (iterator == null) {
      iterator = hashSet.iterator();
    }
    return iterator.hasNext();

  }

  @Override
  public User<?> next() {
    if (iterator == null) {
      iterator = hashSet.iterator();
    }
    return iterator.next();
  }

}
