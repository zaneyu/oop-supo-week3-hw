public class Dog extends Pet{
    public Dog(String name){
        super(name);
    }
    @Override
    public String special() throws TooTiredException{
        if(getEnergy()<1){
            throw new TooTiredException(getName()+" is too tired to fetch.");
        }
        change(1,-1,3,0);
        return getName()+" fetches the ball!";
    }
}
