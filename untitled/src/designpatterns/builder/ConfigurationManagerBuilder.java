package designpatterns.builder;

public class ConfigurationManagerBuilder implements ConfigurationBuilder{
    private String graphicQuality;
    private String soundOptions;
    private String preferences;

    public String getGraphicQuality() {
        return graphicQuality;
    }

    public String getSoundOptions() {
        return soundOptions;
    }

    public String getPreferences() {
        return preferences;
    }

    @Override
    public ConfigurationManagerBuilder setGraphicQuality(String graphicQuality) {
        this.graphicQuality = graphicQuality;
        return this;
    }

    @Override
    public ConfigurationManagerBuilder setSoundOptions(String soundOptions) {
        this.soundOptions = soundOptions;
        return this;
    }

    @Override
    public ConfigurationManagerBuilder setPreferences(String preferences) {
        this.preferences = preferences;
        return this;
    }
    public ConfigurationManager build(){
        return new ConfigurationManager(this);
    }
}
