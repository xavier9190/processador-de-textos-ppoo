public abstract class ProcessadorTexto {

    public final String processarTexto(String entrada) {
        if (entrada == null) {
            return null;
        }
        char[] caracteres = extrairCaracteres(entrada);
        char[] caracteresConvertidos = converterCaracteres(caracteres);
        return juntarCaracteres(caracteresConvertidos);
    }

    protected char[] extrairCaracteres(String texto) {
        return texto.toCharArray();
    }

    protected abstract char[] converterCaracteres(char[] chars);

    protected String juntarCaracteres(char[] chars) {
        return new String(chars);
    }
}
