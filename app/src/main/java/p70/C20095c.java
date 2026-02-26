package p70;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.AbstractC2778c;
import androidx.security.crypto.EncryptedSharedPreferences;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p70.c */
/* loaded from: classes4.dex */
public final class C20095c {

    /* renamed from: a */
    public static final C20095c f59003a = new C20095c();

    /* renamed from: b */
    public static final Lazy f59004b = LazyKt.lazy(new Function0() { // from class: p70.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20095c.m64446d();
        }
    });

    /* renamed from: d */
    public static final String m64446d() {
        return AbstractC2778c.m13109c(AbstractC2778c.f9962a);
    }

    /* renamed from: b */
    public final SharedPreferences m64447b(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SharedPreferences sharedPreferencesM13089b = EncryptedSharedPreferences.m13089b("PayEncryptedPreferences", m64448c(), appContext, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM13089b, "create(...)");
        return sharedPreferencesM13089b;
    }

    /* renamed from: c */
    public final String m64448c() {
        return (String) f59004b.getValue();
    }
}
