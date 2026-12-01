public class Main {

    public static void main(String[] args) {
        String textoOriginal = "Padroes de Projetos Orientados a Objetos - Template Method";

        ProcessadorTexto maiuscula = new TudoMaiuscula();
        ProcessadorTexto minuscula = new TudoMinuscula();

        System.out.println("Original:   " + textoOriginal);
        System.out.println("Maiusculo:  " + maiuscula.processarTexto(textoOriginal));
        System.out.println("Minusculo:  " + minuscula.processarTexto(textoOriginal));
    }
}
