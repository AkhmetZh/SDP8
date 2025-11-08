public class UiModule implements AppModule {

    @Override
    public void accept(ModuleVisitor visitor) {
        visitor.visit(this);
    }

    public void render() {
        System.out.println("Rendering UI screens...");
    }
}
