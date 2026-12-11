package ar.edu.dai.robotmonitor.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0010"}, d2 = {"Lar/edu/dai/robotmonitor/data/repository/FleetRepositoryImpl;", "Lar/edu/dai/robotmonitor/domain/repository/FleetRepository;", "api", "Lar/edu/dai/robotmonitor/remote/RobotApi;", "local", "Lar/edu/dai/robotmonitor/data/local/RobotLocalDataSource;", "(Lar/edu/dai/robotmonitor/remote/RobotApi;Lar/edu/dai/robotmonitor/data/local/RobotLocalDataSource;)V", "robots", "Lkotlinx/coroutines/flow/Flow;", "", "Lar/edu/dai/robotmonitor/domain/model/Robot;", "getRobots", "()Lkotlinx/coroutines/flow/Flow;", "refresh", "Lar/edu/dai/robotmonitor/domain/model/RefreshResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class FleetRepositoryImpl implements ar.edu.dai.robotmonitor.domain.repository.FleetRepository {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.RobotApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.data.local.RobotLocalDataSource local = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot>> robots = null;
    
    public FleetRepositoryImpl(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.remote.RobotApi api, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.data.local.RobotLocalDataSource local) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot>> getRobots() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object refresh(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.domain.model.RefreshResult> $completion) {
        return null;
    }
}