package DesignPattern.Observer;

public class CurrStatsDisplay implements Display, Observer{
    public float temp;
    public float pressure;
    public float humidity;

    @Override
    public void display() {
        System.out.println("Current stats of weather :");
        System.out.println("temp : "+ temp);
        System.out.println("pressure :"+ pressure);
        System.out.println("humidity :"+ humidity);

    }


    @Override
    public void update(float temp, float pressure, float humidity) {
        this.temp = temp;
        this.pressure= pressure;
        this.humidity = humidity;

        display();
    }
}
