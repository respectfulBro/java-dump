public class anonClasses {
    public static  void main(String[]args){
        Perro dog1 = new Perro();
        dog1.speak();
        
        Perro dog2 = new Perro(){
            @Override
            void speak(){
                System.out.println("Scooby Doo says *Ruh Roh*");
            }
        };
        dog2.speak();
    }
}
