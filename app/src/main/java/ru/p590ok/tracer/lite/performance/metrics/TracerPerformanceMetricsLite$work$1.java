package ru.p590ok.tracer.lite.performance.metrics;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class TracerPerformanceMetricsLite$work$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public TracerPerformanceMetricsLite$work$1(Object obj) {
        super(0, obj, TracerPerformanceMetricsLite.class, "prepareUpload", "prepareUpload()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((TracerPerformanceMetricsLite) this.receiver).m68485d();
    }
}
