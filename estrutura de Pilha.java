import java.util.Stack;

public class PilhaInversorPalavras {
    
    // Classe que representa a pilha personalizada
    static class Pilha {
        private Stack<Character> pilha;
        
        public Pilha() {
            this.pilha = new Stack<>();
        }
        
        public void push(char caractere) {
            pilha.push(caractere);
        }
        
        public char pop() {
            return pilha.pop();
        }
        
        public boolean isEmpty() {
            return pilha.isEmpty();
        }
        
        public int size() {
            return pilha.size();
        }
    }
    
    // Metodo para inverter as letras de cada palavra usando pilha
    public static String inverterPalavras(String texto) {
        Pilha pilha = new Pilha();
        StringBuilder resultado = new StringBuilder();
        
        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            
            // Se nao for espaco, empilha o caractere
            if (caractere != ' ') {
                pilha.push(caractere);
            } 
            // Se for espaco, desempilha tudo (inverte a palavra)
            else {
                while (!pilha.isEmpty()) {
                    resultado.append(pilha.pop());
                }
                resultado.append(' ');
            }
        }
        
        // Processa a ultima palavra (se houver)
        while (!pilha.isEmpty()) {
            resultado.append(pilha.pop());
        }
        
        return resultado.toString();
    }
    
    public static void main(String[] args) {
        // Exemplo 1
        String texto1 = "UM CIENTISTA DA COMPUTAcAO E UM TECNOLOGO EM SISTEMAS PARA INTERNET DEVEM RESOLVER OS PROBLEMAS LOGICAMENTE";
        String resultado1 = inverterPalavras(texto1);
        
        System.out.println("Texto original 1:");
        System.out.println(texto1);
        System.out.println("Texto invertido 1:");
        System.out.println(resultado1);
        System.out.println();
        
        // Exemplo 2
        String texto2 = "ESARF :ATERCES ODALERAHCAB ME AICNEIC AD OACATUPMOC E O OGOLONCET ME SAMETSIS ARAP TENRETNI OD FI ONAIOG SUPMAC SOHNIRROM OAS SO SEROHLEM SOSRUC ED OACATUPMOC OD ODATSE ED .SAIOG";
        String resultado2 = inverterPalavras(texto2);
        
        System.out.println("Texto original 2:");
        System.out.println(texto2);
        System.out.println("Texto invertido 2:");
        System.out.println(resultado2);
    }
}