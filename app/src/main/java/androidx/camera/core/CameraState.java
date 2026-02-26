package androidx.camera.core;

/* loaded from: classes3.dex */
public abstract class CameraState {

    public enum ErrorType {
        RECOVERABLE,
        CRITICAL
    }

    public enum Type {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    /* renamed from: androidx.camera.core.CameraState$a */
    public static abstract class AbstractC0930a {
        /* renamed from: a */
        public static AbstractC0930a m3499a(int i11) {
            return m3500b(i11, null);
        }

        /* renamed from: b */
        public static AbstractC0930a m3500b(int i11, Throwable th2) {
            return new C0978f(i11, th2);
        }

        /* renamed from: c */
        public abstract Throwable mo3501c();

        /* renamed from: d */
        public abstract int mo3502d();
    }

    /* renamed from: a */
    public static CameraState m3495a(Type type) {
        return m3496b(type, null);
    }

    /* renamed from: b */
    public static CameraState m3496b(Type type, AbstractC0930a abstractC0930a) {
        return new C0974e(type, abstractC0930a);
    }

    /* renamed from: c */
    public abstract AbstractC0930a mo3497c();

    /* renamed from: d */
    public abstract Type mo3498d();
}
