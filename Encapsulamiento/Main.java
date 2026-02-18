public class Main {
    public static void main(String[] args) {
        Carros Mclaren = new Carros();
        Mclaren.setMarca("Mclaren");
        Mclaren.setVelocidad("300km/h");
        Mclaren.setStandar(true);
        
        System.out.println(Mclaren.getMarca());
        System.out.println(Mclaren.getVelocidad());
        System.out.println(Mclaren.getStandar());
        
        Carros Skailan = new Carros();
        Skailan.setMarca("Nissan");
        Skailan.setVelocidad("600km/h");
        Skailan.setStandar(true);
        
        System.out.println(Skailan.getMarca());
        System.out.println(Skailan.getVelocidad());
        System.out.println(Skailan.getStandar());


        Carros Vocho = new Carros();
        Vocho.setMarca("Volkswagen");
        Vocho.setVelocidad("1000km/h");
        Vocho.setStandar(true);
        
        System.out.println(Vocho.getMarca());
        System.out.println(Vocho.getVelocidad());
        System.out.println(Vocho.getStandar());
    }
}