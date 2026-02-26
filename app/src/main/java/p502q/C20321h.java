package p502q;

/* renamed from: q.h */
/* loaded from: classes.dex */
public class C20321h {
    public static final int OPTION_ERROR = 2;
    public static final int OPTION_JSBRIDGE = 4;
    public static final int OPTION_PACKAGEAPP = 8;
    public static final int OPTION_PERFORMANCE = 1;

    public static void init() {
        init(15);
        C20323j.getInstance().init();
    }

    public static void init(int i11) {
        C20325l c20325l = new C20325l();
        if ((i11 & 1) > 0) {
            C20327n.registerPerformanceMonitor(c20325l);
            C20327n.registerConfigMonitor(c20325l);
            C20327n.registerWVMonitor(c20325l);
        }
        if ((i11 & 2) > 0) {
            C20327n.registerErrorMonitor(c20325l);
        }
        if ((i11 & 4) > 0) {
            C20327n.registerJsBridgeMonitor(new C20319f());
        }
        if ((i11 & 8) > 0) {
            C20327n.registerPackageMonitorInterface(new C20328o());
            System.currentTimeMillis();
            C20327n.getPackageMonitorInterface().uploadStartAppTime(System.currentTimeMillis());
        }
        C20314a.init();
    }
}
