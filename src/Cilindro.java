public class Cilindro extends Figura3D{

    public Cilindro(int x, int y, int z) {
        super(x, y, z);
    }

    @Override
    public double calcularArea(int x, int y, int z) {
        double areaCilindro = (3.1415*x*x+2*3.1415*x*z);
        return areaCilindro;
    }

    @Override
    public double calcularVolume(int x, int y, int z) {
        double volumeCilindro = (3.1415*x*x*z);
        return 0;
    }

    @Override
    public String exibeInformacao() {
        return toString();
    }


}


