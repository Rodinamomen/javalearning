public class TV {
    int channel = 1;
    int volume = 0;
    boolean on = false;
    public void setChannel(int channel) {
        if(on && channel >=1 && channel <= 10){
            this.channel = channel;
        }
    }
    public void setVolume(int volume) {
        if(on && volume >=0 && volume <= 24){
            this.volume = volume;
        }
    }
    public void turnOn(){
        on = true;
    }
    public void turnOff(){
        on = false;
    }
    public void channelUp(){
        if(on && channel <10)
            channel++;
    }
    public void channelDown(){
        if(on && channel > 1)
            channel--;
    }
    public void volumeUp(){
        if(on && volume < 24)
            volume++;
    }
    public void volumeDown(){
        if(on && volume > 0)
            volume--;
    }
}
