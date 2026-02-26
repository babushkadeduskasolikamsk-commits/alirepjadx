package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import android.view.InputEvent;
import androidx.core.os.AbstractC1596n;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18451o;

/* loaded from: classes3.dex */
public abstract class MeasurementManagerImplCommon extends MeasurementManager {

    /* renamed from: b */
    public final android.adservices.measurement.MeasurementManager f8944b;

    public MeasurementManagerImplCommon(android.adservices.measurement.MeasurementManager mMeasurementManager) {
        Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
        this.f8944b = mMeasurementManager;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m11537h(MeasurementManagerImplCommon measurementManagerImplCommon, AbstractC2503a abstractC2503a, Continuation continuation) {
        new C18451o(IntrinsicsKt.intercepted(continuation), 1).m59156I();
        measurementManagerImplCommon.m11544i();
        throw null;
    }

    /* renamed from: j */
    public static /* synthetic */ Object m11538j(MeasurementManagerImplCommon measurementManagerImplCommon, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        measurementManagerImplCommon.m11544i().getMeasurementApiStatus(new ExecutorC2452e(), AbstractC1596n.m7097a(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: k */
    public static /* synthetic */ Object m11539k(MeasurementManagerImplCommon measurementManagerImplCommon, Uri uri, InputEvent inputEvent, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        measurementManagerImplCommon.m11544i().registerSource(uri, inputEvent, new ExecutorC2452e(), AbstractC1596n.m7097a(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
    }

    /* renamed from: l */
    public static /* synthetic */ Object m11540l(MeasurementManagerImplCommon measurementManagerImplCommon, AbstractC2508f abstractC2508f, Continuation continuation) {
        Object objM59185f = AbstractC18452o0.m59185f(new MeasurementManagerImplCommon$registerSource$4(abstractC2508f, measurementManagerImplCommon, null), continuation);
        return objM59185f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59185f : Unit.INSTANCE;
    }

    /* renamed from: m */
    public static /* synthetic */ Object m11541m(MeasurementManagerImplCommon measurementManagerImplCommon, Uri uri, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        measurementManagerImplCommon.m11544i().registerTrigger(uri, new ExecutorC2452e(), AbstractC1596n.m7097a(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
    }

    /* renamed from: n */
    public static /* synthetic */ Object m11542n(MeasurementManagerImplCommon measurementManagerImplCommon, AbstractC2509g abstractC2509g, Continuation continuation) {
        new C18451o(IntrinsicsKt.intercepted(continuation), 1).m59156I();
        measurementManagerImplCommon.m11544i();
        throw null;
    }

    /* renamed from: o */
    public static /* synthetic */ Object m11543o(MeasurementManagerImplCommon measurementManagerImplCommon, AbstractC2510h abstractC2510h, Continuation continuation) {
        new C18451o(IntrinsicsKt.intercepted(continuation), 1).m59156I();
        measurementManagerImplCommon.m11544i();
        throw null;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* renamed from: a */
    public Object mo11529a(AbstractC2503a abstractC2503a, Continuation continuation) {
        return m11537h(this, abstractC2503a, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* renamed from: b */
    public Object mo11530b(Continuation continuation) {
        return m11538j(this, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* renamed from: c */
    public Object mo11531c(Uri uri, InputEvent inputEvent, Continuation continuation) {
        return m11539k(this, uri, inputEvent, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* renamed from: d */
    public Object mo11532d(AbstractC2508f abstractC2508f, Continuation continuation) {
        return m11540l(this, abstractC2508f, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* renamed from: e */
    public Object mo11533e(Uri uri, Continuation continuation) {
        return m11541m(this, uri, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* renamed from: f */
    public Object mo11534f(AbstractC2509g abstractC2509g, Continuation continuation) {
        return m11542n(this, abstractC2509g, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* renamed from: g */
    public Object mo11535g(AbstractC2510h abstractC2510h, Continuation continuation) {
        return m11543o(this, abstractC2510h, continuation);
    }

    /* renamed from: i */
    public final android.adservices.measurement.MeasurementManager m11544i() {
        return this.f8944b;
    }
}
