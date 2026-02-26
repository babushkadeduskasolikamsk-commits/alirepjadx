package p322j5;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p544r5.AbstractC20664b;

/* renamed from: j5.b */
/* loaded from: classes.dex */
public class C17433b {

    /* renamed from: d */
    public static volatile boolean f50418d = false;

    /* renamed from: e */
    public static int f50419e = 0;

    /* renamed from: f */
    public static long f50420f = 0;

    /* renamed from: g */
    public static long f50421g = 0;

    /* renamed from: h */
    public static long f50422h = 0;

    /* renamed from: i */
    public static long f50423i = 0;

    /* renamed from: j */
    public static long f50424j = 0;

    /* renamed from: k */
    public static double f50425k = 0.0d;

    /* renamed from: l */
    public static double f50426l = 0.0d;

    /* renamed from: m */
    public static double f50427m = 0.0d;

    /* renamed from: n */
    public static double f50428n = 40.0d;

    /* renamed from: a */
    public int f50429a;

    /* renamed from: b */
    public int f50430b;

    /* renamed from: c */
    public C17434c f50431c;

    /* renamed from: j5.b$a */
    public class a implements NetworkStatusHelper.InterfaceC3036b {
        public a() {
        }

        @Override // anet.channel.status.NetworkStatusHelper.InterfaceC3036b
        /* renamed from: d */
        public void mo14090d(NetworkStatusHelper.NetworkStatus networkStatus) {
            C17433b.this.f50431c.m56972a();
            C17433b.f50424j = 0L;
            C17433b.this.m56971i();
        }
    }

    /* renamed from: j5.b$b */
    /* loaded from: classes3.dex */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ long f50433a;

        /* renamed from: b */
        public final /* synthetic */ long f50434b;

        /* renamed from: c */
        public final /* synthetic */ long f50435c;

        public b(long j11, long j12, long j13) {
            this.f50433a = j11;
            this.f50434b = j12;
            this.f50435c = j13;
        }

        @Override // java.lang.Runnable
        public void run() {
            C17433b.f50419e++;
            C17433b.f50423i += this.f50433a;
            if (C17433b.f50419e == 1) {
                C17433b.f50422h = this.f50434b - this.f50435c;
            }
            int i11 = C17433b.f50419e;
            if (i11 >= 2 && i11 <= 3) {
                long j11 = this.f50435c;
                long j12 = C17433b.f50421g;
                if (j11 >= j12) {
                    C17433b.f50422h += this.f50434b - j11;
                } else if (j11 < j12) {
                    long j13 = this.f50434b;
                    if (j13 >= j12) {
                        long j14 = C17433b.f50422h + (j13 - j11);
                        C17433b.f50422h = j14;
                        C17433b.f50422h = j14 - (C17433b.f50421g - j11);
                    }
                }
            }
            C17433b.f50420f = this.f50435c;
            C17433b.f50421g = this.f50434b;
            if (C17433b.f50419e == 3) {
                C17433b.f50427m = (long) C17433b.this.f50431c.m56973b(C17433b.f50423i, C17433b.f50422h);
                C17433b.f50424j++;
                C17433b.m56966d(C17433b.this);
                if (C17433b.f50424j > 30) {
                    C17433b.this.f50431c.m56972a();
                    C17433b.f50424j = 3L;
                }
                double d11 = (C17433b.f50427m * 0.68d) + (C17433b.f50426l * 0.27d) + (C17433b.f50425k * 0.05d);
                C17433b.f50425k = C17433b.f50426l;
                C17433b.f50426l = C17433b.f50427m;
                if (C17433b.f50427m < C17433b.f50425k * 0.65d || C17433b.f50427m > C17433b.f50425k * 2.0d) {
                    C17433b.f50427m = d11;
                }
                if (ALog.m14361g(1)) {
                    ALog.m14357c("awcn.BandWidthSampler", "NetworkSpeed", null, "mKalmanDataSize", Long.valueOf(C17433b.f50423i), "mKalmanTimeUsed", Long.valueOf(C17433b.f50422h), "speed", Double.valueOf(C17433b.f50427m), "mSpeedKalmanCount", Long.valueOf(C17433b.f50424j));
                }
                if (C17433b.this.f50430b > 5 || C17433b.f50424j == 2) {
                    C17432a.m56961a().m56962b(C17433b.f50427m);
                    C17433b.this.f50430b = 0;
                    C17433b.this.f50429a = C17433b.f50427m < C17433b.f50428n ? 1 : 5;
                    ALog.m14360f("awcn.BandWidthSampler", "NetworkSpeed notification!", null, "Send Network quality notification.");
                }
                C17433b.f50422h = 0L;
                C17433b.f50423i = 0L;
                C17433b.f50419e = 0;
            }
        }
    }

    /* renamed from: j5.b$c */
    public static class c {

        /* renamed from: a */
        public static C17433b f50437a = new C17433b(null);
    }

    public /* synthetic */ C17433b(a aVar) {
        this();
    }

    /* renamed from: d */
    public static /* synthetic */ int m56966d(C17433b c17433b) {
        int i11 = c17433b.f50430b;
        c17433b.f50430b = i11 + 1;
        return i11;
    }

    /* renamed from: f */
    public static C17433b m56968f() {
        return c.f50437a;
    }

    /* renamed from: g */
    public int m56969g() {
        if (NetworkStatusHelper.m14283h() == NetworkStatusHelper.NetworkStatus.G2) {
            return 1;
        }
        return this.f50429a;
    }

    /* renamed from: h */
    public void m56970h(long j11, long j12, long j13) {
        if (f50418d) {
            if (ALog.m14361g(1)) {
                ALog.m14357c("awcn.BandWidthSampler", "onDataReceived", null, "mRequestStartTime", Long.valueOf(j11), "mRequestFinishedTime", Long.valueOf(j12), "mRequestDataSize", Long.valueOf(j13));
            }
            if (j13 <= DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS || j11 >= j12) {
                return;
            }
            AbstractC20664b.m66111g(new b(j13, j12, j11));
        }
    }

    /* renamed from: i */
    public synchronized void m56971i() {
        try {
            ALog.m14360f("awcn.BandWidthSampler", "[startNetworkMeter]", null, "NetworkStatus", NetworkStatusHelper.m14283h());
        } catch (Exception e11) {
            ALog.m14364j("awcn.BandWidthSampler", "startNetworkMeter fail.", null, e11, new Object[0]);
        }
        if (NetworkStatusHelper.m14283h() == NetworkStatusHelper.NetworkStatus.G2) {
            f50418d = false;
        } else {
            f50418d = true;
        }
    }

    public C17433b() {
        this.f50429a = 5;
        this.f50430b = 0;
        this.f50431c = new C17434c();
        NetworkStatusHelper.m14276a(new a());
    }
}
