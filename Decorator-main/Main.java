public class Main {

    public static void main(String[] args) {

        // Email solamente
        Notifier email = new EmailNotifier("andrey@email.com");
        email.send("Hola mundo");

        System.out.println("---------------");

        // Email + SMS
        Notifier emailSMS =
            new SMSDecorator(
                new EmailNotifier("andrey@email.com"),
                "3001234567"
            );

        emailSMS.send("Mensaje importante");

        System.out.println("---------------");

        // Email + Slack + SMS
        Notifier full =
            new SMSDecorator(
                new SlackDecorator(
                    new EmailNotifier("andrey@email.com"),
                    "@andrey"
                ),
                "3001234567"
            );

        full.send("Alerta del sistema");
    }
}