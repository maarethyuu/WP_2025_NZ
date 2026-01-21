public class Main {
    public static void main(String[] args) {
        Model model = new Model();
        View view = new View();
        new Controller(model, view);

        view.setLocation(100, 100);

        SecondaryDisplay secondaryDisplay = new SecondaryDisplay();
        view.addDisplayObserver(secondaryDisplay);
    }
}