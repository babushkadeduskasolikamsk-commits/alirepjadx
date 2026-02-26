package p248go;

import android.util.Log;
import b40.AbstractC3287a;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import q40.C20364a;

/* renamed from: go.a */
/* loaded from: classes4.dex */
public final class C14936a {

    /* renamed from: a */
    public final Function0 f44091a;

    public C14936a(Function0 getCurrentUrl) {
        Intrinsics.checkNotNullParameter(getCurrentUrl, "getCurrentUrl");
        this.f44091a = getCurrentUrl;
    }

    /* renamed from: a */
    public final void m52290a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (C17759a.m57869w()) {
            AbstractC3287a.m14929a(C20364a.f59966a).m68742d(message);
        }
    }

    /* renamed from: b */
    public final void m52291b(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Log.e("AERWebView", "", exception);
        AbstractC4882b.m20318f(AbstractC3287a.m14929a(C20364a.f59966a), exception, null, 2, null);
    }

    /* renamed from: c */
    public final void m52292c(String message, Exception exception) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Log.e("AERWebView", message, exception);
        AbstractC4882b.m20318f(AbstractC3287a.m14929a(C20364a.f59966a), new Exception(message, exception), null, 2, null);
    }

    /* renamed from: d */
    public final void m52293d(Function1 exceptionCreator) {
        Intrinsics.checkNotNullParameter(exceptionCreator, "exceptionCreator");
        m52291b((Exception) exceptionCreator.invoke(this.f44091a.invoke()));
    }

    /* renamed from: e */
    public final void m52294e(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC3287a.m14929a(C20364a.f59966a).m68750l(name, value);
    }
}
