package p016ah;

import android.content.SharedPreferences;
import com.aliexpress.aer.core.network.shared.environment.data.Environment;
import com.aliexpress.service.app.AbstractC8160a;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ah.b */
/* loaded from: classes.dex */
public final class C0234b {

    /* renamed from: a */
    public static final C0234b f584a = new C0234b();

    /* renamed from: b */
    public static final Environment f585b = Environment.PROD;

    /* renamed from: c */
    public static final Lazy f586c = LazyKt.lazy(new Function0() { // from class: ah.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C0234b.m768d();
        }
    });

    /* renamed from: d */
    public static final Set f587d = new LinkedHashSet();

    /* renamed from: d */
    public static final SharedPreferences m768d() {
        return AbstractC8160a.m30717b().getSharedPreferences("environment_prefs", 0);
    }

    /* renamed from: b */
    public final Environment m769b() {
        String string = m770c().getString("env_type", null);
        if (string == null) {
            string = f585b.name();
        }
        return Environment.valueOf(string);
    }

    /* renamed from: c */
    public final SharedPreferences m770c() {
        Object value = f586c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }
}
