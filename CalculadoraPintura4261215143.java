import java.util.Scanner;

public class CalculadoraPintura4261215143 {
public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);

    final double ALTURA_PAREDE = 2.7; 
    final double RENDIMENTO_LITRO = 10.0; 
    final double DESCONTO_ABERTURAS = 0.10;

    System.out.println("---PaintMaster v1.0: Calculador de Reforma ---");

    System.out.println("Digite o comprimento de um dos lados do quarto (em metros): ");
    double lado = sc.nextDouble();

    double AreaUmaParede = lado * ALTURA_PAREDE;
    double areaTotalParedes = AreaUmaParede * 4;

    double areaLiquida = areaTotalParedes * (1 - DESCONTO_ABERTURAS);

    double litrosNecessarios = areaLiquida / RENDIMENTO_LITRO;
 
    System.out.println("\n--- Resumo do Orçamento ---");
    System.out.printf("Área bruta das paredes: %.2f m²\n", areaTotalParedes);
    System.out.printf("Área a ser pintada (com descontos); %.2f m²\n", areaLiquida);
    System.out.printf("Total de tinta necessária: %.2f Litros\n", litrosNecessarios);
    System.out.println("------------------------------");
    

    sc.close();
}
}