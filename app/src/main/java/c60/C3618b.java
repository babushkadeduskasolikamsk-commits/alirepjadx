package c60;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: c60.b */
/* loaded from: classes5.dex */
public class C3618b implements InterfaceC3617a {

    /* renamed from: a */
    public final SharedPreferences f12430a;

    public C3618b(Context context, String str) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        this.f12430a = context.getSharedPreferences(str, 0);
    }

    @Override // c60.InterfaceC3617a
    /* renamed from: a */
    public boolean mo15753a(SharedPreferences.Editor editor) {
        editor.apply();
        return true;
    }

    @Override // c60.InterfaceC3617a
    public SharedPreferences.Editor edit() {
        return this.f12430a.edit();
    }

    @Override // c60.InterfaceC3617a
    public SharedPreferences get() {
        return this.f12430a;
    }
}
