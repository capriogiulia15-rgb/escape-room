import java.util.Scanner;

public class EscapeRoomInformatica {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int scelta;

        System.out.println("=== BENVENUTO NELL'ESCAPE ROOM DIGITALE: ITE EDITION ===");
        System.out.println("Sei intrappolato nel server della scuola. Per uscire, devi risolvere i crash del sistema.");
        System.out.println("-------------------------------------------------------");

        // --- LIVELLO 1: DATABASE ---
        boolean livello1Superato = false;
        while (!livello1Superato) {
            System.out.println("\nLIVELLO 1: Il database dei clienti è bloccato!");
            System.out.println("Quale comando SQL useresti per estrarre tutti i dati dalla tabella 'Fatture'?");
            System.out.println("1) SELECT * FROM Fatture");
            System.out.println("2) GET ALL FROM Fatture");
            System.out.println("3) SEARCH * IN Fatture");
            System.out.println("4) EXTRACT Fatture");
            System.out.print("Inserisci il numero della risposta: ");

            if (scanner.hasNextInt()) {
                scelta = scanner.nextInt();
                if (scelta == 1) {
                    System.out.println("Esatto! La query è corretta. Caricamento livello successivo...");
                    livello1Superato = true;
                } else {
                    System.out.println("ERRORE: Sintassi SQL errata. Il database è ancora bloccato. Riprova!");
                }
            } else {
                System.out.println("Inserimento non valido. Digita un numero tra 1 e 4.");
                scanner.next(); // Pulisce l'input errato
            }
        }

        // --- LIVELLO 2: RETI DI VENDITA ---
        boolean livello2Superato = false;
        while (!livello2Superato) {
            System.out.println("\nLIVELLO 2: La rete dell'ufficio acquisti è lenta.");
            System.out.println("Quale protocollo si occupa di assegnare automaticamente gli indirizzi IP ai PC della rete aziendale?");
            System.out.println("1) HTML");
            System.out.println("2) SMTP");
            System.out.println("3) DHCP");
            System.out.println("4) FTP");
            System.out.print("Inserisci il numero della risposta: ");

            if (scanner.hasNextInt()) {
                scelta = scanner.nextInt();
                if (scelta == 3) {
                    System.out.println("Ottimo lavoro! Gli IP sono stati assegnati. Sei fuori dal server!");
                    livello2Superato = true;
                } else {
                    System.out.println("SBAGLIATO: La rete è ancora in conflitto di IP. Riprova!");
                }
            } else {
                System.out.println("Inserimento non valido. Digita un numero tra 1 e 4.");
                scanner.next();
            }
        }

        System.out.println("\n-------------------------------------------------------");
        System.out.println("CONGRATULAZIONI! Hai completato l'Escape Room e salvato i dati aziendali.");
        scanner.close();
    }
}
