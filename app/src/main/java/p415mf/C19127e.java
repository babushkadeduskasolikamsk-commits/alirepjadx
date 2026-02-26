package p415mf;

import android.content.SharedPreferences;
import androidx.preference.AbstractC2442b;
import com.aliexpress.aer.core.feature.extractor.InterfaceC4874d;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p390lf.C18920b;
import p390lf.InterfaceC18919a;

/* renamed from: mf.e */
/* loaded from: classes.dex */
public final class C19127e implements InterfaceC19124b {

    /* renamed from: c */
    public static final a f55828c = new a(null);

    /* renamed from: d */
    public static final Lazy f55829d = LazyKt.lazy(new Function0() { // from class: mf.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C19127e.m61454d();
        }
    });

    /* renamed from: a */
    public final InterfaceC4874d f55830a;

    /* renamed from: b */
    public final InterfaceC18919a f55831b;

    /* renamed from: mf.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final String m61456b(String str) {
            return m61457c().getString(m61458d(str), null);
        }

        /* renamed from: c */
        public final SharedPreferences m61457c() {
            return (SharedPreferences) C19127e.f55829d.getValue();
        }

        /* renamed from: d */
        public final String m61458d(String str) {
            return str + "_toggle_forced";
        }

        public a() {
        }
    }

    public C19127e(InterfaceC4874d extractor, InterfaceC18919a converter) {
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.f55830a = extractor;
        this.f55831b = converter;
    }

    /* renamed from: d */
    public static final SharedPreferences m61454d() {
        return AbstractC2442b.m11462a(AbstractC8160a.m30717b());
    }

    @Override // p415mf.InterfaceC19124b
    /* renamed from: a */
    public Object mo61450a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strM61456b = f55828c.m61456b(key);
        if (strM61456b != null) {
            return this.f55830a.get(strM61456b);
        }
        return null;
    }

    public /* synthetic */ C19127e(InterfaceC4874d interfaceC4874d, InterfaceC18919a interfaceC18919a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC4874d, (i11 & 2) != 0 ? C18920b.f55252a : interfaceC18919a);
    }
}
