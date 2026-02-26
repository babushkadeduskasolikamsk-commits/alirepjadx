package p269hg;

import android.util.Log;
import cf.C3677c;
import com.aliexpress.aer.core.analytics.InterfaceC4831v;
import g90.InterfaceC14792a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hg.a */
/* loaded from: classes.dex */
public final class C15118a implements InterfaceC14792a {

    /* renamed from: a */
    public final InterfaceC4831v f44766a;

    public C15118a(InterfaceC4831v businessAnalytics) {
        Intrinsics.checkNotNullParameter(businessAnalytics, "businessAnalytics");
        this.f44766a = businessAnalytics;
    }

    @Override // g90.InterfaceC14792a
    /* renamed from: a */
    public void mo51969a(Map parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        try {
            this.f44766a.mo19653a(parameters);
        } catch (Exception e11) {
            Log.e("AnalyticsHandler", "Can't send analytics event, parameters=[" + parameters + "]", new Exception("Can't send analytics event", e11));
        }
    }

    @Override // g90.InterfaceC14792a
    /* renamed from: b */
    public void mo51970b(Map parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        C3677c.f12547a.m15909f(parameters);
    }
}
