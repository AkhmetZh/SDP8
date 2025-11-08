public interface ModuleVisitor {
    void visit(UiModule ui);

    void visit(NetworkModule network);

    void visit(SensorModule sensor);
}
