package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;
import androidx.core.os.AbstractC1596n;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;

/* loaded from: classes3.dex */
public abstract class TopicsManagerImplCommon extends AbstractC2520j {

    /* renamed from: b */
    public final TopicsManager f8945b;

    public TopicsManagerImplCommon(TopicsManager mTopicsManager) {
        Intrinsics.checkNotNullParameter(mTopicsManager, "mTopicsManager");
        this.f8945b = mTopicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m11548e(androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon r4, androidx.privacysandbox.ads.adservices.topics.AbstractC2512b r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon$getTopics$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon$getTopics$1 r0 = (androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon$getTopics$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon$getTopics$1 r0 = new androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon$getTopics$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon r4 = (androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            android.adservices.topics.GetTopicsRequest r5 = r4.mo11550c(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r4.m11552f(r5, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            android.adservices.topics.GetTopicsResponse r5 = androidx.privacysandbox.ads.adservices.topics.C2523m.m11559a(r6)
            androidx.privacysandbox.ads.adservices.topics.e r4 = r4.mo11551d(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon.m11548e(androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon, androidx.privacysandbox.ads.adservices.topics.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.AbstractC2520j
    /* renamed from: a */
    public Object mo11549a(AbstractC2512b abstractC2512b, Continuation continuation) {
        return m11548e(this, abstractC2512b, continuation);
    }

    /* renamed from: c */
    public abstract GetTopicsRequest mo11550c(AbstractC2512b abstractC2512b);

    /* renamed from: d */
    public C2515e mo11551d(GetTopicsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C2518h.f8952a.m11557a(response);
    }

    /* renamed from: f */
    public final Object m11552f(GetTopicsRequest getTopicsRequest, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        this.f8945b.getTopics(getTopicsRequest, new ExecutorC2452e(), AbstractC1596n.m7097a(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }
}
