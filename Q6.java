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
        Pizza plain=new Pizza.Builder(10).build();
        Pizza full=new Pizza.Builder(12).cheese().topping("ham").build();
        System.out.println(plain);
        System.out.println(full);
    }
}
