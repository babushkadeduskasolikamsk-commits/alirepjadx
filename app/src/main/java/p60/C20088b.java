package p60;

import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import o60.InterfaceC19580c;
import q60.AbstractC20388a;

/* renamed from: p60.b */
/* loaded from: classes4.dex */
public final class C20088b implements Thread.UncaughtExceptionHandler {

    /* renamed from: c */
    public static final a f58996c = new a(null);

    /* renamed from: a */
    public final Thread.UncaughtExceptionHandler f58997a;

    /* renamed from: b */
    public final InterfaceC19580c f58998b;

    /* renamed from: p60.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20088b(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC19580c metricaReporter) {
        Intrinsics.checkNotNullParameter(metricaReporter, "metricaReporter");
        this.f58997a = uncaughtExceptionHandler;
        this.f58998b = metricaReporter;
    }

    /* renamed from: i */
    public static final CharSequence m64431i(StackTraceElement stackTraceElement) {
        String string = stackTraceElement.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: b */
    public final List m64432b(Throwable th2) {
        StackTraceElement stackTraceElement;
        int i11 = 0;
        while (i11 < th2.getStackTrace().length) {
            StackTraceElement stackTraceElement2 = th2.getStackTrace()[i11];
            Intrinsics.checkNotNullExpressionValue(stackTraceElement2, "get(...)");
            if (m64434d(stackTraceElement2)) {
                ArrayList arrayList = new ArrayList();
                do {
                    StackTraceElement stackTraceElement3 = th2.getStackTrace()[i11];
                    Intrinsics.checkNotNullExpressionValue(stackTraceElement3, "get(...)");
                    arrayList.add(stackTraceElement3);
                    i11++;
                    if (i11 >= th2.getStackTrace().length) {
                        break;
                    }
                    stackTraceElement = th2.getStackTrace()[i11];
                    Intrinsics.checkNotNullExpressionValue(stackTraceElement, "get(...)");
                } while (m64434d(stackTraceElement));
                return arrayList;
            }
            i11++;
        }
        return CollectionsKt.emptyList();
    }

    /* renamed from: c */
    public final boolean m64433c(Throwable th2) {
        while (th2 != null) {
            if (m64437g(th2) && !m64436f(th2)) {
                return true;
            }
            Throwable cause = th2.getCause();
            th2 = !Intrinsics.areEqual(cause, th2) ? cause : null;
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m64434d(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        return StringsKt.startsWith$default(className, "com.yandex.pay.", false, 2, (Object) null);
    }

    /* renamed from: e */
    public final boolean m64435e(StackTraceElement stackTraceElement) {
        return Intrinsics.areEqual(stackTraceElement.getClassName(), "com.yandex.pay.core.analytics.api.crashmetrica.MerchantCallback");
    }

    /* renamed from: f */
    public final boolean m64436f(Throwable th2) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
        if (stackTraceElement == null || m64434d(stackTraceElement)) {
            return false;
        }
        List listM64432b = m64432b(th2);
        if ((listM64432b instanceof Collection) && listM64432b.isEmpty()) {
            return false;
        }
        Iterator it = listM64432b.iterator();
        while (it.hasNext()) {
            if (m64435e((StackTraceElement) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m64437g(Throwable th2) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        for (StackTraceElement stackTraceElement : stackTrace) {
            Intrinsics.checkNotNull(stackTraceElement);
            if (m64434d(stackTraceElement)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final void m64438h(Throwable th2, Throwable th3) {
        InterfaceC19580c interfaceC19580c = this.f58998b;
        AbstractC20388a.b bVar = new AbstractC20388a.b(th2, "Failed to process an uncaught exception", null, 4, null);
        StackTraceElement[] stackTrace = th3.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        interfaceC19580c.mo62152c(bVar, MapsKt.mapOf(TuplesKt.m57998to("uncaught_exception_stacktrace", ArraysKt.joinToString$default(stackTrace, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: p60.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20088b.m64431i((StackTraceElement) obj);
            }
        }, 30, (Object) null))));
        this.f58998b.mo62150a(th3);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable throwable) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        try {
            try {
                if (m64433c(throwable)) {
                    this.f58998b.mo62150a(throwable);
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f58997a;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, throwable);
                }
            } catch (Exception e11) {
                m64438h(e11, throwable);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f58997a;
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(thread, throwable);
                }
            }
        } catch (Throwable th2) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = this.f58997a;
            if (uncaughtExceptionHandler3 != null) {
                uncaughtExceptionHandler3.uncaughtException(thread, throwable);
            }
            throw th2;
        }
    }
}
