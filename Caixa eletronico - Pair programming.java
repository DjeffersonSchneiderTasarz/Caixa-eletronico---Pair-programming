import java.util.Scanner;

public class CaixaEletronico {

public static void main(String[] args) {
       
       Scanner scanner = new Scanner(System.in);
       
       for (int i = 1; i <= 3; i++) {
           System.out.println("Digite sua senha:");
           int senha = scanner.nextInt();
           
           if (senha != 123) {
               System.out.println("Senha invalida");
               
           if (i >= 3) {
               System.out.println("Você atingiu o limite de tentativas.");
               break;
               
               }
           } else {
               int opcao = 0;
               double saldo = 0;
               
               
               while (opcao != 4) {
                   
                   System.out.println("Digite 1 para consultar o saldo.");
                   System.out.println("Digite 2 para depositar dinheiro.");
                   System.out.println("Digite 3 para sacar dinheiro.");
                   System.out.println("Digite 4 para sair.");
                       opcao = scanner.nextInt();
                           scanner.nextLine();
                   
                       if (opcao == 1) {
                           consultarSaldo(saldo);
                           
                       } else if (opcao == 2) {
                           saldo = depositarDinheiro(saldo,scanner);
                           
                       } else if (opcao == 3) {
                           saldo = sacarSaldo(saldo,scanner);    
                               
                       } else if (opcao == 4) {
                           System.out.println("Finalizado.");
                           break;
                           
                       } else {
                           System.out.println("Escolha uma das opções abaixo");
                           
                       }
                       System.out.println();
               }
               
           }
               
       }

       scanner.close();
   }

public static void consultarSaldo(double saldo) {
   
   System.out.printf("Seu saldo é de: R$%.2f", saldo);
   
}

public static double depositarDinheiro(double saldo, Scanner scanner) {
   
   System.out.println("Quanto deseja depositar");
   double depositar = scanner.nextDouble();
   
   if (depositar <= 0) {
       System.out.println("Erro ao depositar");
       
   } else {
       System.out.printf("Você depositou: R$%.2f\n", depositar);
       saldo = saldo + depositar;
       
   }
   return saldo;
   
}

public static double sacarSaldo(double saldo, Scanner scanner) {
   
   System.out.println("Quanto deseja sacar");
   double saque = scanner.nextDouble();        
   
   if ((saque == 0) || (saque <= 0)) {
       System.out.println("Erro ao sacar");
       
   } else if (saque > saldo) {
       System.out.println("Você nao pode sacar mais que o saldo");
       
       
   } else if (saque > 500) {
       System.out.println("Erro, limite diário de R$ 500");
   
   } else {
       saldo = saldo - saque;
       System.out.printf("Você sacou R$%.2f", saque);
       
   }
   
   return saldo;
   }

}