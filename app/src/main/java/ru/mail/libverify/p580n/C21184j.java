package ru.mail.libverify.p580n;

import hh0.AbstractC15131a;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SpreadBuilder;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;
import ru.p590ok.tracer.lite.TracerLite;
import ru.p590ok.tracer.lite.performance.metrics.TracerPerformanceMetricsLite;

/* renamed from: ru.mail.libverify.n.j */
/* loaded from: classes6.dex */
public final class C21184j implements InterfaceC21180f {

    /* renamed from: a */
    public final InterfaceC21267y f62946a;

    /* renamed from: b */
    public final Lazy f62947b;

    /* renamed from: ru.mail.libverify.n.j$a */
    public static final class a extends Lambda implements Function0<TracerPerformanceMetricsLite> {

        /* renamed from: a */
        final /* synthetic */ TracerLite f62948a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TracerLite tracerLite) {
            super(0);
            this.f62948a = tracerLite;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TracerPerformanceMetricsLite invoke() {
            return new TracerPerformanceMetricsLite(this.f62948a);
        }
    }

    public C21184j(TracerLite tracerLite, InterfaceC21267y interfaceC21267y) {
        this.f62946a = interfaceC21267y;
        this.f62947b = LazyKt.lazy(new a(tracerLite));
    }

    @Override // ru.mail.libverify.p580n.InterfaceC21180f
    /* renamed from: a */
    public final void mo68155a(EnumC21175a enumC21175a, long j11, Pair... pairArr) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit2.convert(j11, timeUnit);
        AbstractC15131a.m52853b("TracerMetricsLogger", "Send sample event[" + enumC21175a.name() + "]=" + jConvert + "ns");
        TracerPerformanceMetricsLite tracerPerformanceMetricsLite = (TracerPerformanceMetricsLite) this.f62947b.getValue();
        String strName = enumC21175a.name();
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.addSpread(pairArr);
        InterfaceC21267y interfaceC21267y = this.f62946a;
        spreadBuilder.addSpread(new Pair[]{TuplesKt.m57998to("applicationName", interfaceC21267y.getApplicationName()), TuplesKt.m57998to("applicationVersion", interfaceC21267y.getStringProperty(InstanceConfig$PropertyType.APP_VERSION)), TuplesKt.m57998to("libverifyBuild", "291"), TuplesKt.m57998to("libverifyLocale", interfaceC21267y.getCurrentLocale().getCountry())});
        tracerPerformanceMetricsLite.m68487g(strName, jConvert, timeUnit2, (Pair[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
    }
}
