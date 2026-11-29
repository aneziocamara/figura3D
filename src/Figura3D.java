public abstract class Figura3D {

    private int x,y,z;

    public Figura3D(int x, int y, int z) {
        this.x = 3;
        this.y = 0;
        this.z = 3;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public double distanciaOrigem(){
        return Math.sqrt(x*x + y*y + z*z);
    }

    public abstract double calcularArea(int x,int y,int z);

    public abstract double calcularVolume(int x,int y,int z);

    public abstract String exibeInformacao();

    @Override
    public String toString() {
        return "Figura3D{" +
                "Área do cilindro = " + 3.1415*x*x+2*3.1415*x*z +
                ", Volume do cilindro = " + 3.1415*x*x*z +
                '}';
    }
}
