package designPattern;

/*
 * 6. Adapter Pattern
 *
 * Let a class with an incompatible interface work with code that expects another interface.
 *  1. Create OldPrinter class with oldPrint().
 *  2. Create NewPrinter interface with print().
 *  3. Create Adapter class implementing NewPrinter.
 *  4. Adapter internally uses OldPrinter.
 *  5. Client calls print() on adapter.
 */
public class AdapterPattern {

    // Existing (legacy) class whose method does not match the new interface
    static class OldPrinter {
        void oldPrint(String text) {
            System.out.println("[Old Printer] " + text);
        }
    }

    // Interface the client expects
    interface NewPrinter {
        void print(String document);
    }

    // Makes OldPrinter usable wherever a NewPrinter is expected
    static class PrinterAdapter implements NewPrinter {
        private final OldPrinter oldPrinter;

        PrinterAdapter(OldPrinter oldPrinter) {
            this.oldPrinter = oldPrinter;
        }

        // Translates print() into oldPrint()
        @Override
        public void print(String document) {
            oldPrinter.oldPrint(document.toUpperCase());
        }
    }

    public static void main(String[] args) {
        // The client only knows NewPrinter, but the old printer does the work
        NewPrinter officePrinter = new PrinterAdapter(new OldPrinter());
        officePrinter.print("Monthly sales report");
        officePrinter.print("Meeting notes");
    }
}