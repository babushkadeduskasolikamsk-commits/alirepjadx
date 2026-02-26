package ea0;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ea0.h */
/* loaded from: classes3.dex */
public final class C14208h {

    /* renamed from: g */
    public static final c f41983g = new c(null);

    /* renamed from: a */
    public final b f41984a;

    /* renamed from: b */
    public final a f41985b;

    /* renamed from: c */
    public final int f41986c;

    /* renamed from: d */
    public final String f41987d;

    /* renamed from: e */
    public final Function1[] f41988e;

    /* renamed from: f */
    public final Object f41989f;

    /* renamed from: ea0.h$a */
    public interface a {
        /* renamed from: a */
        Object mo50244a(Object obj);
    }

    /* renamed from: ea0.h$b */
    public static abstract class b {
        /* renamed from: a */
        public abstract void mo50231a(int i11, String str, String str2, Throwable th2, Object obj);
    }

    /* renamed from: ea0.h$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C14208h m50255a(b collector, a accumulatorFactory, int i11, String str, Function1 function1, Function1 function12) {
            Intrinsics.checkNotNullParameter(collector, "collector");
            Intrinsics.checkNotNullParameter(accumulatorFactory, "accumulatorFactory");
            Object objMo50244a = null;
            Function1[] function1Arr = function1 != null ? new Function1[]{function1} : null;
            if (function12 != null) {
                objMo50244a = accumulatorFactory.mo50244a(null);
                function12.invoke(objMo50244a);
            }
            return new C14208h(collector, accumulatorFactory, i11, str, function1Arr, objMo50244a, null);
        }

        public c() {
        }
    }

    public /* synthetic */ C14208h(b bVar, a aVar, int i11, String str, Function1[] function1Arr, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, aVar, i11, str, function1Arr, obj);
    }

    /* renamed from: b */
    public static /* synthetic */ C14208h m50246b(C14208h c14208h, String str, Function1 function1, Function1 function12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        if ((i11 & 4) != 0) {
            function12 = null;
        }
        return c14208h.m50250a(str, function1, function12);
    }

    /* renamed from: e */
    public static /* synthetic */ void m50247e(C14208h c14208h, String str, String str2, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = c14208h.f41987d;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        c14208h.m50252d(str, str2, function1);
    }

    /* renamed from: g */
    public static /* synthetic */ void m50248g(C14208h c14208h, String str, String str2, Throwable th2, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        if ((i11 & 2) != 0) {
            str2 = c14208h.f41987d;
        }
        if ((i11 & 4) != 0) {
            th2 = null;
        }
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        c14208h.m50253f(str, str2, th2, function1);
    }

    /* renamed from: i */
    public static /* synthetic */ void m50249i(C14208h c14208h, int i11, String str, String str2, Throwable th2, Function1 function1, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            str = "";
        }
        String str3 = str;
        if ((i12 & 4) != 0) {
            str2 = c14208h.f41987d;
        }
        c14208h.m50254h(i11, str3, str2, (i12 & 8) != 0 ? null : th2, (i12 & 16) != 0 ? null : function1);
    }

    /* renamed from: a */
    public final C14208h m50250a(String str, Function1 function1, Function1 function12) {
        Function1[] function1Arr;
        Object objMo50244a;
        b bVar = this.f41984a;
        a aVar = this.f41985b;
        int i11 = this.f41986c;
        if (str == null) {
            str = this.f41987d;
        }
        String str2 = str;
        if (function1 != null) {
            Function1[] function1Arr2 = this.f41988e;
            if (function1Arr2 == null) {
                function1Arr2 = new Function1[0];
            }
            function1Arr = (Function1[]) ArraysKt.plus(function1Arr2, function1);
        } else {
            function1Arr = this.f41988e;
        }
        Function1[] function1Arr3 = function1Arr;
        if (function12 != null) {
            objMo50244a = this.f41985b.mo50244a(this.f41989f);
            function12.invoke(objMo50244a);
        } else {
            objMo50244a = this.f41989f;
        }
        return new C14208h(bVar, aVar, i11, str2, function1Arr3, objMo50244a);
    }

    /* renamed from: c */
    public final Object m50251c() {
        Object obj = this.f41989f;
        return obj == null ? this.f41985b.mo50244a(null) : obj;
    }

    /* renamed from: d */
    public final void m50252d(String message, String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(message, "message");
        m50254h(4, message, str, null, function1);
    }

    /* renamed from: f */
    public final void m50253f(String message, String str, Throwable th2, Function1 function1) {
        Intrinsics.checkNotNullParameter(message, "message");
        m50254h(2, message, str, th2, function1);
    }

    /* renamed from: h */
    public final void m50254h(int i11, String message, String str, Throwable th2, Function1 function1) {
        Intrinsics.checkNotNullParameter(message, "message");
        if ((this.f41986c & i11) != 0) {
            Object objMo50244a = this.f41985b.mo50244a(this.f41989f);
            Function1[] function1Arr = this.f41988e;
            if (function1Arr != null) {
                for (Function1 function12 : function1Arr) {
                    function12.invoke(objMo50244a);
                }
            }
            if (function1 != null) {
                function1.invoke(objMo50244a);
            }
            this.f41984a.mo50231a(i11, str, message, th2, objMo50244a);
        }
    }

    public C14208h(b bVar, a aVar, int i11, String str, Function1[] function1Arr, Object obj) {
        this.f41984a = bVar;
        this.f41985b = aVar;
        this.f41986c = i11;
        this.f41987d = str;
        this.f41988e = function1Arr;
        this.f41989f = obj;
    }
}
