package p502q;

/* renamed from: q.n */
/* loaded from: classes.dex */
public class C20327n {

    /* renamed from: a */
    public static InterfaceC20330q f59813a;

    /* renamed from: b */
    public static InterfaceC20317d f59814b;

    /* renamed from: c */
    public static InterfaceC20318e f59815c;

    /* renamed from: d */
    public static InterfaceC20329p f59816d;

    /* renamed from: e */
    public static InterfaceC20316c f59817e;

    /* renamed from: f */
    public static InterfaceC20326m f59818f;

    public static InterfaceC20316c getConfigMonitor() {
        return f59817e;
    }

    public static InterfaceC20317d getErrorMonitor() {
        return f59814b;
    }

    public static InterfaceC20318e getJsBridgeMonitor() {
        return f59815c;
    }

    public static InterfaceC20329p getPackageMonitorInterface() {
        return f59816d;
    }

    public static InterfaceC20330q getPerformanceMonitor() {
        return f59813a;
    }

    public static InterfaceC20326m getWvMonitorInterface() {
        return f59818f;
    }

    public static void registerConfigMonitor(InterfaceC20316c interfaceC20316c) {
        f59817e = interfaceC20316c;
    }

    public static void registerErrorMonitor(InterfaceC20317d interfaceC20317d) {
        f59814b = interfaceC20317d;
    }

    public static void registerJsBridgeMonitor(InterfaceC20318e interfaceC20318e) {
        f59815c = interfaceC20318e;
    }

    public static void registerPackageMonitorInterface(InterfaceC20329p interfaceC20329p) {
        f59816d = interfaceC20329p;
    }

    public static void registerPerformanceMonitor(InterfaceC20330q interfaceC20330q) {
        f59813a = interfaceC20330q;
    }

    public static void registerWVMonitor(InterfaceC20326m interfaceC20326m) {
        f59818f = interfaceC20326m;
    }
}
