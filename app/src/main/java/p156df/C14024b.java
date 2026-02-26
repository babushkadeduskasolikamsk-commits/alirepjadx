package p156df;

import android.util.Log;
import com.aliexpress.aer.core.analytics.p071ut.crashlytics.MissingUTAnalyticsDataException;
import com.aliexpress.aer.core.analytics.p071ut.crashlytics.NullScopeException;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import s30.C21415i;

/* renamed from: df.b */
/* loaded from: classes4.dex */
public final class C14024b {

    /* renamed from: a */
    public static final C14024b f41548a = new C14024b();

    /* renamed from: b */
    public static final Lazy f41549b = LazyKt.lazy(new Function0() { // from class: df.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C14024b.m49616b();
        }
    });

    /* renamed from: b */
    public static final C21415i m49616b() {
        return C21415i.m68740b();
    }

    /* renamed from: c */
    public final C21415i m49617c() {
        return (C21415i) f41549b.getValue();
    }

    /* renamed from: d */
    public final void m49618d(Exception exc) {
        Log.e("UTAnalyticsCrashlytics", exc.getMessage(), exc.getCause());
        AbstractC4882b.m20318f(m49617c(), exc, null, 2, null);
    }

    /* renamed from: e */
    public final void m49619e(String str) {
        m49618d(new MissingUTAnalyticsDataException(str));
    }

    /* renamed from: f */
    public final void m49620f(String str) {
        m49618d(new NullScopeException(str));
    }
}
