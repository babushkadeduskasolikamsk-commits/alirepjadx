package p787yn;

import android.os.Build;
import b40.AbstractC3287a;
import com.aliexpress.aer.webview.analytics.trace.WebPageTraceException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import q40.C20364a;

/* renamed from: yn.g */
/* loaded from: classes4.dex */
public final class C23250g {

    /* renamed from: a */
    public final String f69253a;

    /* renamed from: b */
    public final Map f69254b;

    public C23250g(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f69253a = name;
        this.f69254b = new LinkedHashMap();
    }

    /* renamed from: h */
    public static final Unit m73606h(C23250g c23250g, String str, String str2, Integer num) {
        C23244a c23244a = (C23244a) c23250g.f69254b.get(str);
        if (c23244a == null && (c23244a = (C23244a) c23250g.f69254b.get(str2)) == null) {
            return Unit.INSTANCE;
        }
        c23244a.m73598c(num);
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    public static final Unit m73607i(Boolean bool, String str, C23250g c23250g, String str2, Integer num) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) || str == null) {
            return Unit.INSTANCE;
        }
        if (Build.VERSION.SDK_INT < 23) {
            return Unit.INSTANCE;
        }
        c23250g.m73611f(str2, str, num);
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public static final Unit m73608k(String str, String str2, C23250g c23250g) {
        if (str == null) {
            if (str2 == null) {
                return Unit.INSTANCE;
            }
            str = str2;
        }
        C23244a c23244a = (C23244a) c23250g.f69254b.get(str);
        if (c23244a == null) {
            return Unit.INSTANCE;
        }
        c23244a.m73596a();
        c23250g.f69254b.remove(str);
        return Unit.INSTANCE;
    }

    /* renamed from: m */
    public static final Unit m73609m(Boolean bool, String str, C23250g c23250g, String str2, String str3) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) || str == null) {
            return Unit.INSTANCE;
        }
        C23244a c23244a = (C23244a) c23250g.f69254b.get(str);
        if (c23244a == null && (c23244a = (C23244a) c23250g.f69254b.get(str2)) == null) {
            return Unit.INSTANCE;
        }
        c23244a.m73599d(str3);
        return Unit.INSTANCE;
    }

    /* renamed from: o */
    public static final Unit m73610o(Boolean bool, String str, C23250g c23250g) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) || str == null) {
            return Unit.INSTANCE;
        }
        C23244a c23244a = (C23244a) c23250g.f69254b.get(str);
        if (c23244a == null) {
            c23244a = new C23244a(c23250g.f69253a, str);
            c23250g.f69254b.put(str, c23244a);
        }
        c23244a.m73600e();
        return Unit.INSTANCE;
    }

    /* renamed from: f */
    public final Object m73611f(final String str, final String str2, final Integer num) {
        return m73616p(new Function0() { // from class: yn.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23250g.m73606h(this.f69244a, str2, str, num);
            }
        });
    }

    /* renamed from: g */
    public final Object m73612g(final String str, final Boolean bool, final String str2, final Integer num) {
        return m73616p(new Function0() { // from class: yn.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23250g.m73607i(bool, str2, this, str, num);
            }
        });
    }

    /* renamed from: j */
    public final Object m73613j(final String str, final String str2) {
        return m73616p(new Function0() { // from class: yn.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23250g.m73608k(str2, str, this);
            }
        });
    }

    /* renamed from: l */
    public final Object m73614l(final String str, final Boolean bool, final String str2, final String str3) {
        return m73616p(new Function0() { // from class: yn.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23250g.m73609m(bool, str2, this, str, str3);
            }
        });
    }

    /* renamed from: n */
    public final Object m73615n(final Boolean bool, final String str) {
        return m73616p(new Function0() { // from class: yn.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23250g.m73610o(bool, str, this);
            }
        });
    }

    /* renamed from: p */
    public final Object m73616p(Function0 function0) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(function0.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            AbstractC3287a.m14929a(C20364a.f59966a).m68743e(new WebPageTraceException(thM74320exceptionOrNullimpl));
        }
        return objM74317constructorimpl;
    }
}
