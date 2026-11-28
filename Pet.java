public abstract class Pet{
    private final String name;
    private int hunger=3;
    private int energy=7;
    private int happiness=6;
    private int health=10;
    public Pet(String name){
        this.name=name;
    }
    public static Pet create(String type,String name) throws PetException{
        if(name.isEmpty()){
            throw new PetException("A pet needs a name.");
        }
        switch(type.toLowerCase()){
            case "fish":
                return new Fish(name);
            case "ninja":
                return new Ninja(name);
            case "dog":
                return new Dog(name);
            default:
                throw new PetException("Unknown pet type: "+type);
        }
    }
    public String feed(){
        if(hunger==0){
            change(0,0,-1,-2);
            return name+" ate too much and feels sick!";
        }
        change(-3,0,0,0);
        return name+" munches happily.";
    }
    public String play() throws TooTiredException{
        if(energy<2){
            throw new TooTiredException(name+" is too tired to play.");
        }
        change(2,-2,2,0);
        return name+" had fun!";
    }
    public String sleep() throws PetException{
        if(energy==10){
            throw new PetException(name+" isn't tired.");
        }
        change(1,10,0,0);
        return name+" slept well.";
    }
    public void tick(){
        change(1,0,-1,0);
        if(hunger==10){
            change(0,0,-1,-2);
        }
        if(happiness==0){
            change(0,0,0,-1);
        }
    }
    protected void change(int dHunger,int dEnergy,int dHappy,int dHealth){
        hunger=clamp(hunger+dHunger);
        energy=clamp(energy+dEnergy);
        happiness=clamp(happiness+dHappy);
        health=clamp(health+dHealth);
    }
    private static int clamp(int v){
        return Math.max(0,Math.min(10,v));
    }
    public boolean isAlive(){
        return health>0;
    }
    public String mood(){
        if(health<=3){
            return "sick";
        }
        if(hunger>=8){
            return "hungry";
        }
        if(energy<=2){
            return "tired";
        }
        if(happiness<=3){
            return "bored";
        }
        return "happy";
    }
    public String getName(){
        return name;
    }
    public int getHunger(){
        return hunger;
    }
    public int getEnergy(){
        return energy;
    }
    public int getHappiness(){
        return happiness;
    }
    public int getHealth(){
        return health;
    }
    public abstract String special() throws PetException;
    @Override
    public String toString(){
        return String.format("%s the %s [%s]  hunger=%d energy=%d happy=%d health=%d",name,getClass().getSimpleName(),mood(),hunger,energy,happiness,health);
    }
}
