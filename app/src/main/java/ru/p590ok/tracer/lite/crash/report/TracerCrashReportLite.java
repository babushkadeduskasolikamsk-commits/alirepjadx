package ru.p590ok.tracer.lite.crash.report;

import android.util.Log;
import ci0.C3703a;
import di0.C14055a;
import gi0.C14876b;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p315j$.util.concurrent.ConcurrentHashMap;
import ru.p590ok.tracer.lite.C21290a;
import ru.p590ok.tracer.lite.TracerLite;

/* loaded from: classes6.dex */
public final class TracerCrashReportLite {

    /* renamed from: h */
    public static final C21292a f63201h = new C21292a(null);

    /* renamed from: i */
    public static final ConcurrentHashMap f63202i = new ConcurrentHashMap();

    /* renamed from: a */
    public final TracerLite f63203a;

    /* renamed from: b */
    public final C21293b f63204b;

    /* renamed from: c */
    public final C21295b f63205c;

    /* renamed from: d */
    public final C14055a f63206d;

    /* renamed from: e */
    public final C3703a f63207e;

    /* renamed from: f */
    public final Lazy f63208f;

    /* renamed from: g */
    public final AtomicInteger f63209g;

    /* renamed from: ru.ok.tracer.lite.crash.report.TracerCrashReportLite$a */
    public static final class C21292a {
        public /* synthetic */ C21292a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C21292a() {
        }
    }

    /* renamed from: ru.ok.tracer.lite.crash.report.TracerCrashReportLite$b */
    public static final class C21293b {

        /* renamed from: b */
        public static final b f63210b = new b(null);

        /* renamed from: a */
        public final boolean f63211a;

        /* renamed from: ru.ok.tracer.lite.crash.report.TracerCrashReportLite$b$a */
        public static final class a {

            /* renamed from: a */
            public boolean f63212a;

            /* renamed from: a */
            public final C21293b m68474a() {
                return new C21293b(this, null);
            }

            /* renamed from: b */
            public final boolean m68475b() {
                return this.f63212a;
            }
        }

        /* renamed from: ru.ok.tracer.lite.crash.report.TracerCrashReportLite$b$b */
        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public b() {
            }
        }

        public /* synthetic */ C21293b(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar);
        }

        /* renamed from: a */
        public final boolean m68473a() {
            return this.f63211a;
        }

        public C21293b(a aVar) {
            this.f63211a = aVar.m68475b();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TracerCrashReportLite(TracerLite tracer) {
        this(tracer, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(tracer, "tracer");
    }

    /* renamed from: h */
    public static final void m68467h(TracerCrashReportLite this$0, Throwable e11, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(e11, "$e");
        this$0.f63207e.m16008a(e11, str, this$0.f63205c.m68477a(), this$0.m68470e().m68459a());
    }

    /* renamed from: c */
    public final Executor m68468c() {
        return C14876b.f43995b.m52161e(this.f63203a).m52156a();
    }

    /* renamed from: d */
    public final boolean m68469d() {
        return ((Boolean) this.f63208f.getValue()).booleanValue();
    }

    /* renamed from: e */
    public final C21290a m68470e() {
        return C21290a.f63196b.m68461a(this.f63203a);
    }

    /* renamed from: f */
    public final void m68471f(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.f63205c.m68478b(msg);
    }

    /* renamed from: g */
    public final void m68472g(final Throwable e11, final String str) {
        Intrinsics.checkNotNullParameter(e11, "e");
        if (m68469d()) {
            if (this.f63206d.m49702c("CRASH_REPORT", null)) {
                Log.e("Tracer", "Feature CRASH_REPORT limited");
            } else {
                if (this.f63209g.incrementAndGet() > 8) {
                    return;
                }
                m68468c().execute(new Runnable() { // from class: ru.ok.tracer.lite.crash.report.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        TracerCrashReportLite.m68467h(this.f63218a, e11, str);
                    }
                });
            }
        }
    }

    public TracerCrashReportLite(TracerLite tracer, C21293b configuration) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f63203a = tracer;
        this.f63204b = configuration;
        this.f63205c = new C21295b();
        C14055a c14055aM49703a = C14055a.f41591c.m49703a(tracer);
        this.f63206d = c14055aM49703a;
        this.f63207e = new C3703a(tracer, c14055aM49703a);
        this.f63208f = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<Boolean>() { // from class: ru.ok.tracer.lite.crash.report.TracerCrashReportLite$nonFatalsEnabled$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.f63204b.m68473a() || !AbstractC21296c.m68480b() || AbstractC21296c.m68479a());
            }
        });
        ConcurrentHashMap concurrentHashMap = f63202i;
        String strM68443h = tracer.m68443h();
        Object atomicInteger = concurrentHashMap.get(strM68443h);
        if (atomicInteger == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strM68443h, (atomicInteger = new AtomicInteger()))) != null) {
            atomicInteger = objPutIfAbsent;
        }
        this.f63209g = (AtomicInteger) atomicInteger;
    }

    public /* synthetic */ TracerCrashReportLite(TracerLite tracerLite, C21293b c21293b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(tracerLite, (i11 & 2) != 0 ? new C21293b.a().m68474a() : c21293b);
    }
}
