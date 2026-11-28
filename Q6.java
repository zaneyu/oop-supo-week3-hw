import java.util.Locale;
class Pizza{
    private final int size;
    private final boolean cheese;
    private final String topping;
    private Pizza(Builder b){
        this.size=b.size;
        this.cheese=b.cheese;
        this.topping=b.topping;
    }
    @Override
    public String toString(){
        return size+" inch, cheese="+cheese+", topping="+topping;
    }
    static class Builder{
        private final int size;
        private boolean cheese=false;
        private String topping="none";
        Builder(int size){
            this.size=size;
        }
        public Builder cheese(){
            cheese=true;
            return this;
        }
        public Builder topping(String topping){
            this.topping=topping;
            return this;
        }
        public Pizza build(){
            return new Pizza(this);
        }
    }
}
public class Q6{
    public static void main(String args[]){
        Pizza cheeseOnly=new Pizza.Builder(12).cheese().build();
        Pizza toppingOnly=new Pizza.Builder(12).topping("ham").build();
        Pizza full=new Pizza.Builder(14).cheese().topping("mushroom").build();
        System.out.println(cheeseOnly);
        System.out.println(toppingOnly);
        System.out.println(full);
        Locale locale=new Locale.Builder().setLanguage("en").setRegion("GB").build();
        System.out.println(locale.getDisplayName());
    }
}
