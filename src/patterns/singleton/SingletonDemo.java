package patterns.singleton;

public class SingletonDemo {
    public static void main(String[] args) {
    AppConfig firstConfig = AppConfig.getInstance();
    AppConfig secondConfig = AppConfig.getInstance();
     System.out.println(firstConfig == secondConfig);
    }
}
