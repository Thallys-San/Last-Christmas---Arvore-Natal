public class ArvoreNatal {
    public static void main(String[] args) throws InterruptedException {
        String reset = "\033[0m";
        String[] verdes = { "\033[32;1m", "\033[32m", "\033[32;2m" };
        String[] luzes = { "\033[31m", "\033[33m", "\033[34m", "\033[35m", "\033[36m" };
        String[] enfeites = { "o", "@", "0" };

        String[] arvore = {
            "        *        ",
            "       ***       ",
            "      *****      ",
            "     *******     ",
            "    *********    ",
            "   ***********   ",
            "  *************  ",
            " *************** ",
            "*****************",
            "       |||       ",
            "       |||       "
        };

        String chao = "    ~~~~~~~~~    ";

        // Letra simplificada de Last Christmas
        String[] letra = {
            "Last Christmas I gave you my heart",
            "But the very next day you gave it away",
            "This year, to save me from tears",
            "I'll give it to someone special"
        };

        // Tempos em ms para cada linha da letra
        int[] tempos = { 4000, 3800, 4600, 5000 };

        long inicioMusica = System.currentTimeMillis();
        int letraAtual = 0;
        java.util.List<String> letrasMostradas = new java.util.ArrayList<>();
        long[] acumuladoTempos = new long[tempos.length];

        // calcula o tempo acumulado de cada linha
        acumuladoTempos[0] = tempos[0];
        for (int i = 1; i < tempos.length; i++) {
            acumuladoTempos[i] = acumuladoTempos[i - 1] + tempos[i];
        }

        while (true) {
            long tempoPassado = System.currentTimeMillis() - inicioMusica;

        if (letraAtual < letra.length && tempoPassado >= acumuladoTempos[letraAtual]) {
            letrasMostradas.add(letra[letraAtual]);
            letraAtual++;
        }

            // Limpa tela
            System.out.print("\033[H\033[2J");
            System.out.flush();

            int maxLinhas = Math.max(arvore.length, letrasMostradas.size());
for (int i = 0; i < maxLinhas; i++) {
    String linhaArvore = i < arvore.length ? arvore[i] : "                  "; // 18 espaços
    StringBuilder novaLinha = new StringBuilder();

    // Processa caracteres da linha da árvore
    for (char c : linhaArvore.toCharArray()) {
        if (c == '*') {
            double chance = Math.random();
            if (chance < 0.15) {
                novaLinha.append(luzes[(int) (Math.random() * luzes.length)]).append('*').append(reset);
            } else if (chance < 0.25) {
                novaLinha.append(luzes[(int) (Math.random() * luzes.length)])
                        .append(enfeites[(int) (Math.random() * enfeites.length)]).append(reset);
            } else {
                novaLinha.append(verdes[(int) (Math.random() * verdes.length)]).append('*').append(reset);
            }
        } else if (c == '|') {
            novaLinha.append("\033[33m|\033[0m");
        } else {
            novaLinha.append(' ');
        }
    }

    // Adiciona a letra da música na mesma linha, se houver
    String letraLinha = i < letrasMostradas.size() ? letrasMostradas.get(i) : "";
    novaLinha.append("    ").append(letraLinha); // 4 espaços de separação

    System.out.println(novaLinha);
}


            // Chão da árvore
            StringBuilder linhaChao = new StringBuilder();
            for (char c : chao.toCharArray()) {
                if (c == '~' && Math.random() < 0.3) {
                    linhaChao.append("\033[37m*\033[0m");
                } else {
                    linhaChao.append(c);
                }
            }
            System.out.println(linhaChao);

            

            Thread.sleep(200);
        }
    }
}
