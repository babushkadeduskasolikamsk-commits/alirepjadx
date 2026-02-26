package androidx.privacysandbox.ads.adservices.appsetid;

import android.adservices.appsetid.AppSetId;
import android.adservices.appsetid.AppSetIdManager;
import androidx.core.os.AbstractC1596n;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;

/* loaded from: classes3.dex */
public abstract class AppSetIdManagerImplCommon extends AbstractC2470b {

    /* renamed from: b */
    public final AppSetIdManager f8925b;

    public AppSetIdManagerImplCommon(AppSetIdManager mAppSetIdManager) {
        Intrinsics.checkNotNullParameter(mAppSetIdManager, "mAppSetIdManager");
        this.f8925b = mAppSetIdManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m11495d(androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon$getAppSetId$1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon$getAppSetId$1 r0 = (androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon$getAppSetId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon$getAppSetId$1 r0 = new androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon$getAppSetId$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon r4 = (androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.m11498e(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            android.adservices.appsetid.AppSetId r5 = androidx.privacysandbox.ads.adservices.appsetid.C2472d.m11499a(r5)
            androidx.privacysandbox.ads.adservices.appsetid.a r4 = r4.m11497c(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon.m11495d(androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.privacysandbox.ads.adservices.appsetid.AbstractC2470b
    /* renamed from: a */
    public Object mo11496a(Continuation continuation) {
        return m11495d(this, continuation);
    }

    /* renamed from: c */
    public final C2469a m11497c(AppSetId appSetId) {
        if (appSetId.getScope() == 1) {
            String id2 = appSetId.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "response.id");
            return new C2469a(id2, 1);
        }
        String id3 = appSetId.getId();
        Intrinsics.checkNotNullExpressionValue(id3, "response.id");
        return new C2469a(id3, 2);
    }

    /* renamed from: e */
    public final Object m11498e(Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        this.f8925b.getAppSetId(new ExecutorC2452e(), AbstractC1596n.m7097a(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }
}
