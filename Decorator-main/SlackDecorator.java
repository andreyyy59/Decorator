public class SlackDecorator extends BaseDecorator {

    private String user;

    public SlackDecorator(Notifier notifier, String user) {
        super(notifier);
        this.user = user;
    }

    public void send(String message) {
        super.send(message);
        System.out.println("Enviando SLACK a " + user + ": " + message);
    }
}