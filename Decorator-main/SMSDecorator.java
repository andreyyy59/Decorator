public class SMSDecorator extends BaseDecorator {

    private String phone;

    public SMSDecorator(Notifier notifier, String phone) {
        super(notifier);
        this.phone = phone;
    }

    public void send(String message) {
        super.send(message);
        System.out.println("Enviando SMS a " + phone + ": " + message);
    }
}