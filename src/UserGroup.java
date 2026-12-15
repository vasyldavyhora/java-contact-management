// Vasyl Davyhora

import java.util.Set;

interface UserGroup{
	void add(User<?> user) ; // add user to set, throw a Custom exception if user is null.
	boolean remove(User<?> user) ; // remove user if present; return true if removed, false otherwise;
	boolean search(User<?> user) ; // returns true if user is in the set
	User<?> getUser(String fullName) ; // returns user if its is in the set, otherwise return null.
	Set<User<?>> getGroup() ; //returns a set of User
	Set<User<?>> getGroupBySurname() ; //returns a set of User sorted by surname using a custom Comparator
	String toString() ; // shows a list of all people including first name, surname and contact details sorted by firstname.
}
