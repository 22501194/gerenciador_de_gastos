package br.com.lili;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import br.com.lili.CotacaoService;

public class Principal {
    public static void main(String[] args) {
    	  String cotacao = CotacaoService.buscarCotacao();

    	    System.out.println(cotacao);

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        List<Gasto> listaDeGastos = new ArrayList<>();
        
        System.out.println("=== Gerenciador de Gastos da Lili ====");
        
        System.out.print("Digite a descrição do gasto: ");
        String desc = scanner.nextLine();
        
        System.out.print("Digite o valor: ");
        
        try {
            String valorTexto = scanner.next();
            double valor = Double.parseDouble(valorTexto);
            
            listaDeGastos.add(new Gasto(desc, valor));
            
            System.out.println("\n✅ Gasto registrado com sucesso!");
            System.out.println("Item: " + desc + " | Valor: R$ " + valor);
            
        } catch (Exception e) {
            System.out.println("\n❌ Erro: Digite apenas números (use ponto para centavos).");
        }
        
        scanner.close();
        System.out.println("=== Programa encerrado ===");
        

      
    }
}