package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.core.util.InterfaceC1611f;
import com.bumptech.glide.C8301e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.data.InterfaceC8316d;
import com.bumptech.glide.load.data.InterfaceC8317e;
import com.bumptech.glide.load.engine.C8353g;
import com.bumptech.glide.load.engine.InterfaceC8351e;
import com.bumptech.glide.load.resource.bitmap.C8414q;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p197ev.C14300d;
import p197ev.C14301e;
import p197ev.InterfaceC14298b;
import p197ev.InterfaceC14303g;
import p197ev.InterfaceC14304h;
import p249gv.InterfaceC14963a;
import p315j$.util.Objects;
import p659uv.AbstractC22287a;
import p659uv.AbstractC22288b;
import p659uv.AbstractC22289c;
import tv.AbstractC21941g;

/* loaded from: classes.dex */
public class DecodeJob implements InterfaceC8351e.a, Runnable, Comparable, AbstractC22287a.f {

    /* renamed from: A */
    public DataSource f25637A;

    /* renamed from: B */
    public InterfaceC8316d f25638B;

    /* renamed from: C */
    public volatile InterfaceC8351e f25639C;

    /* renamed from: D */
    public volatile boolean f25640D;

    /* renamed from: E */
    public volatile boolean f25641E;

    /* renamed from: F */
    public boolean f25642F;

    /* renamed from: d */
    public final InterfaceC8331e f25646d;

    /* renamed from: e */
    public final InterfaceC1611f f25647e;

    /* renamed from: h */
    public C8301e f25650h;

    /* renamed from: i */
    public InterfaceC14298b f25651i;

    /* renamed from: j */
    public Priority f25652j;

    /* renamed from: k */
    public C8358l f25653k;

    /* renamed from: l */
    public int f25654l;

    /* renamed from: m */
    public int f25655m;

    /* renamed from: n */
    public AbstractC8354h f25656n;

    /* renamed from: o */
    public C14301e f25657o;

    /* renamed from: p */
    public InterfaceC8328b f25658p;

    /* renamed from: q */
    public int f25659q;

    /* renamed from: r */
    public Stage f25660r;

    /* renamed from: s */
    public RunReason f25661s;

    /* renamed from: t */
    public long f25662t;

    /* renamed from: u */
    public boolean f25663u;

    /* renamed from: v */
    public Object f25664v;

    /* renamed from: w */
    public Thread f25665w;

    /* renamed from: x */
    public InterfaceC14298b f25666x;

    /* renamed from: y */
    public InterfaceC14298b f25667y;

    /* renamed from: z */
    public Object f25668z;

    /* renamed from: a */
    public final C8352f f25643a = new C8352f();

    /* renamed from: b */
    public final List f25644b = new ArrayList();

    /* renamed from: c */
    public final AbstractC22289c f25645c = AbstractC22289c.m70974a();

    /* renamed from: f */
    public final C8330d f25648f = new C8330d();

    /* renamed from: g */
    public final C8332f f25649g = new C8332f();

    public enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$a */
    public static /* synthetic */ class C8327a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25669a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f25670b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f25671c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f25671c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25671c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f25670b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25670b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25670b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25670b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25670b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f25669a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25669a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25669a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$b */
    public interface InterfaceC8328b {
        /* renamed from: b */
        void mo31421b(InterfaceC8365s interfaceC8365s, DataSource dataSource, boolean z11);

        /* renamed from: c */
        void mo31422c(GlideException glideException);

        /* renamed from: d */
        void mo31423d(DecodeJob decodeJob);
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$c */
    public final class C8329c implements C8353g.a {

        /* renamed from: a */
        public final DataSource f25672a;

        public C8329c(DataSource dataSource) {
            this.f25672a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.C8353g.a
        /* renamed from: a */
        public InterfaceC8365s mo31424a(InterfaceC8365s interfaceC8365s) {
            return DecodeJob.this.m31420z(this.f25672a, interfaceC8365s);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$d */
    public static class C8330d {

        /* renamed from: a */
        public InterfaceC14298b f25674a;

        /* renamed from: b */
        public InterfaceC14303g f25675b;

        /* renamed from: c */
        public C8364r f25676c;

        /* renamed from: a */
        public void m31425a() {
            this.f25674a = null;
            this.f25675b = null;
            this.f25676c = null;
        }

        /* renamed from: b */
        public void m31426b(InterfaceC8331e interfaceC8331e, C14301e c14301e) {
            AbstractC22288b.m70968a("DecodeJob.encode");
            try {
                interfaceC8331e.mo31429a().mo52360b(this.f25674a, new C8350d(this.f25675b, this.f25676c, c14301e));
            } finally {
                this.f25676c.m31603f();
                AbstractC22288b.m70972e();
            }
        }

        /* renamed from: c */
        public boolean m31427c() {
            return this.f25676c != null;
        }

        /* renamed from: d */
        public void m31428d(InterfaceC14298b interfaceC14298b, InterfaceC14303g interfaceC14303g, C8364r c8364r) {
            this.f25674a = interfaceC14298b;
            this.f25675b = interfaceC14303g;
            this.f25676c = c8364r;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$e */
    public interface InterfaceC8331e {
        /* renamed from: a */
        InterfaceC14963a mo31429a();
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$f */
    public static class C8332f {

        /* renamed from: a */
        public boolean f25677a;

        /* renamed from: b */
        public boolean f25678b;

        /* renamed from: c */
        public boolean f25679c;

        /* renamed from: a */
        public final boolean m31430a(boolean z11) {
            return (this.f25679c || z11 || this.f25678b) && this.f25677a;
        }

        /* renamed from: b */
        public synchronized boolean m31431b() {
            this.f25678b = true;
            return m31430a(false);
        }

        /* renamed from: c */
        public synchronized boolean m31432c() {
            this.f25679c = true;
            return m31430a(false);
        }

        /* renamed from: d */
        public synchronized boolean m31433d(boolean z11) {
            this.f25677a = true;
            return m31430a(z11);
        }

        /* renamed from: e */
        public synchronized void m31434e() {
            this.f25678b = false;
            this.f25677a = false;
            this.f25679c = false;
        }
    }

    public DecodeJob(InterfaceC8331e interfaceC8331e, InterfaceC1611f interfaceC1611f) {
        this.f25646d = interfaceC8331e;
        this.f25647e = interfaceC1611f;
    }

    /* renamed from: A */
    public void m31391A(boolean z11) {
        if (this.f25649g.m31433d(z11)) {
            m31392B();
        }
    }

    /* renamed from: B */
    public final void m31392B() {
        this.f25649g.m31434e();
        this.f25648f.m31425a();
        this.f25643a.m31515a();
        this.f25640D = false;
        this.f25650h = null;
        this.f25651i = null;
        this.f25657o = null;
        this.f25652j = null;
        this.f25653k = null;
        this.f25658p = null;
        this.f25660r = null;
        this.f25639C = null;
        this.f25665w = null;
        this.f25666x = null;
        this.f25668z = null;
        this.f25637A = null;
        this.f25638B = null;
        this.f25662t = 0L;
        this.f25641E = false;
        this.f25664v = null;
        this.f25644b.clear();
        this.f25647e.mo7159a(this);
    }

    /* renamed from: C */
    public final void m31393C(RunReason runReason) {
        this.f25661s = runReason;
        this.f25658p.mo31423d(this);
    }

    /* renamed from: D */
    public final void m31394D() {
        this.f25665w = Thread.currentThread();
        this.f25662t = AbstractC21941g.m70045b();
        boolean zMo31444b = false;
        while (!this.f25641E && this.f25639C != null && !(zMo31444b = this.f25639C.mo31444b())) {
            this.f25660r = m31409o(this.f25660r);
            this.f25639C = m31408n();
            if (this.f25660r == Stage.SOURCE) {
                m31393C(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f25660r == Stage.FINISHED || this.f25641E) && !zMo31444b) {
            m31417w();
        }
    }

    /* renamed from: E */
    public final InterfaceC8365s m31395E(Object obj, DataSource dataSource, C8363q c8363q) {
        C14301e c14301eM31410p = m31410p(dataSource);
        InterfaceC8317e interfaceC8317eM31193l = this.f25650h.m31243i().m31193l(obj);
        try {
            return c8363q.m31598a(interfaceC8317eM31193l, c14301eM31410p, this.f25654l, this.f25655m, new C8329c(dataSource));
        } finally {
            interfaceC8317eM31193l.cleanup();
        }
    }

    /* renamed from: F */
    public final void m31396F() {
        int i11 = C8327a.f25669a[this.f25661s.ordinal()];
        if (i11 == 1) {
            this.f25660r = m31409o(Stage.INITIALIZE);
            this.f25639C = m31408n();
            m31394D();
        } else if (i11 == 2) {
            m31394D();
        } else {
            if (i11 == 3) {
                m31407m();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f25661s);
        }
    }

    /* renamed from: G */
    public final void m31397G() {
        Throwable th2;
        this.f25645c.mo70976c();
        if (!this.f25640D) {
            this.f25640D = true;
            return;
        }
        if (this.f25644b.isEmpty()) {
            th2 = null;
        } else {
            List list = this.f25644b;
            th2 = (Throwable) list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th2);
    }

    /* renamed from: H */
    public boolean m31398H() {
        Stage stageM31409o = m31409o(Stage.INITIALIZE);
        return stageM31409o == Stage.RESOURCE_CACHE || stageM31409o == Stage.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e.a
    /* renamed from: a */
    public void mo31399a(InterfaceC14298b interfaceC14298b, Object obj, InterfaceC8316d interfaceC8316d, DataSource dataSource, InterfaceC14298b interfaceC14298b2) {
        this.f25666x = interfaceC14298b;
        this.f25668z = obj;
        this.f25638B = interfaceC8316d;
        this.f25637A = dataSource;
        this.f25667y = interfaceC14298b2;
        this.f25642F = interfaceC14298b != this.f25643a.m31517c().get(0);
        if (Thread.currentThread() != this.f25665w) {
            m31393C(RunReason.DECODE_DATA);
            return;
        }
        AbstractC22288b.m70968a("DecodeJob.decodeFromRetrievedData");
        try {
            m31407m();
        } finally {
            AbstractC22288b.m70972e();
        }
    }

    /* renamed from: b */
    public void m31400b() {
        this.f25641E = true;
        InterfaceC8351e interfaceC8351e = this.f25639C;
        if (interfaceC8351e != null) {
            interfaceC8351e.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e.a
    /* renamed from: c */
    public void mo31401c() {
        m31393C(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    @Override // p659uv.AbstractC22287a.f
    /* renamed from: e */
    public AbstractC22289c mo31402e() {
        return this.f25645c;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e.a
    /* renamed from: i */
    public void mo31403i(InterfaceC14298b interfaceC14298b, Exception exc, InterfaceC8316d interfaceC8316d, DataSource dataSource) {
        interfaceC8316d.cleanup();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(interfaceC14298b, dataSource, interfaceC8316d.getDataClass());
        this.f25644b.add(glideException);
        if (Thread.currentThread() != this.f25665w) {
            m31393C(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            m31394D();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(DecodeJob decodeJob) {
        int iM31411q = m31411q() - decodeJob.m31411q();
        return iM31411q == 0 ? this.f25659q - decodeJob.f25659q : iM31411q;
    }

    /* renamed from: k */
    public final InterfaceC8365s m31405k(InterfaceC8316d interfaceC8316d, Object obj, DataSource dataSource) {
        if (obj == null) {
            interfaceC8316d.cleanup();
            return null;
        }
        try {
            long jM70045b = AbstractC21941g.m70045b();
            InterfaceC8365s interfaceC8365sM31406l = m31406l(obj, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                m31413s("Decoded result " + interfaceC8365sM31406l, jM70045b);
            }
            return interfaceC8365sM31406l;
        } finally {
            interfaceC8316d.cleanup();
        }
    }

    /* renamed from: l */
    public final InterfaceC8365s m31406l(Object obj, DataSource dataSource) {
        return m31395E(obj, dataSource, this.f25643a.m31522h(obj.getClass()));
    }

    /* renamed from: m */
    public final void m31407m() {
        InterfaceC8365s interfaceC8365sM31405k;
        if (Log.isLoggable("DecodeJob", 2)) {
            m31414t("Retrieved data", this.f25662t, "data: " + this.f25668z + ", cache key: " + this.f25666x + ", fetcher: " + this.f25638B);
        }
        try {
            interfaceC8365sM31405k = m31405k(this.f25638B, this.f25668z, this.f25637A);
        } catch (GlideException e11) {
            e11.setLoggingDetails(this.f25667y, this.f25637A);
            this.f25644b.add(e11);
            interfaceC8365sM31405k = null;
        }
        if (interfaceC8365sM31405k != null) {
            m31416v(interfaceC8365sM31405k, this.f25637A, this.f25642F);
        } else {
            m31394D();
        }
    }

    /* renamed from: n */
    public final InterfaceC8351e m31408n() {
        int i11 = C8327a.f25670b[this.f25660r.ordinal()];
        if (i11 == 1) {
            return new C8366t(this.f25643a, this);
        }
        if (i11 == 2) {
            return new C8335b(this.f25643a, this);
        }
        if (i11 == 3) {
            return new C8369w(this.f25643a, this);
        }
        if (i11 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f25660r);
    }

    /* renamed from: o */
    public final Stage m31409o(Stage stage) {
        int i11 = C8327a.f25670b[stage.ordinal()];
        if (i11 == 1) {
            return this.f25656n.mo31543a() ? Stage.DATA_CACHE : m31409o(Stage.DATA_CACHE);
        }
        if (i11 == 2) {
            return this.f25663u ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i11 == 3 || i11 == 4) {
            return Stage.FINISHED;
        }
        if (i11 == 5) {
            return this.f25656n.mo31544b() ? Stage.RESOURCE_CACHE : m31409o(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    /* renamed from: p */
    public final C14301e m31410p(DataSource dataSource) {
        C14301e c14301e = this.f25657o;
        if (Build.VERSION.SDK_INT < 26) {
            return c14301e;
        }
        boolean z11 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f25643a.m31538x();
        C14300d c14300d = C8414q.f25956j;
        Boolean bool = (Boolean) c14301e.m50448b(c14300d);
        if (bool != null && (!bool.booleanValue() || z11)) {
            return c14301e;
        }
        C14301e c14301e2 = new C14301e();
        c14301e2.m50449c(this.f25657o);
        c14301e2.m50451e(c14300d, Boolean.valueOf(z11));
        return c14301e2;
    }

    /* renamed from: q */
    public final int m31411q() {
        return this.f25652j.ordinal();
    }

    /* renamed from: r */
    public DecodeJob m31412r(C8301e c8301e, Object obj, C8358l c8358l, InterfaceC14298b interfaceC14298b, int i11, int i12, Class cls, Class cls2, Priority priority, AbstractC8354h abstractC8354h, Map map, boolean z11, boolean z12, boolean z13, C14301e c14301e, InterfaceC8328b interfaceC8328b, int i13) {
        this.f25643a.m31536v(c8301e, obj, interfaceC14298b, i11, i12, abstractC8354h, cls, cls2, priority, c14301e, map, z11, z12, this.f25646d);
        this.f25650h = c8301e;
        this.f25651i = interfaceC14298b;
        this.f25652j = priority;
        this.f25653k = c8358l;
        this.f25654l = i11;
        this.f25655m = i12;
        this.f25656n = abstractC8354h;
        this.f25663u = z13;
        this.f25657o = c14301e;
        this.f25658p = interfaceC8328b;
        this.f25659q = i13;
        this.f25661s = RunReason.INITIALIZE;
        this.f25664v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC22288b.m70970c("DecodeJob#run(reason=%s, model=%s)", this.f25661s, this.f25664v);
        InterfaceC8316d interfaceC8316d = this.f25638B;
        try {
            try {
                try {
                    if (this.f25641E) {
                        m31417w();
                        if (interfaceC8316d != null) {
                            interfaceC8316d.cleanup();
                        }
                        AbstractC22288b.m70972e();
                        return;
                    }
                    m31396F();
                    if (interfaceC8316d != null) {
                        interfaceC8316d.cleanup();
                    }
                    AbstractC22288b.m70972e();
                } catch (CallbackException e11) {
                    throw e11;
                }
            } catch (Throwable th2) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Objects.toString(this.f25660r);
                }
                if (this.f25660r != Stage.ENCODE) {
                    this.f25644b.add(th2);
                    m31417w();
                }
                if (!this.f25641E) {
                    throw th2;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (interfaceC8316d != null) {
                interfaceC8316d.cleanup();
            }
            AbstractC22288b.m70972e();
            throw th3;
        }
    }

    /* renamed from: s */
    public final void m31413s(String str, long j11) {
        m31414t(str, j11, null);
    }

    /* renamed from: t */
    public final void m31414t(String str, long j11, String str2) {
        AbstractC21941g.m70044a(j11);
        Objects.toString(this.f25653k);
        if (str2 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(str2);
        }
        Thread.currentThread().getName();
    }

    /* renamed from: u */
    public final void m31415u(InterfaceC8365s interfaceC8365s, DataSource dataSource, boolean z11) {
        m31397G();
        this.f25658p.mo31421b(interfaceC8365s, dataSource, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public final void m31416v(InterfaceC8365s interfaceC8365s, DataSource dataSource, boolean z11) {
        C8364r c8364r;
        AbstractC22288b.m70968a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (interfaceC8365s instanceof InterfaceC8361o) {
                ((InterfaceC8361o) interfaceC8365s).mo31593a();
            }
            if (this.f25648f.m31427c()) {
                interfaceC8365s = C8364r.m31600c(interfaceC8365s);
                c8364r = interfaceC8365s;
            } else {
                c8364r = 0;
            }
            m31415u(interfaceC8365s, dataSource, z11);
            this.f25660r = Stage.ENCODE;
            try {
                if (this.f25648f.m31427c()) {
                    this.f25648f.m31426b(this.f25646d, this.f25657o);
                }
                m31418x();
                AbstractC22288b.m70972e();
            } finally {
                if (c8364r != 0) {
                    c8364r.m31603f();
                }
            }
        } catch (Throwable th2) {
            AbstractC22288b.m70972e();
            throw th2;
        }
    }

    /* renamed from: w */
    public final void m31417w() {
        m31397G();
        this.f25658p.mo31422c(new GlideException("Failed to load resource", new ArrayList(this.f25644b)));
        m31419y();
    }

    /* renamed from: x */
    public final void m31418x() {
        if (this.f25649g.m31431b()) {
            m31392B();
        }
    }

    /* renamed from: y */
    public final void m31419y() {
        if (this.f25649g.m31432c()) {
            m31392B();
        }
    }

    /* renamed from: z */
    public InterfaceC8365s m31420z(DataSource dataSource, InterfaceC8365s interfaceC8365s) {
        InterfaceC8365s interfaceC8365sMo31700a;
        InterfaceC14304h interfaceC14304h;
        EncodeStrategy encodeStrategyMo31665a;
        InterfaceC14298b c8349c;
        Class<?> cls = interfaceC8365s.get().getClass();
        InterfaceC14303g interfaceC14303gM31528n = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            InterfaceC14304h interfaceC14304hM31533s = this.f25643a.m31533s(cls);
            interfaceC14304h = interfaceC14304hM31533s;
            interfaceC8365sMo31700a = interfaceC14304hM31533s.mo31700a(this.f25650h, interfaceC8365s, this.f25654l, this.f25655m);
        } else {
            interfaceC8365sMo31700a = interfaceC8365s;
            interfaceC14304h = null;
        }
        if (!interfaceC8365s.equals(interfaceC8365sMo31700a)) {
            interfaceC8365s.mo31592l();
        }
        if (this.f25643a.m31537w(interfaceC8365sMo31700a)) {
            interfaceC14303gM31528n = this.f25643a.m31528n(interfaceC8365sMo31700a);
            encodeStrategyMo31665a = interfaceC14303gM31528n.mo31665a(this.f25657o);
        } else {
            encodeStrategyMo31665a = EncodeStrategy.NONE;
        }
        InterfaceC14303g interfaceC14303g = interfaceC14303gM31528n;
        if (!this.f25656n.mo31546d(!this.f25643a.m31539y(this.f25666x), dataSource, encodeStrategyMo31665a)) {
            return interfaceC8365sMo31700a;
        }
        if (interfaceC14303g == null) {
            throw new Registry.NoResultEncoderAvailableException(interfaceC8365sMo31700a.get().getClass());
        }
        int i11 = C8327a.f25671c[encodeStrategyMo31665a.ordinal()];
        if (i11 == 1) {
            c8349c = new C8349c(this.f25666x, this.f25651i);
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyMo31665a);
            }
            c8349c = new C8367u(this.f25643a.m31516b(), this.f25666x, this.f25651i, this.f25654l, this.f25655m, interfaceC14304h, cls, this.f25657o);
        }
        C8364r c8364rM31600c = C8364r.m31600c(interfaceC8365sMo31700a);
        this.f25648f.m31428d(c8349c, interfaceC14303g, c8364rM31600c);
        return c8364rM31600c;
    }
}
