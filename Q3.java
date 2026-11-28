import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;
class Car{
    private final String manufacturer;
    private final int age;
    Car(String manufacturer,int age){
        this.manufacturer=manufacturer;
        this.age=age;
    }
    public String getManufacturer(){
        return manufacturer;
    }
    public int getAge(){
        return age;
    }
    @Override
    public String toString(){
        return manufacturer+" "+age;
    }
}
class CarComparator implements Comparator<Car>{
    @Override
    public int compare(Car a,Car b){
        int c=a.getManufacturer().compareTo(b.getManufacturer());
        if(c!=0){
            return c;
        }
        return Integer.compare(a.getAge(),b.getAge());
    }
}
public class Q3{
    public static void main(String args[]){
        ArrayList<Car> cars=new ArrayList<Car>();
        cars.add(new Car("Volvo",3));
        cars.add(new Car("Audi",7));
        cars.add(new Car("Volvo",1));
        cars.add(new Car("Audi",2));
        cars.add(new Car("BMW",5));
        Collections.sort(cars,new CarComparator());
        for(Car c:cars){
            System.out.println(c);
        }
    }
}
