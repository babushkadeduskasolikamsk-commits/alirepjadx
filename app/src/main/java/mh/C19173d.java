package mh;

import android.content.pm.PackageInfo;
import com.aliexpress.aer.legacy.channel.C5634f;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import mh.C19173d;

/* renamed from: mh.d */
/* loaded from: classes.dex */
public final class C19173d {

    /* renamed from: a */
    public static final C19173d f55896a = new C19173d();

    /* renamed from: b */
    public static String f55897b = "AliexpressRuBuyer";

    /* renamed from: mh.d$a */
    public static final class a {

        /* renamed from: a */
        public static final a f55898a = new a();

        /* renamed from: b */
        public static final Lazy f55899b = LazyKt.lazy(new Function0() { // from class: mh.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C19173d.a.m61468h());
            }
        });

        /* renamed from: c */
        public static final Lazy f55900c = LazyKt.lazy(new Function0() { // from class: mh.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C19173d.a.m61469i();
            }
        });

        /* renamed from: d */
        public static final Lazy f55901d = LazyKt.lazy(new Function0() { // from class: mh.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C19173d.a.m61467g();
            }
        });

        /* renamed from: g */
        public static final String m61467g() {
            return AbstractC8160a.m30717b().getPackageName();
        }

        /* renamed from: h */
        public static final int m61468h() {
            PackageInfo packageInfoM61470d = f55898a.m61470d();
            if (packageInfoM61470d != null) {
                return packageInfoM61470d.versionCode;
            }
            return 0;
        }

        /* renamed from: i */
        public static final String m61469i() {
            PackageInfo packageInfoM61470d = f55898a.m61470d();
            if (packageInfoM61470d != null) {
                return packageInfoM61470d.versionName;
            }
            return null;
        }

        /* renamed from: d */
        public final PackageInfo m61470d() {
            try {
                return AbstractC8160a.m30717b().getPackageManager().getPackageInfo(AbstractC8160a.m30717b().getPackageName(), 0);
            } catch (Throwable unused) {
                return null;
            }
        }

        /* renamed from: e */
        public final int m61471e() {
            return ((Number) f55899b.getValue()).intValue();
        }

        /* renamed from: f */
        public final String m61472f() {
            return (String) f55900c.getValue();
        }
    }

    /* renamed from: a */
    public final String m61463a() {
        return C5634f.m22659d(AbstractC8160a.m30717b()).mo22661e() + "@" + f55897b + "_Android_" + a.f55898a.m61472f();
    }
}
