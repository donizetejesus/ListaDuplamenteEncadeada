import java.util.Scanner;

public class EditorTexto {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaDuplamenteEncadeada documento = new ListaDuplamenteEncadeada();
        int opcao;

        System.out.println("----------------------------------------------");
        System.out.println("📝 Simulador de Editor de Texto Simplificado");
        System.out.println("----------------------------------------------");

        do {
            System.out.println("\n--- Menu do Editor ---");
            System.out.println("1. Inserir Linha no Início");
            System.out.println("2. Inserir Linha no Fim");
            System.out.println("3. Inserir Linha em Posição Específica");
            System.out.println("4. Remover Linha Específica");
            System.out.println("5. Exibir Documento (Frente)");
            System.out.println("6. Exibir Documento (Trás para Frente)");
            System.out.println("7. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("⚠️ Opção inválida. Por favor, digite um número.");
                scanner.nextLine(); 
                opcao = 0;
            }

            try {
                switch (opcao) {
                    case 1:
                    case 2:
                        System.out.print("Digite o texto da linha: ");
                        String linha = scanner.nextLine();
                        if (opcao == 1) {
                            documento.inserirInicio(linha);
                            System.out.println("Linha inserida no início.");
                        } else {
                            documento.inserirFim(linha);
                            System.out.println(" Linha inserida no fim.");
                        }
                        break;
                        
                    case 3:
                        System.out.print("Digite o texto da linha: ");
                        String novaLinha = scanner.nextLine();
                        System.out.print("Digite a posição (índice, começando em 0): ");
                        int posInserir = scanner.nextInt();
                        scanner.nextLine();
                        if (documento.inserirPosicao(novaLinha, posInserir)) {
                            System.out.println("Linha inserida na posição " + posInserir + ".");
                        }
                        break;
                        
                    case 4:
                        System.out.print("Digite a posição da linha a ser removida (índice, começando em 0): ");
                        int posRemover = scanner.nextInt();
                        scanner.nextLine();
                        String linhaRemovida = documento.remover(posRemover);
                        if (linhaRemovida != null) {
                            System.out.println(" Linha [" + posRemover + "] removida: \"" + linhaRemovida + "\"");
                        } else {
                            System.err.println(" Erro: Posição de remoção inválida ou documento vazio.");
                        }
                        break;

                    case 5:
                        documento.exibirFrente();
                        break;

                    case 6:
                        documento.exibirTras();
                        break;

                    case 7:
                        System.out.println("\nSalvando e Saindo do Editor. Adeus!");
                        break;

                    default:
                        if(opcao != 0) {
                            System.out.println("\n Opção desconhecida. Tente novamente.");
                        }
                        break;
                }
            } catch (Exception e) {
                System.err.println("\n ERRO: Ocorreu um erro no processamento. " + e.getMessage());
                scanner.nextLine(); // Garante que o scanner não fique preso
            }

        } while (opcao != 7);

        scanner.close();
    }
}