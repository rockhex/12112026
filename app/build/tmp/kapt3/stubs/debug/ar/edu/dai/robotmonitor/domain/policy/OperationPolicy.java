package ar.edu.dai.robotmonitor.domain.policy;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lar/edu/dai/robotmonitor/domain/policy/OperationPolicy;", "", "()V", "MAX_TELEMETRY_AGE_MS", "", "MIN_BATTERY_TO_OPERATE", "", "check", "Lar/edu/dai/robotmonitor/domain/policy/OperationDenial;", "robot", "Lar/edu/dai/robotmonitor/domain/model/Robot;", "nowMs", "requestInProgress", "", "app_debug"})
public final class OperationPolicy {
    public static final int MIN_BATTERY_TO_OPERATE = 20;
    public static final long MAX_TELEMETRY_AGE_MS = 30000L;
    @org.jetbrains.annotations.NotNull()
    public static final ar.edu.dai.robotmonitor.domain.policy.OperationPolicy INSTANCE = null;
    
    private OperationPolicy() {
        super();
    }
    
    /**
     * null = permitido. Devuelve el primer motivo que falla, en este orden de prioridad.
     */
    @org.jetbrains.annotations.Nullable()
    public final ar.edu.dai.robotmonitor.domain.policy.OperationDenial check(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.model.Robot robot, long nowMs, boolean requestInProgress) {
        return null;
    }
}