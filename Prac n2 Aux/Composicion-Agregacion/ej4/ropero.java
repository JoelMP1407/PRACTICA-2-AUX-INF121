public class ropero {
    private String material;
    private Ropa[] ropa;
    private int nroRopas;

    public ropero(String material, int nroRopas){
        this.material = material;
        this.nroRopas = 20;
        this.ropa = new Ropa[nroRopas];
    }

    public void añadirPrendas(int nuevoNroRopas){
        Ropa[] nuevaRopa = new Ropa[this.nroRopas + nuevoNroRopas];

        for (int i=0; i<this.nroRopas; i++){
            nuevaRopa[i] = this.ropa[i];
        }

        this.ropa = nuevaRopa;
        this.nroRopas += nuevoNroRopas;
    }

    public void eliminarPrenda(String material, String tipo){
        for (int i=0; i < nroRopas; i++){
            if (ropa[i] != null && (ropa[i].getMaterial().equals(material) || ropa[i].getTipo().equals(tipo))){
                ropa[i] = null;
                break;
            }
        }
    }

    public void mostrarPrenda(String material, String tipo){
        for (int i=0; i < nroRopas; i++){
            if (ropa[i] != null && (ropa[i].getMaterial().equals(material) || ropa[i].getTipo().equals(tipo))){
                System.out.println("Ropa encontrada[Tipo: " + ropa[i].getTipo() + ", Material: " + ropa[i].getMaterial() + "]");
            }
        }
    }
}
