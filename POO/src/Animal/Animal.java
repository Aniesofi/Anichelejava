public class Animal {
    public void fazerSom(){
    System.out.println("o animal faz o som");
    
}
public class Cachorro extends Animal {
    @Override
    public void fazerSom(){
    System.out.println("o cachorro late!");
    }
  
}
public class Gato extends Animal {
    @Override
    public void fazerSom(){
    System.out.println("o gato mia!");

    
}
}
}
