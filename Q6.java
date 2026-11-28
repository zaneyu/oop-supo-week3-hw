import java.net.URI;
import java.net.http.HttpRequest;
import java.time.Duration;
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
        Pizza plain=new Pizza.Builder(10).build();
        Pizza cheeseOnly=new Pizza.Builder(12).cheese().build();
        Pizza toppingOnly=new Pizza.Builder(12).topping("ham").build();
        Pizza full=new Pizza.Builder(14).cheese().topping("mushroom").build();
        System.out.println(plain);
        System.out.println(cheeseOnly);
        System.out.println(toppingOnly);
        System.out.println(full);
        String[] order={"cheese","pepperoni"};
        Pizza.Builder b=new Pizza.Builder(12);
        for(String item:order){
            if(item.equals("cheese")){
                b.cheese();
            }
            else{
                b.topping(item);
            }
        }
        System.out.println("From customer order: "+b.build());
        HttpRequest request=HttpRequest.newBuilder()
            .uri(URI.create("https://www.cam.ac.uk"))
            .header("Accept","text/html")
            .timeout(Duration.ofSeconds(5))
            .GET()
            .build();
        System.out.println("Java HttpRequest: "+request.method()+" "+request.uri()+" "+request.headers().map());
        Locale locale=new Locale.Builder().setLanguage("en").setRegion("GB").build();
        System.out.println("Java Locale: "+locale.getDisplayName());
        ProcessBuilder pb=new ProcessBuilder("java","-version").redirectErrorStream(true);
        System.out.println("Java ProcessBuilder: "+pb.command());
    }
}
