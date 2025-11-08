public class NetworkModule implements AppModule {

    @Override
    public void accept(ModuleVisitor visitor) {
        visitor.visit(this);
    }

    public void connect() {
        System.out.println("Connecting to API...");
    }
}
