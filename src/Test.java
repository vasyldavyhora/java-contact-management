// Vasyl Davyhora

import java.util.HashMap;

public class Test {
  public static void main(String args[]){

  HashMap<User<?>, Contacts> group=new HashMap<>();

  User<Integer> user1=new User<Integer>("Jon","Smith",38067456);
  User<String> user2=new User<String>("Alex","Moran","alexMoran@example.com");
  User<Integer> user3=new User<Integer>("Steve","Dooglas", 38095678);

  Contacts contacts1=new Contacts();
  Contacts contacts2=new Contacts();
  Contacts contacts3=new Contacts();

  group.put(user1,contacts1);
  group.put(user2,contacts2);
  group.put(user3,contacts3);



  User<Integer> user4=new User<Integer>("Mike","Vazovski",380671);
  User<String> user5=new User<String>("Tom","Brown","tomBrown@example.com");
  User<Integer> user6=new User<Integer>("Peter","Parker", 380439);
  User<String> user7=new User<String>("Nancy","Gracy", "nancyGracy@example.com");


  contacts1.add(user1);
  contacts1.add(user2);
  contacts1.add(user3);

  contacts2.add(user4);
  contacts2.add(user1);
  contacts2.add(user5);

  contacts3.add(user6);
  contacts3.add(user5);
  contacts3.add(user7);

  System.out.println(contacts1.getGroup().size());
    contacts1.add(user1);
  System.out.println(contacts1.getGroup().size());

  System.out.println(contacts1.search(user1));
  System.out.println(contacts1.search(user7));

  System.out.println(contacts2.remove(user4));
  System.out.println(contacts2.remove(user7));

  try{
    contacts1.add(null);
  }catch(UserIsNull e){
    System.out.println(e.getMessage());
  }
  catch(InvalidNameException f){
    System.out.println(f.getMessage());
  }
  }
}
