import java.util.Scanner;

class Main {
     static void main() {
/*
        1. Ввод суммы;
        2. Выбор варианта доллар/евро
        3. Посчитать итоговое значение (сумма * курс доллара/евро)
        4. Сохранить где-то в приложении курс доллара и евро
*/
          double value = start();

     }

     static double start(){
          System.out.println("Введите вашу сумму в рублях: ");
          Scanner scanner = new Scanner(System.in);
          int value = scanner.nextInt();

          System.out.println("Выберете нужную валюту: ");
          System.out.println("1. USD");
          System.out.println("2. EUR");
          byte choiceType = scanner.nextByte();
          double result = convertCurrency(value, choiceType);
          double multiplied = result * 100;
          double truncated = Math.floor(multiplied);
          double finalResult = truncated / 100;
          System.out.println("По текущему курсу сумма валюты составит: " + finalResult);
          return finalResult;
     }

     static double convertCurrency(int valueSum, byte choiceType){
          double rubToUsd = 0.012;
          double rubToEur = 0.011;
          switch (choiceType) {
               case 1:
                    return valueSum * rubToUsd;
               case 2:
                    return valueSum * rubToEur;
               default:
                    return 0;
          }
     }
}
