package Calculadora;

public final class ConversorExtenso {

    private ConversorExtenso() {}

    public static String numeroPorExtenso(double valor) {

        int inteiro = (int) valor;

        if (valor != inteiro)
            return "somente inteiros são suportados";

        if (valor < -9999 || valor > 9999)
            return "limite de ±9 999 excedido";

        if (valor < 0)
            return "menos " + numeroPorExtenso(-valor);
        
        if (valor == 0)
            return "zero";

        final String[] unidades = {
            "", "um", "dois", "três", "quatro",
            "cinco", "seis", "sete", "oito", "nove"
        };

        final String[] especiais = {
            "dez", "onze", "doze", "treze", "quatorze",
            "quinze", "dezesseis", "dezessete", "dezoito", "dezenove"
        };

        final String[] dezenas = {
            "", "", "vinte", "trinta", "quarenta",
            "cinquenta", "sessenta", "setenta", "oitenta", "noventa"
        };

        final String[] centenas = {
            "", "cento", "duzentos", "trezentos", "quatrocentos",
            "quinhentos", "seiscentos", "setecentos", "oitocentos", "novecentos"
        };

        StringBuilder sb = new StringBuilder();

        int n = inteiro;

        if (n >= 1000) {

            int milhar = n / 1000;

            sb.append(milhar == 1
                      ? "mil"
                      : numeroPorExtenso(milhar) + " mil");

            n %= 1000;

            if (n > 0)
                sb.append(" ");
            
        }

        if (n == 100) {

            sb.append("cem");

            return sb.toString();
            
        }

        if (n >= 100) {

            sb.append(centenas[n / 100]);

            n %= 100;

            if (n > 0)
                sb.append(" e ");
            
        }

        if (n >= 20) {

            sb.append(dezenas[n / 10]);

            n %= 10;

            if (n > 0)
                sb.append(" e ");

        } else if (n >= 10) {

            sb.append(especiais[n - 10]);

            n = 0;
            
        }

        if (n > 0)
            sb.append(unidades[n]);

        return sb.toString();

    }
}