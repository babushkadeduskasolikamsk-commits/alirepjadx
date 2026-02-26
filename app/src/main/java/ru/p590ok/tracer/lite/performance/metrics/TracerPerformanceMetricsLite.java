package ru.p590ok.tracer.lite.performance.metrics;

import ai0.AbstractC0239a;
import android.util.Log;
import di0.C14055a;
import ei0.C14265a;
import fi0.C14502a;
import gi0.C14876b;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.p590ok.tracer.lite.TracerLite;
import zh0.C23417a;

/* loaded from: classes6.dex */
public final class TracerPerformanceMetricsLite {

    /* renamed from: a */
    public final TracerLite f63221a;

    /* renamed from: b */
    public final C14055a f63222b;

    /* renamed from: c */
    public final C14265a f63223c;

    /* renamed from: d */
    public final ConcurrentLinkedQueue f63224d;

    /* renamed from: e */
    public final C14502a f63225e;

    public TracerPerformanceMetricsLite(TracerLite tracer) {
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        this.f63221a = tracer;
        this.f63222b = C14055a.f41591c.m49703a(tracer);
        this.f63223c = new C14265a(tracer);
        this.f63224d = new ConcurrentLinkedQueue();
        this.f63225e = new C14502a(null, 1000L, 0L, 0L, 0L, new TracerPerformanceMetricsLite$work$1(this), 29, null);
    }

    /* renamed from: e */
    public static final void m68483e(TracerPerformanceMetricsLite this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        while (true) {
            List list = listCreateListBuilder;
            C21298a c21298a = (C21298a) this$0.f63224d.poll();
            if (c21298a == null) {
                this$0.f63223c.m50344e(CollectionsKt.build(listCreateListBuilder));
                return;
            } else {
                Intrinsics.checkNotNullExpressionValue(c21298a, "queue.poll() ?: break");
                list.add(c21298a);
            }
        }
    }

    /* renamed from: c */
    public final Executor m68484c() {
        return C14876b.f43995b.m52161e(this.f63221a).m52156a();
    }

    /* renamed from: d */
    public final void m68485d() {
        m68484c().execute(new Runnable() { // from class: ru.ok.tracer.lite.performance.metrics.b
            @Override // java.lang.Runnable
            public final void run() {
                TracerPerformanceMetricsLite.m68483e(this.f63231a);
            }
        });
    }

    /* renamed from: f */
    public final void m68486f(String str, long j11, String str2, Map map) {
        if (this.f63222b.m49702c("PERFORMANCE_METRICS", null)) {
            Log.e("Tracer", "Feature PERFORMANCE_METRICS limited");
        } else {
            this.f63224d.add(new C21298a(C23417a.m74129a(), str, j11, str2, map));
            C14502a.m51040d(this.f63225e, 0, 1, null);
        }
    }

    /* renamed from: g */
    public final void m68487g(String name, long j11, TimeUnit unit, Pair... attributes) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m68486f(name, j11, AbstractC0239a.m781a(unit), MapsKt.mapOf((Pair[]) Arrays.copyOf(attributes, attributes.length)));
    }
}
