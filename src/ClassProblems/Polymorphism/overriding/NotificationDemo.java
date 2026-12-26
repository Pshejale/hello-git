class Notification {

    void send(String recipient, String subject) {
        System.out.println("Sending notification");
    }
}

class EmailNotification extends Notification {

    @Override
    void send(String recipient, String subject) {
        System.out.println("Sending email to: "
                + recipient + " Subject : " + subject);
    }
}

class WhatsAppNotification extends Notification {

    @Override
    void send(String recipient, String subject) {
        System.out.println("Sending WhatsApp to: "
                + recipient + " Subject : " + subject);
    }
}

class SMSNotification extends Notification {

    @Override
    void send(String recipient, String subject) {
        System.out.println("Sending SMSNotification to: "
                + recipient + " Subject : " + subject);
    }
}

public class NotificationDemo {

    public static void main(String[] args) {

        Notification email = new EmailNotification();
        Notification whatsapp = new WhatsAppNotification();
        Notification sms = new SMSNotification();

        String subject = "Your order is out for delivery";

        email.send("krishna@gmail.com", subject);
        whatsapp.send("Hi....", subject);
        sms.send("91 9013344467", subject);
    }
}