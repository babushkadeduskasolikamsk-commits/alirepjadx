package p775ya;

import android.os.RemoteException;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.Map;
import p326j9.AbstractC17461k;

/* renamed from: ya.a */
/* loaded from: classes.dex */
public abstract class AbstractC23168a {

    /* renamed from: ya.a$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f68749a;

        /* renamed from: b */
        public final /* synthetic */ String f68750b;

        /* renamed from: c */
        public final /* synthetic */ MeasureSet f68751c;

        public a(String str, String str2, MeasureSet measureSet) {
            this.f68749a = str;
            this.f68750b = str2;
            this.f68751c = measureSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17815M(this.f68749a, this.f68750b, this.f68751c);
            } catch (RemoteException e11) {
                AnalyticsMgr.m17762F(e11);
            }
        }
    }

    /* renamed from: ya.a$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f68752a;

        /* renamed from: b */
        public final /* synthetic */ String f68753b;

        /* renamed from: c */
        public final /* synthetic */ MeasureSet f68754c;

        /* renamed from: d */
        public final /* synthetic */ DimensionSet f68755d;

        public b(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) {
            this.f68752a = str;
            this.f68753b = str2;
            this.f68754c = measureSet;
            this.f68755d = dimensionSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC17461k.m57049f("外注册任务开始执行", "module", this.f68752a, "monitorPoint", this.f68753b);
                AnalyticsMgr.f14319b.mo17850r2(this.f68752a, this.f68753b, this.f68754c, this.f68755d);
            } catch (RemoteException e11) {
                AnalyticsMgr.m17762F(e11);
            }
        }
    }

    /* renamed from: ya.a$c */
    public static class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f68756a;

        /* renamed from: b */
        public final /* synthetic */ String f68757b;

        /* renamed from: c */
        public final /* synthetic */ MeasureSet f68758c;

        /* renamed from: d */
        public final /* synthetic */ DimensionSet f68759d;

        /* renamed from: e */
        public final /* synthetic */ boolean f68760e;

        public c(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
            this.f68756a = str;
            this.f68757b = str2;
            this.f68758c = measureSet;
            this.f68759d = dimensionSet;
            this.f68760e = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC17461k.m57049f("AppMonitor", "register stat event. module: ", this.f68756a, " monitorPoint: ", this.f68757b);
                AnalyticsMgr.f14319b.mo17830b2(this.f68756a, this.f68757b, this.f68758c, this.f68759d, this.f68760e);
            } catch (RemoteException e11) {
                AnalyticsMgr.m17762F(e11);
            }
        }
    }

    /* renamed from: ya.a$d */
    public static class d {

        /* renamed from: ya.a$d$a */
        public static class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f68761a;

            /* renamed from: b */
            public final /* synthetic */ String f68762b;

            /* renamed from: c */
            public final /* synthetic */ String f68763c;

            public a(String str, String str2, String str3) {
                this.f68761a = str;
                this.f68762b = str2;
                this.f68763c = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.f14319b.mo17807A2(this.f68761a, this.f68762b, this.f68763c);
                } catch (RemoteException e11) {
                    AnalyticsMgr.m17762F(e11);
                }
            }
        }

        /* renamed from: ya.a$d$b */
        /* loaded from: classes4.dex */
        public static class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f68764a;

            /* renamed from: b */
            public final /* synthetic */ String f68765b;

            /* renamed from: c */
            public final /* synthetic */ String f68766c;

            /* renamed from: d */
            public final /* synthetic */ String f68767d;

            public b(String str, String str2, String str3, String str4) {
                this.f68764a = str;
                this.f68765b = str2;
                this.f68766c = str3;
                this.f68767d = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.f14319b.mo17833d2(this.f68764a, this.f68765b, this.f68766c, this.f68767d);
                } catch (RemoteException e11) {
                    AnalyticsMgr.m17762F(e11);
                }
            }
        }

        /* renamed from: ya.a$d$c */
        public static class c implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f68768a;

            /* renamed from: b */
            public final /* synthetic */ String f68769b;

            /* renamed from: c */
            public final /* synthetic */ String f68770c;

            /* renamed from: d */
            public final /* synthetic */ String f68771d;

            /* renamed from: e */
            public final /* synthetic */ String f68772e;

            public c(String str, String str2, String str3, String str4, String str5) {
                this.f68768a = str;
                this.f68769b = str2;
                this.f68770c = str3;
                this.f68771d = str4;
                this.f68772e = str5;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.f14319b.mo17853u1(this.f68768a, this.f68769b, this.f68770c, this.f68771d, this.f68772e);
                } catch (RemoteException e11) {
                    AnalyticsMgr.m17762F(e11);
                }
            }
        }

        /* renamed from: a */
        public static void m73446a(String str, String str2, String str3, String str4) {
            if (AbstractC23168a.m73437c()) {
                AnalyticsMgr.f14321d.m17804a(new b(str, str2, str3, str4));
            }
        }

        /* renamed from: b */
        public static void m73447b(String str, String str2, String str3, String str4, String str5) {
            if (AbstractC23168a.m73437c()) {
                AnalyticsMgr.f14321d.m17804a(new c(str, str2, str3, str4, str5));
            }
        }

        /* renamed from: c */
        public static void m73448c(String str, String str2, String str3) {
            if (AbstractC23168a.m73437c()) {
                AnalyticsMgr.f14321d.m17804a(new a(str, str2, str3));
            }
        }
    }

    /* renamed from: ya.a$e */
    /* loaded from: classes4.dex */
    public static class e {

        /* renamed from: ya.a$e$a */
        public static class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f68773a;

            /* renamed from: b */
            public final /* synthetic */ String f68774b;

            /* renamed from: c */
            public final /* synthetic */ String f68775c;

            /* renamed from: d */
            public final /* synthetic */ double f68776d;

            public a(String str, String str2, String str3, double d11) {
                this.f68773a = str;
                this.f68774b = str2;
                this.f68775c = str3;
                this.f68776d = d11;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.f14319b.mo17844n1(this.f68773a, this.f68774b, this.f68775c, this.f68776d);
                } catch (RemoteException e11) {
                    AnalyticsMgr.m17762F(e11);
                }
            }
        }

        /* renamed from: a */
        public static void m73449a(String str, String str2, String str3, double d11) {
            if (AbstractC23168a.m73437c()) {
                AnalyticsMgr.f14321d.m17804a(new a(str, str2, str3, d11));
            }
        }
    }

    /* renamed from: ya.a$f */
    public static class f {

        /* renamed from: ya.a$f$a */
        public static class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f68777a;

            /* renamed from: b */
            public final /* synthetic */ String f68778b;

            /* renamed from: c */
            public final /* synthetic */ DimensionValueSet f68779c;

            /* renamed from: d */
            public final /* synthetic */ MeasureValueSet f68780d;

            public a(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
                this.f68777a = str;
                this.f68778b = str2;
                this.f68779c = dimensionValueSet;
                this.f68780d = measureValueSet;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.f14319b.mo17824U0(this.f68777a, this.f68778b, this.f68779c, this.f68780d);
                } catch (RemoteException e11) {
                    AnalyticsMgr.m17762F(e11);
                }
            }
        }

        /* renamed from: a */
        public static void m73450a(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
            if (AbstractC23168a.m73437c()) {
                AnalyticsMgr.f14321d.m17804a(new a(str, str2, dimensionValueSet, measureValueSet));
            }
        }
    }

    /* renamed from: b */
    public static void m73436b(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
        try {
            AnalyticsMgr.C4236q c4236q = new AnalyticsMgr.C4236q();
            c4236q.f14363a = str;
            c4236q.f14364b = str2;
            c4236q.f14365c = measureSet;
            c4236q.f14366d = dimensionSet;
            c4236q.f14367e = z11;
            AnalyticsMgr.f14338u.add(c4236q);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static boolean m73437c() {
        if (!AnalyticsMgr.f14324g) {
            AbstractC17461k.m57049f("AppMonitor", "Please call init() before call other method");
        }
        return AnalyticsMgr.f14324g;
    }

    /* renamed from: d */
    public static Runnable m73438d(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
        return new c(str, str2, measureSet, dimensionSet, z11);
    }

    /* renamed from: e */
    public static void m73439e(String str, String str2, MeasureSet measureSet) {
        if (m73437c()) {
            AnalyticsMgr.f14321d.m17804a(new a(str, str2, measureSet));
            m73436b(str, str2, measureSet, null, false);
        }
    }

    /* renamed from: f */
    public static void m73440f(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) {
        AbstractC17461k.m57049f("外注册任务被业务方调用", "module", str, "monitorPoint", str2);
        if (m73437c()) {
            AnalyticsMgr.f14321d.m17804a(new b(str, str2, measureSet, dimensionSet));
            m73436b(str, str2, measureSet, dimensionSet, false);
        }
    }

    /* renamed from: g */
    public static void m73441g(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
        if (m73437c()) {
            m73442h(str, str2, measureSet, dimensionSet, z11, false);
        }
    }

    /* renamed from: h */
    public static void m73442h(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11, boolean z12) {
        if (m73437c()) {
            AbstractC17461k.m57049f("AppMonitor", "[registerInternal] : module:", str, "monitorPoint:", str2, "measures:", measureSet, "dimensions:", dimensionSet, "isCommitDetail:", Boolean.valueOf(z11), "isInternal:", Boolean.valueOf(z12));
            if (!z12) {
                m73436b(str, str2, measureSet, dimensionSet, z11);
            }
            AnalyticsMgr.f14321d.m17804a(m73438d(str, str2, measureSet, dimensionSet, z11));
        }
    }

    /* renamed from: i */
    public static void m73443i(String str, String str2) {
        AnalyticsMgr.m17769M(str, str2);
    }

    /* renamed from: j */
    public static void m73444j() {
        AnalyticsMgr.m17772P();
    }

    /* renamed from: k */
    public static void m73445k(Map map) {
        AnalyticsMgr.m17774R(map);
    }
}
