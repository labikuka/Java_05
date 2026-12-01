public class Main {
    public static void main(String[] args) {
        Kafsha[] kafshet = {
                new Luani("Simba"),
                new Shqiponja("Shpendi"),
                new Peshku("Nemo"),
                new Gjarpri("Nagini"),
                new Luani("Mufasa"),
                new Delfini("Flipper")
        };

        for (Kafsha k : kafshet) {
            System.out.println(k.getEmri() + " bën " + k.tingulli() + " dhe " + k.levizja());
        }
    }
}