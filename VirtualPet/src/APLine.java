public class APLine {
    private int a;
    private int b;
    private int c;

    public APLine(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String isOnLine(int x, int y) {
        if (a*x + b*y + c == 0) {
            return "(" + x + "," + y + ") is on the line";
        } else {
            return "(" + x + "," + y + ") is not on the line";
        }
    }
}
