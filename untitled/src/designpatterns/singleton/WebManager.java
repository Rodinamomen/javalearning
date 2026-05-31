package designpatterns.singleton;

public class WebManager {
    private static WebManager instance;

    public void setOptions(String options) {
        this.options = options;
    }

    public String getOptions() {
        return options;
    }

    String options;

    private WebManager(){}
    public static WebManager getInstance(){
        if(instance == null){
            synchronized (WebManager.class){
                if(instance == null){
                    instance = new WebManager();
                }
            }
        }
        return instance;
    }
}
