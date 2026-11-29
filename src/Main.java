//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Cilindro cilindro = new Cilindro(3,0,3);

    cilindro.calcularArea(3,0,3);
    cilindro.calcularVolume(3,0,3);

    System.out.println(cilindro.exibeInformacao());

}
