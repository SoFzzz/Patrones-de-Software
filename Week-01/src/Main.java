public class Main {

    public static void main(String[] args) {
        PrinterManager.getInstance().addToQueue("Documento1.pdf");
        String next = PrinterManager.getInstance().printNext();
        System.out.println("Imprimiendo: " + next);
    }

}

