package Questao4;

/**
 * Demonstração das funcionalidades da cadeia de validadores.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        CircuitBreaker cb = new CircuitBreaker(3);
        ChainController chain = new ChainController(cb);

        chain.add(new SchemaValidator(1000));
        chain.add(new CertificadoValidator(1000));
        chain.add(new RegrasFiscaisValidator(1000)); // 3
        chain.add(new DatabaseValidator(2000)); // 4 (rollbackable)
        chain.add(new SefazServiceValidator(3000)); // 5

        Document doc1 = new Document("<xml>ok</xml>", "1001", 1000.0);
        System.out.println("=== Execução 1 ===");
        System.out.println(chain.execute(doc1).message);
        System.out.println("Doc1: " + doc1);

        Document doc2 = new Document("<xml>ok</xml>", "1002", 500.0);
        System.out.println("\n=== Execução 2 ===");
        System.out.println(chain.execute(doc2).message);
        System.out.println("Doc2: " + doc2);

        Document doc2dup = new Document("<xml>ok</xml>", "1002", 500.0);
        System.out.println("\n=== Execução 3 (duplicado) ===");
        System.out.println(chain.execute(doc2dup).message);
        System.out.println("Doc2dup: " + doc2dup);

        Document doc3 = new Document("<xml>ok</xml>", "1005", 200.0);
        System.out.println("\n=== Execução 4 (SEFAZ falha -> rollback) ===");
        System.out.println(chain.execute(doc3).message);
        System.out.println("Doc3: " + doc3);

        Document bad1 = new Document("<bad>", "2001", 100.0);
        Document bad2 = new Document("<bad>", "2002", 100.0);
        Document bad3 = new Document("<bad>", "2003", 100.0);
        System.out.println("\n=== Execução 5,6,7 (provocar falhas) ===");
        System.out.println(chain.execute(bad1).message);
        System.out.println(chain.execute(bad2).message);
        System.out.println(chain.execute(bad3).message);

        Document afterCb = new Document("<xml>ok</xml>", "3001", 100.0);
        System.out.println("\n=== Execução 8 (após CB aberto) ===");
        System.out.println(chain.execute(afterCb).message);
    }
}
