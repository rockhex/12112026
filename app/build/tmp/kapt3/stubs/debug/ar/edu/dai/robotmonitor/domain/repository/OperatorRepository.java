package ar.edu.dai.robotmonitor.domain.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lar/edu/dai/robotmonitor/domain/repository/OperatorRepository;", "", "fetchOperator", "Lar/edu/dai/robotmonitor/domain/model/OperatorResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface OperatorRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object fetchOperator(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.domain.model.OperatorResult> $completion);
}