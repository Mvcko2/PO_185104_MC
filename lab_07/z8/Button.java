package z8;

public class Button {

    private ClickListener clickListener;

    public void setClickListener(ClickListener clickListener) {
        this.clickListener = clickListener;
    }

    public void click() {
        if (this.clickListener != null) {
            this.clickListener.onClick();
        }
    }
}