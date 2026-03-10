public class EmailNotifier implements Notifier {

    private String email;

    public EmailNotifier(String email) {
        this.email = email;
    }

    public void send(String message) {
        System.out.println("Enviando EMAIL a " + email + ": " + message);
    }
}