public class TextDocument implements ReadWrite {

    private String content = "";

    @Override
    public String read() {
        return this.content;
    }

    @Override
    public void write(String content) {
        this.content = content;
    }
}