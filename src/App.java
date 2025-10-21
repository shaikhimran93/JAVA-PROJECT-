class Dog{
    String name;
    int age;
    String breed;
    
    void  eating()
    {
        System.out.println("dog is eating the dinner");
    }
    void  sleeping ()
    {
        System.out.println("dog is sleeping at night");
    
    }
    void bark()
    {
        System.out.println("dog is walking on the road and bark the people ");
    }

}
class ball
{
    public static void main(String []args){
        Dog maxy=new Dog ();
        maxy.name="maxy";
        maxy.age= 5;
        maxy.breed="german shepherd";
        //callin a method
        maxy.eating();
        maxy.sleeping();
        maxy.bark();
        {
            System.out.println("name: "+ maxy.name);
            System.out.println("age:"+maxy.age);
            System.out.println("breed:"+maxy.breed);
        }
        
        
    
        
    }
}

