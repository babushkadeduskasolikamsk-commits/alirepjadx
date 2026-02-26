package se;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: se.e */
/* loaded from: classes.dex */
public abstract class AbstractC21523e {

    /* renamed from: a */
    public final Context f63781a;

    /* renamed from: b */
    public final String f63782b;

    /* renamed from: c */
    public final Lazy f63783c;

    public AbstractC21523e(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.f63781a = context;
        this.f63782b = fileName;
        this.f63783c = LazyKt.lazy(new Function0() { // from class: se.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC21523e.m69063l(this.f63779a);
            }
        });
    }

    /* renamed from: g */
    public static final String m69062g(String str, SharedPreferences get) {
        Intrinsics.checkNotNullParameter(get, "$this$get");
        return get.getString(str, null);
    }

    /* renamed from: l */
    public static final SharedPreferences m69063l(AbstractC21523e abstractC21523e) {
        return abstractC21523e.m69065d();
    }

    /* renamed from: c */
    public final void m69064c() {
        SharedPreferences sharedPreferencesM69068i = m69068i();
        if (sharedPreferencesM69068i == null) {
            return;
        }
        sharedPreferencesM69068i.edit().clear().apply();
    }

    /* renamed from: d */
    public final SharedPreferences m69065d() {
        return this.f63781a.getSharedPreferences(this.f63782b, 0);
    }

    /* renamed from: e */
    public final Object m69066e(Function1 function1) {
        SharedPreferences sharedPreferencesM69068i = m69068i();
        if (sharedPreferencesM69068i == null) {
            return null;
        }
        return function1.invoke(sharedPreferencesM69068i);
    }

    /* renamed from: f */
    public final String m69067f(final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return (String) m69066e(new Function1() { // from class: se.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC21523e.m69062g(id2, (SharedPreferences) obj);
            }
        });
    }

    /* renamed from: h */
    public abstract boolean mo20540h();

    /* renamed from: i */
    public final SharedPreferences m69068i() {
        return (SharedPreferences) this.f63783c.getValue();
    }

    /* renamed from: j */
    public final String m69069j(String str) {
        return m69070k(str);
    }

    /* renamed from: k */
    public final String m69070k(String str) {
        SharedPreferences sharedPreferencesM69068i;
        if (!mo20540h() || (sharedPreferencesM69068i = m69068i()) == null) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sharedPreferencesM69068i.edit().putString(string, str).apply();
        return string;
    }
}
