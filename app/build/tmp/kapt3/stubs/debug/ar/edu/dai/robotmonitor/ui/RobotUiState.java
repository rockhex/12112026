package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\fH\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u00c6\u0003JM\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\nH\u00d6\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006&"}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotUiState;", "", "fleetStatus", "Lar/edu/dai/robotmonitor/ui/FleetStatus;", "items", "", "Lar/edu/dai/robotmonitor/ui/RobotItemUi;", "filter", "Lar/edu/dai/robotmonitor/ui/RobotFilter;", "query", "", "refreshing", "", "errorDetail", "(Lar/edu/dai/robotmonitor/ui/FleetStatus;Ljava/util/List;Lar/edu/dai/robotmonitor/ui/RobotFilter;Ljava/lang/String;ZLjava/lang/String;)V", "getErrorDetail", "()Ljava/lang/String;", "getFilter", "()Lar/edu/dai/robotmonitor/ui/RobotFilter;", "getFleetStatus", "()Lar/edu/dai/robotmonitor/ui/FleetStatus;", "getItems", "()Ljava/util/List;", "getQuery", "getRefreshing", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class RobotUiState {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.ui.FleetStatus fleetStatus = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> items = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.ui.RobotFilter filter = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String query = null;
    private final boolean refreshing = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorDetail = null;
    
    public RobotUiState(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.FleetStatus fleetStatus, @org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> items, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotFilter filter, @org.jetbrains.annotations.NotNull()
    java.lang.String query, boolean refreshing, @org.jetbrains.annotations.Nullable()
    java.lang.String errorDetail) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.FleetStatus getFleetStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> getItems() {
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
    
    public final boolean getRefreshing() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorDetail() {
        return null;
    }
    
    public RobotUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.FleetStatus component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.RobotFilter component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.RobotUiState copy(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.FleetStatus fleetStatus, @org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> items, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotFilter filter, @org.jetbrains.annotations.NotNull()
    java.lang.String query, boolean refreshing, @org.jetbrains.annotations.Nullable()
    java.lang.String errorDetail) {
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