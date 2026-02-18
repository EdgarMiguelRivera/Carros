public class Carros{
    private String marca;
    private String velocidad;
    private boolean standar;

    //Setters
    public void setMarca(String marca){
        this.marca = marca;
    }
    public void setVelocidad(String velocidad){
        this.velocidad = velocidad;
    }
    public void setStandar(boolean  standar){
        this.standar = standar;
    }

    //Getters
    public String getMarca(){
        return this.marca;
    }
    public String getVelocidad(){
        return this.velocidad;
    }
    public boolean getStandar(){
        return this.standar;
    }

}