package p623te;

import android.util.Log;
import com.aliexpress.aer.core.analytics.crashlytics.AnalyticsEventGenerationException;
import com.aliexpress.aer.core.analytics.crashlytics.ClearEventException;
import com.aliexpress.aer.core.analytics.crashlytics.MissingAnalyticsDataException;
import com.aliexpress.aer.core.analytics.crashlytics.MissingPvForEventException;
import com.aliexpress.aer.core.analytics.crashlytics.MissingWidgetDataException;
import com.aliexpress.aer.core.analytics.crashlytics.RetrieveEventException;
import com.aliexpress.aer.core.analytics.crashlytics.SaveEventException;
import com.aliexpress.aer.core.analytics.crashlytics.SendEventException;
import com.aliexpress.aer.core.analytics.crashlytics.TrackerInitException;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import s30.C21415i;

/* renamed from: te.b */
/* loaded from: classes.dex */
public final class C21850b {

    /* renamed from: a */
    public static final C21850b f64903a = new C21850b();

    /* renamed from: b */
    public static final Lazy f64904b = LazyKt.lazy(new Function0() { // from class: te.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21850b.m69821b();
        }
    });

    /* renamed from: b */
    public static final C21415i m69821b() {
        return C21415i.m68740b();
    }

    /* renamed from: f */
    public static /* synthetic */ void m69822f(C21850b c21850b, Throwable th2, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            th2 = null;
        }
        if ((i11 & 2) != 0) {
            str = th2 != null ? th2.getMessage() : null;
        }
        c21850b.m69825e(th2, str);
    }

    /* renamed from: c */
    public final C21415i m69823c() {
        return (C21415i) f64904b.getValue();
    }

    /* renamed from: d */
    public final void m69824d(String str) {
        m69826g(new ClearEventException(str, null));
    }

    /* renamed from: e */
    public final void m69825e(Throwable th2, String str) {
        m69826g(new AnalyticsEventGenerationException(str, th2));
    }

    /* renamed from: g */
    public final void m69826g(Exception exc) {
        Log.e("AERAnalytics", exc.getMessage(), exc.getCause());
        AbstractC4882b.m20318f(m69823c(), exc, null, 2, null);
    }

    /* renamed from: h */
    public final void m69827h(String str) {
        m69826g(new MissingAnalyticsDataException(str));
    }

    /* renamed from: i */
    public final void m69828i(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        m69826g(new MissingPvForEventException(message));
    }

    /* renamed from: j */
    public final void m69829j(String str) {
        m69826g(new MissingWidgetDataException(str));
    }

    /* renamed from: k */
    public final void m69830k(String str, Throwable th2) {
        m69826g(new RetrieveEventException(str, th2));
    }

    /* renamed from: l */
    public final void m69831l(String str, Throwable th2) {
        m69826g(new SaveEventException(str, th2));
    }

    /* renamed from: m */
    public final void m69832m(String str, Throwable th2) {
        m69826g(new SendEventException(str, th2));
    }

    /* renamed from: n */
    public final void m69833n(String message, Throwable th2) {
        Intrinsics.checkNotNullParameter(message, "message");
        m69826g(new TrackerInitException(message, th2));
    }
}
