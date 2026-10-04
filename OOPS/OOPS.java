import java.util.*;


//ENCAPSULATION

// public class OOPS {
//     public static void main(String[] args) {
//         Pen p1 = new Pen(); // created a pen object called p1
//         p1.setColor("blue");
//         // System.out.println(p1.color);
//         // p1.tip = 5;
//         p1.setTip(5);
//         // System.out.println(p1.tip);
//         System.out.println(p1.getTip());
//         System.out.println(p1.getColor());

//         BankAccount myAcc = new BankAccount();
//         myAcc.setPassword("rohit@18");
//         myAcc.username = "rohit";
//         System.out.println(myAcc.username);

//         //java makes a constructor only if there is are other constructors created
//         // Student s1 = new Student();
//         // Student s2 = new Student("rohit");
//         // Student s3 = new Student("aman",5);
//         // System.out.println(s3.roll + " " + s3.name);

//         //COPY CONSTRUCTORS
//         Student s1 = new Student();
//         s1.name = "rohit";
//         s1.roll = 4;     
//         s1.marks[0] = 1;
//         s1.marks[1] = 2;
//         s1.marks[2] = 3;

//         Student s2 = new Student(s1);
//         s1.marks[0] = 10;               
//         for(int i = 0 ; i < 3 ; i++){
//             System.out.println(s2.marks[i]);
//         }
//         // System.out.println(s2.roll);
//     }
// }


// class Student {
//     String name;
//     int roll;
//     int marks[];
    
//     Student(){
//         System.out.println("constructor is called");
//         marks = new int[3];
//     }
//     // Student(String name){
//     //     this.name = name;
//     // }
//     // Student(String name,int roll){
//     //     this.name = name;
//     //     this.roll = roll;
//     // }

//     Student(Student s1){      //shallow copy constructor - changes made in s1 WILL reflect in s2 
//         this.name = s1.name;
//         this.roll = s1.roll;
//         this.marks = s1.marks;
//     }
//     // Student(Student s1){        //deep copy constructors - changes are independent 
//     //     marks = new int[3];
//     //     this.name = s1.name;
//     //     this.roll = s1.roll;
//     //     for(int i = 0 ; i < 3 ; i++){
//     //         this.marks[i] = s1.marks[i];
//     //     }
//     // }

// }

// class BankAccount{
//     public String username;
//     private String password;                         
//     public void setPassword(String pwd){
//         password = pwd;
//     }
// }
//     class Pen{
//         private String color;
//         private int tip; 

//         String getColor(){    //getter - to access private members
//             return color;
//         }
//         int getTip(){
//             return tip;
//         }


//         void setColor(String color){     // setter 
//             this.color = color;          // this keyword refers to the current object 
//         }
//         void setTip(int tip){
//             this.tip = tip;
//         }
//     }

//INHERITANCE

public class OOPS {
    public static void main(String[] args) {
        Animal shark = new Animal();
        shark.eat();

        african kevin = new african();
        kevin.color();
        american john = new american();
        john.color();

        bear Bear = new bear();
        Bear.eats();
    }
}
//base class
class Animal{
    void eat(){
        System.out.println("eats");
    }
    void breathes(){
        System.out.println("breathes");
    }
}
//derived class
class Fish extends Animal{
    void swim(){
        System.out.println("swims in water");
    }
}
//multi level inheritance - class animal , class mammal extends animal , class dog extends mammal

//POLYMORPHISM
//method overiding - two same functions with different work,the class name with which the object is created that func executes
//method overloading - same function names diffrent parameters - run time execution

//ABSTRACTION - showing only imp parts to user and hiding unnecessary parts
abstract class Human{
    void eat(){
        System.out.println("eats");
    }
    abstract void color();
    }
class african extends Human{
    void color(){
        System.out.println("black");
    }
}
class american extends Human{
    void color(){
        System.out.println("white");
    }
}
// parent class constructors calls first and then child and so on 

//interfaces - multiple inheritance , total abstraction
interface Herbivore{
    void eats();
}
interface Carnivore{
    void eats();
}
class bear implements Herbivore,Carnivore{
    public void eats(){
        System.out.println("eats both grass and meat");
    }
}

//static - for properties applies to all objects of the class. occupies less space in memory doesnt create extra variables

// parent reference = child object 
class Complex{
    void add(int real,int imaginary){
        System.out.println("SUM:-"+ (real + imaginary));
     }
}


