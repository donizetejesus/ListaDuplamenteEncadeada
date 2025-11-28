// Classe que representa cada Linha (Nó) no documento
class No {
    String linha; // O dado: a linha de texto
    No anterior; // Referência para o nó anterior
    No proximo;  // Referência para o nó próximo

    public No(String linha) {
        this.linha = linha;
        this.anterior = null;
        this.proximo = null;
    }
}

// Implementação da Lista Duplamente Encadeada
class ListaDuplamenteEncadeada {
    private No cabeca; // Início da lista (primeira linha)
    private No cauda;  // Fim da lista (última linha)
    private int tamanho;

    public ListaDuplamenteEncadeada() {
        this.cabeca = null;
        this.cauda = null;
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return cabeca == null;
    }
    
    // --- Operações de Inserção ---
    
    // 1. inserirInicio() 
    public void inserirInicio(String linha) {
        No novoNo = new No(linha);
        if (estaVazia()) {
            cabeca = novoNo;
            cauda = novoNo;
        } else {
            novoNo.proximo = cabeca;
            cabeca.anterior = novoNo;
            cabeca = novoNo;
        }
        tamanho++;
    }

    // 2. inserirFim() 
    public void inserirFim(String linha) {
        No novoNo = new No(linha);
        if (estaVazia()) {
            cabeca = novoNo;
            cauda = novoNo;
        } else {
            novoNo.anterior = cauda;
            cauda.proximo = novoNo;
            cauda = novoNo;
        }
        tamanho++;
    }

    // 3. inserirPosicao() 
    public boolean inserirPosicao(String linha, int posicao) {
        if (posicao < 0 || posicao > tamanho) {
            System.err.println("Posição inválida.");
            return false;
        }
        if (posicao == 0) {
            inserirInicio(linha);
        } else if (posicao == tamanho) {
            inserirFim(linha);
        } else {
            No novoNo = new No(linha);
            No atual = cabeca;
            
            // Navega até a posição anterior à desejada
            for (int i = 0; i < posicao - 1; i++) {
                atual = atual.proximo;
            }
            
            novoNo.proximo = atual.proximo;
            novoNo.anterior = atual;
            atual.proximo.anterior = novoNo;
            atual.proximo = novoNo;
            tamanho++;
        }
        return true;
    }
    
    // --- Operação de Remoção ---

    // 4. remover() (Remoção por Posição, para remover uma linha específica [cite: 56, 59])
    public String remover(int posicao) {
        if (estaVazia() || posicao < 0 || posicao >= tamanho) {
            return null;
        }
        
        String linhaRemovida;
        
        if (posicao == 0) { // Remover do Início
            linhaRemovida = cabeca.linha;
            cabeca = cabeca.proximo;
            if (cabeca != null) {
                cabeca.anterior = null;
            } else {
                cauda = null; // A lista ficou vazia
            }
        } else if (posicao == tamanho - 1) { // Remover do Fim
            linhaRemovida = cauda.linha;
            cauda = cauda.anterior;
            cauda.proximo = null;
        } else { // Remover do Meio
            No atual = cabeca;
            for (int i = 0; i < posicao; i++) {
                atual = atual.proximo;
            }
            linhaRemovida = atual.linha;
            atual.anterior.proximo = atual.proximo;
            atual.proximo.anterior = atual.anterior;
        }
        
        tamanho--;
        return linhaRemovida;
    }
    
    // --- Operações de Exibição e Navegação ---

    // 5. exibirFrente() - Exibir todo o conteúdo do documento [cite: 57, 59]
    public void exibirFrente() {
        if (estaVazia()) {
            System.out.println("O documento está vazio.");
            return;
        }
        No atual = cabeca;
        int numLinha = 1;
        System.out.println("\n--- Conteúdo do Documento (Frente) ---");
        while (atual != null) {
            System.out.printf("[%d] %s\n", numLinha++, atual.linha);
            atual = atual.proximo;
        }
        System.out.println("------------------------------------");
    }

    // 6. exibirTras() - Exibir o documento de trás para frente [cite: 58, 59]
    public void exibirTras() {
        if (estaVazia()) {
            System.out.println("O documento está vazio.");
            return;
        }
        No atual = cauda;
        int numLinha = tamanho;
        System.out.println("\n--- Conteúdo do Documento (Trás para Frente) ---");
        while (atual != null) {
            System.out.printf("[%d] %s\n", numLinha--, atual.linha);
            atual = atual.anterior;
        }
        System.out.println("----------------------------------------------");
    }
    
    // Método auxiliar para navegação
    public void navegar(int direcao) {
        if (estaVazia()) {
            System.out.println("O documento está vazio.");
            return;
        }
        // Uma forma simples de simular navegação sem um ponteiro 'atual' global
        if (direcao == 1) {
            System.out.println("Navegando para frente... (Use a exibição para ver as linhas)");
        } else if (direcao == -1) {
            System.out.println("Navegando para trás... (Use a exibição de trás para frente para ver as linhas)");
        }
    }
}