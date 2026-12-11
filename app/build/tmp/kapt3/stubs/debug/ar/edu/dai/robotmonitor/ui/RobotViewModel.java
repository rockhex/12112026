package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u00014B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\'\u001a\u00020%2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020#H\u0002J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000fJ\u000e\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0017J\u0006\u0010/\u001a\u00020,J\u0006\u00100\u001a\u00020,J\u000e\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\u0017J\b\u00103\u001a\u00020,H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R \u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001b0\u001a0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0015\u00a8\u00065"}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotViewModel;", "Landroidx/lifecycle/ViewModel;", "fleet", "Lar/edu/dai/robotmonitor/domain/repository/FleetRepository;", "operations", "Lar/edu/dai/robotmonitor/domain/repository/OperationRepository;", "operators", "Lar/edu/dai/robotmonitor/domain/repository/OperatorRepository;", "clock", "Lar/edu/dai/robotmonitor/domain/Clock;", "(Lar/edu/dai/robotmonitor/domain/repository/FleetRepository;Lar/edu/dai/robotmonitor/domain/repository/OperationRepository;Lar/edu/dai/robotmonitor/domain/repository/OperatorRepository;Lar/edu/dai/robotmonitor/domain/Clock;)V", "_operatorState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lar/edu/dai/robotmonitor/ui/OperatorUiState;", "filter", "Lar/edu/dai/robotmonitor/ui/RobotFilter;", "operatorJob", "Lkotlinx/coroutines/Job;", "operatorState", "Lkotlinx/coroutines/flow/StateFlow;", "getOperatorState", "()Lkotlinx/coroutines/flow/StateFlow;", "query", "", "refreshJob", "requests", "", "Lar/edu/dai/robotmonitor/ui/RequestState;", "robots", "", "Lar/edu/dai/robotmonitor/domain/model/Robot;", "sync", "Lar/edu/dai/robotmonitor/ui/SyncState;", "ticker", "Lkotlinx/coroutines/flow/Flow;", "", "uiState", "Lar/edu/dai/robotmonitor/ui/RobotUiState;", "getUiState", "buildState", "s", "Lar/edu/dai/robotmonitor/ui/RobotViewModel$Snapshot;", "now", "onFilterChange", "", "value", "onQueryChange", "onQueryOperator", "onRefresh", "onRequestOperation", "robotId", "refresh", "Snapshot", "app_debug"})
public final class RobotViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.repository.FleetRepository fleet = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.repository.OperationRepository operations = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.repository.OperatorRepository operators = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.Clock clock = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<ar.edu.dai.robotmonitor.ui.RobotFilter> filter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> query = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<ar.edu.dai.robotmonitor.ui.SyncState> sync = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, ar.edu.dai.robotmonitor.ui.RequestState>> requests = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot>> robots = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> ticker = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.ui.RobotUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<ar.edu.dai.robotmonitor.ui.OperatorUiState> _operatorState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.ui.OperatorUiState> operatorState = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job refreshJob;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job operatorJob;
    
    public RobotViewModel(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.repository.FleetRepository fleet, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.repository.OperationRepository operations, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.repository.OperatorRepository operators, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.Clock clock) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.ui.RobotUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<ar.edu.dai.robotmonitor.ui.OperatorUiState> getOperatorState() {
        return null;
    }
    
    public final void onRefresh() {
    }
    
    public final void onFilterChange(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotFilter value) {
    }
    
    public final void onQueryChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onRequestOperation(@org.jetbrains.annotations.NotNull()
    java.lang.String robotId) {
    }
    
    public final void onQueryOperator() {
    }
    
    private final void refresh() {
    }
    
    private final ar.edu.dai.robotmonitor.ui.RobotUiState buildState(ar.edu.dai.robotmonitor.ui.RobotViewModel.Snapshot s, long now) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BA\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\u0002\u0010\u000eJ\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\nH\u00c6\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\fH\u00c6\u0003JO\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\fH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006%"}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotViewModel$Snapshot;", "", "robots", "", "Lar/edu/dai/robotmonitor/domain/model/Robot;", "filter", "Lar/edu/dai/robotmonitor/ui/RobotFilter;", "query", "", "sync", "Lar/edu/dai/robotmonitor/ui/SyncState;", "requests", "", "Lar/edu/dai/robotmonitor/ui/RequestState;", "(Ljava/util/List;Lar/edu/dai/robotmonitor/ui/RobotFilter;Ljava/lang/String;Lar/edu/dai/robotmonitor/ui/SyncState;Ljava/util/Map;)V", "getFilter", "()Lar/edu/dai/robotmonitor/ui/RobotFilter;", "getQuery", "()Ljava/lang/String;", "getRequests", "()Ljava/util/Map;", "getRobots", "()Ljava/util/List;", "getSync", "()Lar/edu/dai/robotmonitor/ui/SyncState;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    static final class Snapshot {
        @org.jetbrains.annotations.Nullable()
        private final java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot> robots = null;
        @org.jetbrains.annotations.NotNull()
        private final ar.edu.dai.robotmonitor.ui.RobotFilter filter = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String query = null;
        @org.jetbrains.annotations.NotNull()
        private final ar.edu.dai.robotmonitor.ui.SyncState sync = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, ar.edu.dai.robotmonitor.ui.RequestState> requests = null;
        
        public Snapshot(@org.jetbrains.annotations.Nullable()
        java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot> robots, @org.jetbrains.annotations.NotNull()
        ar.edu.dai.robotmonitor.ui.RobotFilter filter, @org.jetbrains.annotations.NotNull()
        java.lang.String query, @org.jetbrains.annotations.NotNull()
        ar.edu.dai.robotmonitor.ui.SyncState sync, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, ? extends ar.edu.dai.robotmonitor.ui.RequestState> requests) {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot> getRobots() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.ui.RobotFilter getFilter() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getQuery() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.ui.SyncState getSync() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, ar.edu.dai.robotmonitor.ui.RequestState> getRequests() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.ui.RobotFilter component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.ui.SyncState component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, ar.edu.dai.robotmonitor.ui.RequestState> component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.ui.RobotViewModel.Snapshot copy(@org.jetbrains.annotations.Nullable()
        java.util.List<ar.edu.dai.robotmonitor.domain.model.Robot> robots, @org.jetbrains.annotations.NotNull()
        ar.edu.dai.robotmonitor.ui.RobotFilter filter, @org.jetbrains.annotations.NotNull()
        java.lang.String query, @org.jetbrains.annotations.NotNull()
        ar.edu.dai.robotmonitor.ui.SyncState sync, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, ? extends ar.edu.dai.robotmonitor.ui.RequestState> requests) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}