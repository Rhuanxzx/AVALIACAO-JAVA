//Trabalho Final - ALGORÍTMOS E PROGRAMAÇÃO BSI-2026.1
//Autores: Rhuan Rocha Rodrigues & Fabricio Lisboa Prado
//Professor: Liojes de Oliveira Carneiro

void main(){
    double[] medias = new double[20];
    String[] nomes = new String[20];
    int totalAlunos = 0;
    int opcao = 0;

    while  (opcao != 4) {
        System.out.println("=== MENU PRINCIPAL: GESTÃO DE TURMA ===");
        System.out.println("1 - Cadastrar Alunos e Médias");
        System.out.println("2 - Exibir Lista de Alunos e Notas");
        System.out.println("3 - Buscar Aluno");
        System.out.println("4 - Sair");
        opcao = Integer.parseInt(IO.readln("Escolha uma opção: "));

        if (opcao == 1) {
            totalAlunos = cadastrarAluno(nomes, medias, totalAlunos);
            ordenarAlunos(nomes, medias, totalAlunos);
        } else if (opcao == 2) {
            listarAlunos(nomes, medias, totalAlunos);
        } else if (opcao == 3) {
            if (totalAlunos == 0) {
                System.out.println("\nNenhum aluno cadastrado.\n");
            } else {
                String nomeProcurado = IO.readln("Digite o nome do aluno que deseja procurar: ");
                int indice = pesquisarAluno(nomes, totalAlunos, nomeProcurado);
                
                if (indice != -1) {
                    System.out.print("\nNome: " + nomes[indice] + " Média: " + medias[indice] + " Situação: ");
                    if (medias[indice] >= 7.0) {
                        System.out.println("Aprovado\n");
                    } else {
                        System.out.println("Reprovado\n");
                    }
                } else {
                    System.out.println("\nAluno não encontrado na lista.\n");
                }
            }
        } else if (opcao == 4) {
            System.out.println("Saindo do programa...");
        } else {
            System.out.println("\nOpção inválida. Tente novamente.\n");
        }
    }
}

int cadastrarAluno(String[] nomes, double[] medias, int totalAlunos){
    if (totalAlunos >= 20) {
        System.out.println("\nLimite de alunos atingido. Não é possível cadastrar mais alunos.\n");
        return totalAlunos;
    }
    String nome = IO.readln("Digite o nome do aluno: ");

    boolean nomeDuplicado = false;
    for (int i = 0; i < totalAlunos; i++) {
        if (nomes[i].equalsIgnoreCase(nome)) {
            nomeDuplicado = true;
        }
    }

    if (nomeDuplicado) {
        System.out.println("\nNome já cadastrado. Tente novamente.\n");
        return totalAlunos;
    } else {
        double media = Double.parseDouble(IO.readln("Digite a média do aluno (0.0 a 10.0): "));
        while (media < 0.0 || media > 10.0) {
            System.out.println("\nMédia inválida. Digite novamente.\n");
            media = Double.parseDouble(IO.readln("Digite a média do aluno (0.0 a 10.0): "));
        }
        nomes[totalAlunos] = nome;
        medias[totalAlunos] = media;
        totalAlunos++;
        IO.println("\nAluno cadastrado com sucesso!\n");
    }

    return totalAlunos;
}
void ordenarAlunos(String[] nomes, double[] medias, int totalAlunos)
{
for (int i = 0; i < totalAlunos - 1; i++) {
        for (int j = 0; j < totalAlunos - i - 1; j++) {
            if (nomes[j].compareToIgnoreCase(nomes[j + 1]) > 0) {
                String tempNome = nomes[j];
                nomes[j] = nomes[j + 1];
                nomes[j + 1] = tempNome;

                double tempMedia = medias[j];
                medias[j] = medias[j + 1];
                medias[j + 1] = tempMedia;
            }
        }
    }
}

int pesquisarAluno(String[] nomes, int totalAlunos, String nomeProcurado){
    int inicio = 0;
    int fim = totalAlunos - 1;

    while (inicio <= fim) {
        int meio = (inicio + fim) / 2;
        int comparacao = nomes[meio].compareToIgnoreCase(nomeProcurado);

        if (comparacao == 0) {
            return meio;
        } else if (comparacao < 0) {
            inicio = meio + 1;
        } else {
            fim = meio - 1;
        }
    }

    return -1;
}
void listarAlunos(String[] nomes, double[] medias, int totalAlunos){
if (totalAlunos == 0) {
        System.out.println("\nNenhum aluno cadastrado.\n");
    } else {
        System.out.println("\n=== Lista de Alunos e Notas ===\n");
        for (int i = 0; i < totalAlunos; i++) {
            System.out.print("Nome: " + nomes[i] + " Média: " + medias[i] + " Situação: ");
            if (medias[i] >= 7.0) {
                System.out.println("Aprovado\n");
            } else {
                System.out.println("Reprovado\n");
            }
        }
    }
}



