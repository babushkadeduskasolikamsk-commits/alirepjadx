package k90;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import g90.InterfaceC14792a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: k90.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17708a {
    /* renamed from: a */
    public static final InterfaceC14792a m57665a(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32411b = interfaceC8554b.mo32411b(Reflection.getOrCreateKotlinClass(InterfaceC14792a.class));
        if (objMo32411b != null) {
            return (InterfaceC14792a) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type fusion.biz.analytics.BizAnalytics");
    }

    /* renamed from: b */
    public static final void m57666b(FusionContext fusionContext, InterfaceC14792a bizAnalytics) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(bizAnalytics, "bizAnalytics");
        fusionContext.mo32413d(Reflection.getOrCreateKotlinClass(InterfaceC14792a.class), bizAnalytics);
    }
}
