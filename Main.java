public class Main {
    public static void main(String[] args) {
        AppModule ui = new UiModule();
        AppModule network = new NetworkModule();
        ModuleVisitor info = new ModuleInfoVisitor() {
            @Override
            public void visit(SensorModule sensor) {

            }
        };

        ui.accept(info);
        network.accept(info);
    }
}
