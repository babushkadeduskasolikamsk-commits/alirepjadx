package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import com.alibaba.analytics.core.sync.UploadLog;
import com.taobao.accs.common.Constants;
import com.taobao.accs.flowcontrol.FlowControl;
import java.util.concurrent.ScheduledFuture;
import p262h9.C15069d;
import p262h9.InterfaceC15066a;
import p293i9.InterfaceC15334d;
import p293i9.RunnableC15338h;
import p293i9.RunnableC15339i;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p413m9.RunnableC19058b;
import p764y.C23082f;
import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: com.alibaba.analytics.core.sync.c */
/* loaded from: classes4.dex */
public class C4244c implements RunnableC19058b.a {

    /* renamed from: k */
    public static C4244c f14398k = new C4244c();

    /* renamed from: c */
    public ScheduledFuture f14401c;

    /* renamed from: d */
    public InterfaceC15066a f14402d;

    /* renamed from: h */
    public long f14406h;

    /* renamed from: a */
    public long f14399a = 30000;

    /* renamed from: b */
    public UploadMode f14400b = null;

    /* renamed from: e */
    public RunnableC15339i f14403e = new RunnableC15339i();

    /* renamed from: f */
    public long f14404f = 50;

    /* renamed from: g */
    public UploadLog.NetworkStatus f14405g = UploadLog.NetworkStatus.ALL;

    /* renamed from: i */
    public long f14407i = 0;

    /* renamed from: j */
    public long f14408j = 0;

    /* renamed from: com.alibaba.analytics.core.sync.c$a */
    public class a implements InterfaceC15334d {
        public a() {
        }

        @Override // p293i9.InterfaceC15334d
        /* renamed from: a */
        public void mo17914a(long j11) {
            C4242a.m17866g().m17864c(C4244c.this.f14405g);
        }
    }

    /* renamed from: com.alibaba.analytics.core.sync.c$b */
    public class b implements InterfaceC15066a {
        public b() {
        }

        @Override // p262h9.InterfaceC15066a
        /* renamed from: a */
        public void mo17915a(long j11, long j12) {
        }

        @Override // p262h9.InterfaceC15066a
        /* renamed from: b */
        public void mo17916b(long j11, long j12) {
            AbstractC17461k.m57049f("RealTimeMode", "count", Long.valueOf(j11), "dbSize", Long.valueOf(j12));
            if (j11 <= 0 || j12 <= 0 || UploadMode.REALTIME != C4244c.this.f14400b) {
                return;
            }
            C4244c.this.f14401c = C17475y.m57107c().m57108d(null, C4244c.this.f14403e, 0L);
        }
    }

    /* renamed from: com.alibaba.analytics.core.sync.c$c */
    public class c implements InterfaceC15066a {
        public c() {
        }

        @Override // p262h9.InterfaceC15066a
        /* renamed from: a */
        public void mo17915a(long j11, long j12) {
        }

        @Override // p262h9.InterfaceC15066a
        /* renamed from: b */
        public void mo17916b(long j11, long j12) {
            AbstractC17461k.m57049f("BatchMode", "count", Long.valueOf(j11), "dbSize", Long.valueOf(j12));
            if (j12 < C4244c.this.f14404f || UploadMode.BATCH != C4244c.this.f14400b) {
                return;
            }
            C4243b.m17873h().m17864c(C4244c.this.f14405g);
            C4244c.this.f14401c = C17475y.m57107c().m57108d(C4244c.this.f14401c, C4244c.this.f14403e, 0L);
        }
    }

    /* renamed from: com.alibaba.analytics.core.sync.c$d */
    public class d implements InterfaceC15334d {
        public d() {
        }

        @Override // p293i9.InterfaceC15334d
        /* renamed from: a */
        public void mo17914a(long j11) {
            C4244c.this.f14407i = j11;
            if (UploadMode.LAUNCH != C4244c.this.f14400b || C4244c.this.f14407i < C4244c.this.f14408j) {
                return;
            }
            C4244c.this.f14401c.cancel(false);
        }
    }

    /* renamed from: com.alibaba.analytics.core.sync.c$e */
    public class e implements InterfaceC15334d {
        public e() {
        }

        @Override // p293i9.InterfaceC15334d
        /* renamed from: a */
        public void mo17914a(long j11) {
            C4244c c4244c = C4244c.this;
            c4244c.f14399a = c4244c.m17903o();
            AbstractC17461k.m57049f("UploadMgr", "CurrentUploadInterval", Long.valueOf(C4244c.this.f14399a));
            C4243b.m17873h().m17864c(C4244c.this.f14405g);
            C4244c.this.f14401c = C17475y.m57107c().m57108d(C4244c.this.f14401c, C4244c.this.f14403e, C4244c.this.f14399a);
        }
    }

    /* renamed from: com.alibaba.analytics.core.sync.c$f */
    public static /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14414a;

        static {
            int[] iArr = new int[UploadMode.values().length];
            f14414a = iArr;
            try {
                iArr[UploadMode.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14414a[UploadMode.BATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14414a[UploadMode.LAUNCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14414a[UploadMode.DEVELOPMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C4244c() {
        RunnableC19058b.m61141b(this);
    }

    /* renamed from: s */
    public static C4244c m17898s() {
        return f14398k;
    }

    /* renamed from: A */
    public final void m17899A() {
        long jM52640j = C15069d.m52635o().m52640j();
        this.f14408j = jM52640j;
        if (jM52640j > 0) {
            this.f14407i = 0L;
            C4243b.m17873h().m17865d(new d());
            C4243b.m17873h().m17864c(this.f14405g);
            this.f14401c = C17475y.m57107c().m57109e(this.f14401c, this.f14403e, 5000L);
        }
    }

    /* renamed from: B */
    public final void m17900B() {
        if (this.f14402d != null) {
            C15069d.m52635o().m52647r(this.f14402d);
        }
        this.f14402d = new b();
        C15069d.m52635o().m52645p(this.f14402d);
    }

    @Override // p413m9.RunnableC19058b.a
    /* renamed from: c */
    public void mo17901c() {
        AbstractC17461k.m57047d();
        if (UploadMode.INTERVAL == this.f14400b) {
            if (this.f14399a != m17903o()) {
                m17909v();
            }
        }
    }

    @Override // p413m9.RunnableC19058b.a
    /* renamed from: d */
    public void mo17902d() {
        AbstractC17461k.m57047d();
        if (UploadMode.INTERVAL == this.f14400b) {
            if (this.f14399a != m17903o()) {
                m17909v();
            }
        }
    }

    /* renamed from: o */
    public final long m17903o() {
        if (!AbstractC17449a.m56995g(C23156d.m73331o().m73373k())) {
            long jM73903i = C23353d.m73898h().m73903i("bu") * 1000;
            return jM73903i == 0 ? C23082f.UPDATE_MAX_AGE : jM73903i;
        }
        long jM73903i2 = C23353d.m73898h().m73903i("fu") * 1000;
        if (jM73903i2 != 0) {
            return jM73903i2;
        }
        long j11 = this.f14406h;
        if (j11 < 30000) {
            return 30000L;
        }
        return j11;
    }

    /* renamed from: p */
    public void m17904p() {
        C17475y.m57107c().m57110f(this.f14403e);
    }

    /* renamed from: q */
    public UploadMode m17905q() {
        return this.f14400b;
    }

    /* renamed from: r */
    public long m17906r() {
        return this.f14399a;
    }

    /* renamed from: t */
    public final void m17907t() {
        String strM56994f = AbstractC17449a.m56994f(C23156d.m73331o().m73373k(), "UTANALYTICS_UPLOAD_ALLOWED_NETWORK_STATUS");
        if (TextUtils.isEmpty(strM56994f)) {
            return;
        }
        if (FlowControl.SERVICE_ALL.equalsIgnoreCase(strM56994f)) {
            this.f14405g = UploadLog.NetworkStatus.ALL;
            return;
        }
        if ("2G".equalsIgnoreCase(strM56994f)) {
            this.f14405g = UploadLog.NetworkStatus.TWO_GENERATION;
            return;
        }
        if ("3G".equalsIgnoreCase(strM56994f)) {
            this.f14405g = UploadLog.NetworkStatus.THRID_GENERATION;
        } else if ("4G".equalsIgnoreCase(strM56994f)) {
            this.f14405g = UploadLog.NetworkStatus.FOUR_GENERATION;
        } else if ("WIFI".equalsIgnoreCase(strM56994f)) {
            this.f14405g = UploadLog.NetworkStatus.WIFI;
        }
    }

    /* renamed from: u */
    public void m17908u(UploadMode uploadMode) {
        if (uploadMode == null || this.f14400b == uploadMode) {
            return;
        }
        this.f14400b = uploadMode;
        m17909v();
    }

    /* renamed from: v */
    public synchronized void m17909v() {
        try {
            AbstractC17461k.m57047d();
            m17907t();
            RunnableC15338h.m53376b().m53378c();
            C4242a.m17866g().m17864c(this.f14405g);
            C4242a.m17866g().m17865d(new a());
            if (this.f14400b == null) {
                this.f14400b = UploadMode.INTERVAL;
            }
            ScheduledFuture scheduledFuture = this.f14401c;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            m17910w(this.f14400b);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: w */
    public final synchronized void m17910w(UploadMode uploadMode) {
        try {
            AbstractC17461k.m57049f("startMode", Constants.KEY_MODE, uploadMode);
            int i11 = f.f14414a[uploadMode.ordinal()];
            if (i11 == 1) {
                m17900B();
            } else if (i11 == 2) {
                m17911x();
            } else if (i11 == 3) {
                m17899A();
            } else if (i11 != 4) {
                m17913z();
            } else {
                m17912y();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: x */
    public final void m17911x() {
        if (this.f14402d != null) {
            C15069d.m52635o().m52647r(this.f14402d);
        }
        C4243b.m17873h().m17865d(null);
        C4243b.m17873h().m17864c(this.f14405g);
        this.f14402d = new c();
        C15069d.m52635o().m52645p(this.f14402d);
    }

    /* renamed from: y */
    public final void m17912y() {
        C4243b.m17873h().m17865d(null);
        this.f14401c = C17475y.m57107c().m57108d(this.f14401c, this.f14403e, 0L);
    }

    /* renamed from: z */
    public final void m17913z() {
        long jM17903o = m17903o();
        this.f14399a = jM17903o;
        AbstractC17461k.m57049f("UploadMgr", "startIntervalMode CurrentUploadInterval", Long.valueOf(jM17903o));
        C4243b.m17873h().m17865d(new e());
        this.f14401c = C17475y.m57107c().m57108d(this.f14401c, this.f14403e, 5000L);
    }
}
