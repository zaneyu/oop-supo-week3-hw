public class Ninja extends Pet{
    public Ninja(String name){
        super(name);
    }
    @Override
    public String special() throws TooTiredException{
        if(getEnergy()<3){
            throw new TooTiredException(getName()+" is too tired to train.");
        }
        change(1,-3,2,0);
        return getName()+" trains in the shadows.";
    }
}
