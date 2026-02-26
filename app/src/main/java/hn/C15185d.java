package hn;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.aliexpress.aer.search.params.C7472a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import sn.C21581b;

/* renamed from: hn.d */
/* loaded from: classes4.dex */
public final class C15185d {

    /* renamed from: a */
    public final Context f44878a;

    /* renamed from: b */
    public final Lazy f44879b;

    public C15185d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44878a = context;
        this.f44879b = LazyKt.lazy(new Function0() { // from class: hn.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C15185d.m52982g(this.f44877a);
            }
        });
    }

    /* renamed from: g */
    public static final SharedPreferences m52982g(C15185d c15185d) {
        return c15185d.f44878a.getSharedPreferences("SearchPreferences", 0);
    }

    /* renamed from: b */
    public final String m52983b() {
        return m52984c().getString("enableMainSwitcher", null);
    }

    /* renamed from: c */
    public final SharedPreferences m52984c() {
        return (SharedPreferences) this.f44879b.getValue();
    }

    /* renamed from: d */
    public final String m52985d() {
        return m52984c().getString("viewStyle", null);
    }

    /* renamed from: e */
    public final Map m52986e(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C7472a c7472a = new C7472a();
        c7472a.m28376o(bundle, m52987f(bundle));
        String string = bundle.getString("rapidFilters");
        if (string != null && string.length() != 0) {
            c7472a.m28363b("selectedSwitches", string);
        }
        String strM52983b = m52983b();
        String strM52985d = m52985d();
        if (strM52985d != null) {
            c7472a.m28363b("viewStyle", strM52985d);
        }
        if (strM52983b != null) {
            c7472a.m28363b("selectedSwitches", strM52983b);
        }
        return c7472a.m28365d().m28355a();
    }

    /* renamed from: f */
    public final C21581b m52987f(Bundle bundle) {
        String string = bundle.getString("keywords");
        if (string == null && (string = bundle.getString("q")) == null && (string = bundle.getString("query")) == null) {
            string = bundle.getString("SearchText");
        }
        String string2 = bundle.getString("searchVariant");
        if (string == null) {
            string = "";
        }
        return new C21581b(string, string2);
    }
}
