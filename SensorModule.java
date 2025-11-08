public class SensorModule implements AppModule {

    private final boolean usesGPS;
    private final boolean usesAccelerometer;

    public SensorModule(boolean usesGPS, boolean usesAccelerometer) {
        this.usesGPS = usesGPS;
        this.usesAccelerometer = usesAccelerometer;
    }

    public boolean usesGPS() {
        return usesGPS;
    }

    public boolean usesAccelerometer() {
        return usesAccelerometer;
    }

    @Override
    public void accept(ModuleVisitor visitor) {
        visitor.visit(this);
    }
}
