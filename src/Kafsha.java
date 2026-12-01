public abstract class Kafsha {
    protected String emri;

    public Kafsha(String emri) {
        this.emri = emri;
    }

    public String getEmri() {
        return emri;
    }

    public abstract String tingulli();
    public abstract String levizja();
}