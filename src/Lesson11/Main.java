package Lesson11;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PrinterService printer=new PrinterService();
        List <Invoice> invoices=new ArrayList<>();
        invoices.add(new Invoice(" Xeyal Quliyev", 120.5));
        invoices.add(new Invoice(" Lale Eliyeva", 100.5));
        invoices.add(new Invoice(" Islam Penahov", 150.5));

        List <Report> reports=new ArrayList<>();
        reports.add(new Report("Maliyye hesabati 2025"));
        reports.add(new Report("Satis analizi 2025"));
        reports.add(new Report("Data analizi 2025"));

        List <Certificate> certificates=new ArrayList<>();
        certificates.add(new Certificate("Aydan Seferli", "Data analitika"));
        certificates.add(new Certificate("Xeyal Memmedov", "IT specialist"));

        System.out.println("Invoices:");
        printer.printAll(invoices);
        System.out.println("Reports:");
        printer.printAll(reports);
        System.out.println("Certificates:");
        printer.printAll(certificates);

    }
}
