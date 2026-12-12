package ua.edu.ucu.apps.orders.mail;

/** A birthday letter. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\n\nHappy birthday! The whole flower shop wishes you a wonderful year."
                + "\nEnjoy 10% off any bouquet this week.";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
