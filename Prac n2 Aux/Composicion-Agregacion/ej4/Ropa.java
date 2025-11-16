public class Ropa {
    private String tipo;
    private String material;

    public Ropa(String tipo, String material){
        this.tipo = tipo;
        this.material = material;
    }

    public String getTipo(){
        return this.tipo;
    }

    public String getMaterial(){
        return this.material;
    }
}
