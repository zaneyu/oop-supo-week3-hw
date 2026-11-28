public class Fish extends Pet{
    public Fish(String name){
        super(name);
    }
    @Override
    public String feed(){
        if(getHunger()<=1){
            change(0,0,-1,-4);
            return getName()+" is bloated!";
        }
        return super.feed();
    }
    @Override
    public String special(){
        change(0,0,1,0);
        return getName()+" blows bubbles.";
    }
}
