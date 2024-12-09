package user;

/****
 ***** Created by pcurr on 15/11/2024
 ***** Doctor subclass
 *****/

public class Doctor extends User
{
   String practice;

   public Doctor(String name, String id, String practice)
   {
      super(name, id);
      this.practice = practice;
   }//constructor

   public Doctor(String name, String type, String email, String passwordHash, String practice)
   {
      super(name, type, email, passwordHash);
      this.practice = practice;
   }//constructor

   public long getId()
   {
      return super.getId();
   }//getID

   public String toString()
   {
      return super.toString()
              + "\n\tpractice:\t" + practice;
   }//toString

   public String getPractice()
   {
      return this.practice;
   }
}//class
