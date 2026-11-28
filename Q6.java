// Q6: Builder pattern, minimal version.
// One required field (size), two optional fields with defaults.
public class Q6 {
    static final class Pizza {
        private final int size;
        private final boolean cheese;
        private final String topping;

        private Pizza(Builder b) {
            size = b.size;
            cheese = b.cheese;
            topping = b.topping;
        }

        public String toString() {
            return size + "\" pizza, cheese=" + cheese + ", topping=" + topping;
        }

        static final class Builder {
            private final int size;
            private boolean cheese = false;
            private String topping = "none";

            Builder(int size) { this.size = size; }
            Builder cheese() { cheese = true; return this; }
            Builder topping(String t) { topping = t; return this; }
            Pizza build() { return new Pizza(this); }
        }
    }

    public static void main(String[] args) {
        Pizza plain = new Pizza.Builder(10).build();
        Pizza full = new Pizza.Builder(12).cheese().topping("ham").build();
        System.out.println(plain); // 10" pizza, cheese=false, topping=none
        System.out.println(full);  // 12" pizza, cheese=true, topping=ham
    }
}
