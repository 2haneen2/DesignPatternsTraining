package patterns.factorymethod;

public class FactoryMethodDemo {

    public static void main(String[] args) {

        NotificationCreator creator =
                new EmailNotificationCreator();

        creator.notifyUser();

        creator = new SmsNotificationCreator();

        creator.notifyUser();
    }
}