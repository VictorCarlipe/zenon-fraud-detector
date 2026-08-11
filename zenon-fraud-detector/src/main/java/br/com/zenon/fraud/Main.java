package br.com.zenon.fraud;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /*
        Transaction t1 = new Transaction(1,
                eType.PAYMENT,
                new BigDecimal("9839.64"),
                new TransactionCustomer("C1231006815", new BigDecimal("170136.0"),  new BigDecimal("0.0")),
                 new TransactionCustomer("M1979787155", new BigDecimal("160296.36"),  new BigDecimal("0.0")),
                false,
                false);

        Transaction t2 = new Transaction(743,
                eType.CASH_OUT,
                new BigDecimal("850002.52"),
                new TransactionCustomer("C1280323807", new BigDecimal("850002.52"),  new BigDecimal("6510099.11")),
                new TransactionCustomer("C873221189", new BigDecimal("0.0"),  new BigDecimal("7360101.63")),
                true,
                false);

        System.out.println(t1);
        System.out.println(t2);
         */

        List<Transaction> lista;
        List<Transaction> resultado;

        TransactionIngestor ti = new TransactionIngestor();
        lista = ti.read("src/data/PS_20174392719_1491204439457_log.csv", 100000);

        FraudAnalyzer detective = new FraudAnalyzer(lista);

        TransactionListRepository eTraList = new TransactionListRepository(lista);
        TransactionMapRepository eTraMap = new TransactionMapRepository(lista);

        boolean response;
        Scanner sc = new Scanner(System.in);
        String var;
        long metric;

        do {

            System.out.print("Digite o nome do cliente de origem:");
            var = sc.nextLine();

            try{
                metric = System.nanoTime();
                Optional<Transaction> search = eTraList.getTransactionByName(var);
                //System.out.println(search);
                System.out.println("Demorou " + (System.nanoTime() - metric) / 1_000_000.0+ "ms para achar a transação usando Lista(Stream) \n");
            }catch (Exception e){
                System.out.println("Nenhuma transação encontrada partindo do cliente '" + var + "' \n");
            }

            System.out.println("Deseja realizar uma nova busca? (Y/N)");
            response = sc.nextLine().equalsIgnoreCase("Y");

            System.out.println();

        } while (response);

        do {

            System.out.print("Digite o nome do cliente de origem:");
            var = sc.nextLine();

            try{
                metric = System.nanoTime();
                Optional<Transaction> search = eTraMap.findByOriginName(var);
                //System.out.println(search);
                System.out.println("Demorou " + (System.nanoTime() - metric) / 1_000_000.0+ "ms para achar a transação usando Map \n");
            }catch (Exception e){
                System.out.println("Nenhuma transação encontrada partindo do cliente '" + var + "' \n");
            }

            System.out.println("Deseja realizar uma nova busca? (Y/N)");
            response = sc.nextLine().equalsIgnoreCase("Y");

            System.out.println();

        } while (response);

        /*

        System.out.println("1. Total de Fraudes:" + detective.ManyFraud());

        resultado = detective.TopFraud(3);

        System.out.println("2. Top 3 Fraudes de Maior Valor:");
        resultado.forEach(r -> System.out.println(r.amount().toPlainString()));

        resultado = detective.TopFraud(5);

        System.out.println("3. Clientes Suspeitos:");
        resultado.forEach(r -> {
            System.out.println(r.oldTC().name());
        });

        System.out.println("4. Prejuízo Total:" + detective.TotalFraud());

        System.out.println("5. Fraudes por Tipo:");
        detective.FraudPerTransaction().forEach((tipo, quant) -> System.out.println("-" + tipo + ": " + quant));
        */

    }
}