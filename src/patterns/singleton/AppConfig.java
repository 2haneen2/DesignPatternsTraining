package patterns.singleton;

public class AppConfig {

    private static final AppConfig instance = new AppConfig();
    private AppConfig(){

    }
    public static AppConfig getInstance(){
        return instance;
    }

}
