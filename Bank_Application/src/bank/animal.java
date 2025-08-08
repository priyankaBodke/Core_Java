package bank;

//multilevel inheritance
class animal{
public void eat(){
System.out.println("Animal class");
}
}
class mammal extends animal{
public void wallk(){
System.out.println("Dog class");
}


}class Dog extends mammal {
public void bark(){
System.out.println("cat class");
}
public static void main(String args[])
{
Dog ob1=new Dog();
ob1.eat();
ob1.wallk();
ob1.bark();

}

} 