package ar.edu.dai.robotmonitor.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u001c\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lar/edu/dai/robotmonitor/data/local/RobotLocalDataSource;", "", "db", "Lar/edu/dai/robotmonitor/data/local/RobotDatabase;", "(Lar/edu/dai/robotmonitor/data/local/RobotDatabase;)V", "dao", "Lar/edu/dai/robotmonitor/data/local/RobotDao;", "observe", "Lkotlinx/coroutines/flow/Flow;", "", "Lar/edu/dai/robotmonitor/data/local/RobotEntity;", "replaceFleet", "", "robots", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class RobotLocalDataSource {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.data.local.RobotDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.data.local.RobotDao dao = null;
    
    public RobotLocalDataSource(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.data.local.RobotDatabase db) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.data.local.RobotEntity>> observe() {
        return null;
    }
    
    /**
     * Reemplazo atómico: o se aplica completo o no se aplica. Lista vacía válida = flota vacía.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object replaceFleet(@org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.data.local.RobotEntity> robots, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}