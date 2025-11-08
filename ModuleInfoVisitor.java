public abstract class ModuleInfoVisitor implements ModuleVisitor {

    @Override
    public void visit(UiModule ui) {
        System.out.println("UI Module: responsible for screen rendering.");
        ui.render();
    }

    @Override
    public void visit(NetworkModule network) {
        System.out.println("Network Module: handles API communication.");
        network.connect();
    }
}
