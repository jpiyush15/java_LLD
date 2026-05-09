package DesignPattern.Observer;
import java.util.ArrayList;
import java.util.List;
public class WeatherData implements  Subject{
    public float temp;
    public float pressure;
    public float humidity;
    public List<Observer> observer;

    public WeatherData(float temp, float pressure, float humidity){
        this.temp= temp;
        this.pressure = pressure;
        this.humidity = humidity;
        observer = new ArrayList<>();
        measurementChanged();
    }
    public void setObserver(List<Observer> observer){
        this.observer = observer;
    }
    @Override
    public void addObserver(Observer o) {
        observer.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observer.remove(o);
    }

    @Override
    public void notifyObserver() {
        for (Observer ob : observer) {
            ob.update(temp, pressure, humidity);
        }
        System.out.println("Observers Notified");
    }

    public void measurementChanged(){
        //pre computified
        System.out.println("******** Measurements Changed *********");
        notifyObserver();
    }

    public void setAttributes(float temp, float pressure, float humidity){
        this.temp = temp;
        this.pressure = pressure;
        this.humidity = humidity;
        measurementChanged();
    }
}
