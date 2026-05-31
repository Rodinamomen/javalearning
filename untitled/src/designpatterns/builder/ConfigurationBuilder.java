package designpatterns.builder;

public interface ConfigurationBuilder {
    ConfigurationBuilder setGraphicQuality(String graphicQuality);
    ConfigurationBuilder setSoundOptions(String soundOptions);
    ConfigurationBuilder setPreferences(String preferences);
}
