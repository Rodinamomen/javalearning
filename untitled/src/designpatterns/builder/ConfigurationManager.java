package designpatterns.builder;

public class ConfigurationManager {
    private String graphicQuality;

    public String getSoundOptions() {
        return soundOptions;
    }

    public String getPreferences() {
        return preferences;
    }

    public String getGraphicQuality() {
        return graphicQuality;
    }

    private String soundOptions;
    private String preferences;
    ConfigurationManager(ConfigurationManagerBuilder builder) {
        this.graphicQuality= builder.getGraphicQuality();
        this.soundOptions= builder.getSoundOptions();
        this.preferences= builder.getPreferences();
    }
}
