public class Game{
    private final Pet pet;
    private final PetView view;
    public Game(Pet pet,PetView view){
        this.pet=pet;
        this.view=view;
    }
    public void run(){
        while(pet.isAlive()){
            view.showStatus(pet);
            try{
                String msg;
                switch(view.ask("feed/play/sleep/special/quit > ").toLowerCase()){
                    case "feed":
                        msg=pet.feed();
                        break;
                    case "play":
                        msg=pet.play();
                        break;
                    case "sleep":
                        msg=pet.sleep();
                        break;
                    case "special":
                        msg=pet.special();
                        break;
                    case "quit":
                        return;
                    default:
                        view.showMessage("Unknown command");
                        continue;
                }
                pet.tick();
                view.showMessage(msg);
            }catch(TooTiredException e){
                view.showMessage(e.getMessage()+" Try sleep.");
            }catch(PetException e){
                view.showMessage(e.getMessage());
            }
        }
        view.showMessage(pet.getName()+" has died.");
    }
    public static Pet createPet(PetView view){
        while(true){
            String type=view.ask("Pet type (dog/fish/ninja) > ");
            if(type.equals("quit")){
                return null;
            }
            try{
                return Pet.create(type,view.ask("Name > "));
            }catch(PetException e){
                view.showMessage(e.getMessage());
            }
        }
    }
    public static void main(String args[]){
        PetView view=new TextView();
        Pet pet=createPet(view);
        if(pet!=null){
            new Game(pet,view).run();
        }
    }
}
