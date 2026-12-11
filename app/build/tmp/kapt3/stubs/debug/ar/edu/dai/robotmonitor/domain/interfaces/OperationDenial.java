package ar.edu.dai.robotmonitor.domain.interfaces;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t\u00a8\u0006\n"}, d2 = {"Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial;", "", "InProgress", "LowBattery", "NotIdle", "StaleTelemetry", "Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial$InProgress;", "Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial$LowBattery;", "Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial$NotIdle;", "Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial$StaleTelemetry;", "app_debug"})
public abstract interface OperationDenial {
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial$InProgress;", "Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class InProgress implements ar.edu.dai.robotmonitor.domain.interfaces.OperationDenial {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.domain.interfaces.OperationDenial.InProgress INSTANCE = null;
        
        private InProgress() {
            super();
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial$LowBattery;", "Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class LowBattery implements ar.edu.dai.robotmonitor.domain.interfaces.OperationDenial {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.domain.interfaces.OperationDenial.LowBattery INSTANCE = null;
        
        private LowBattery() {
            super();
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial$NotIdle;", "Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial;", "status", "Lar/edu/dai/robotmonitor/domain/model/RobotStatus;", "(Lar/edu/dai/robotmonitor/domain/model/RobotStatus;)V", "getStatus", "()Lar/edu/dai/robotmonitor/domain/model/RobotStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class NotIdle implements ar.edu.dai.robotmonitor.domain.interfaces.OperationDenial {
        @org.jetbrains.annotations.NotNull()
        private final ar.edu.dai.robotmonitor.domain.model.RobotStatus status = null;
        
        public NotIdle(@org.jetbrains.annotations.NotNull()
        ar.edu.dai.robotmonitor.domain.model.RobotStatus status) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.domain.model.RobotStatus getStatus() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.domain.model.RobotStatus component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.domain.interfaces.OperationDenial.NotIdle copy(@org.jetbrains.annotations.NotNull()
        ar.edu.dai.robotmonitor.domain.model.RobotStatus status) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial$StaleTelemetry;", "Lar/edu/dai/robotmonitor/domain/interfaces/OperationDenial;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class StaleTelemetry implements ar.edu.dai.robotmonitor.domain.interfaces.OperationDenial {
        @org.jetbrains.annotations.NotNull()
        public static final ar.edu.dai.robotmonitor.domain.interfaces.OperationDenial.StaleTelemetry INSTANCE = null;
        
        private StaleTelemetry() {
            super();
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