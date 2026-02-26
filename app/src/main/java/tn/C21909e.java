package tn;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.aer.search.params.C7472a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import sn.C21581b;

/* renamed from: tn.e */
/* loaded from: classes4.dex */
public final class C21909e {

    /* renamed from: a */
    public final Context f65234a;

    /* renamed from: b */
    public final Lazy f65235b;

    public C21909e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f65234a = context;
        this.f65235b = LazyKt.lazy(new Function0() { // from class: tn.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21909e.m69964g(this.f65233a);
            }
        });
    }

    /* renamed from: g */
    public static final SharedPreferences m69964g(C21909e c21909e) {
        return c21909e.f65234a.getSharedPreferences("SearchPreferences", 0);
    }

    /* renamed from: b */
    public final String m69965b() {
        return m69966c().getString("enableMainSwitcher", null);
    }

    /* renamed from: c */
    public final SharedPreferences m69966c() {
        return (SharedPreferences) this.f65235b.getValue();
    }

    /* renamed from: d */
    public final String m69967d() {
        return m69966c().getString("viewStyle", null);
    }

    /* renamed from: e */
    public final Map m69968e(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C7472a c7472a = new C7472a();
        c7472a.m28377p(params, m69969f(params));
        String strM69960a = AbstractC21906b.m69960a(params, "rapidFilters");
        if (strM69960a != null && strM69960a.length() != 0) {
            c7472a.m28363b("selectedSwitches", strM69960a);
        }
        String strM69965b = m69965b();
        String strM69967d = m69967d();
        if (strM69967d != null) {
            c7472a.m28363b("viewStyle", strM69967d);
        }
        if (strM69965b != null) {
            c7472a.m28363b("selectedSwitches", strM69965b);
        }
        return c7472a.m28365d().m28355a();
    }

    /* renamed from: f */
    public final C21581b m69969f(Map map) {
        String strM69960a = AbstractC21906b.m69960a(map, "keywords");
        if (strM69960a == null && (strM69960a = AbstractC21906b.m69960a(map, "q")) == null && (strM69960a = AbstractC21906b.m69960a(map, "query")) == null) {
            strM69960a = AbstractC21906b.m69960a(map, "SearchText");
        }
        String strM69960a2 = AbstractC21906b.m69960a(map, "searchVariant");
        if (strM69960a == null) {
            strM69960a = "";
        }
        return new C21581b(strM69960a, strM69960a2);
    }
}
