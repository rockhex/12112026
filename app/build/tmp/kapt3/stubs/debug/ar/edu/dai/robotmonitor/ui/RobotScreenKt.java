package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003\u001a\u001e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003\u001a\u0010\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001ap\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007\u00a8\u0006\u0015"}, d2 = {"FleetBanner", "", "state", "Lar/edu/dai/robotmonitor/ui/RobotUiState;", "OperatorCard", "operator", "Lar/edu/dai/robotmonitor/ui/OperatorUiState;", "onQuery", "Lkotlin/Function0;", "RobotRoute", "viewModel", "Lar/edu/dai/robotmonitor/ui/RobotViewModel;", "RobotScreen", "onRefresh", "onFilterChange", "Lkotlin/Function1;", "Lar/edu/dai/robotmonitor/ui/RobotFilter;", "onQueryChange", "", "onRequest", "onQueryOperator", "app_debug"})
public final class RobotScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void RobotRoute(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void RobotScreen(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotUiState state, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.OperatorUiState operator, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRefresh, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super ar.edu.dai.robotmonitor.ui.RobotFilter, kotlin.Unit> onFilterChange, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onQueryChange, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onRequest, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onQueryOperator) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FleetBanner(ar.edu.dai.robotmonitor.ui.RobotUiState state) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void OperatorCard(ar.edu.dai.robotmonitor.ui.OperatorUiState operator, kotlin.jvm.functions.Function0<kotlin.Unit> onQuery) {
    }
}