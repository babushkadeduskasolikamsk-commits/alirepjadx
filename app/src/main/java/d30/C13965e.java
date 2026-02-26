package d30;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.crypto.tink.proto.C11817a;
import j30.C17422t;
import java.io.IOException;
import k30.AbstractC17665k;
import x20.InterfaceC22890m;

/* renamed from: d30.e */
/* loaded from: classes.dex */
public final class C13965e implements InterfaceC22890m {

    /* renamed from: a */
    public final SharedPreferences.Editor f41441a;

    /* renamed from: b */
    public final String f41442b;

    public C13965e(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f41442b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f41441a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f41441a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // x20.InterfaceC22890m
    /* renamed from: a */
    public void mo49461a(C11817a c11817a) throws IOException {
        if (!this.f41441a.putString(this.f41442b, AbstractC17665k.m57566b(c11817a.mo42311a())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // x20.InterfaceC22890m
    /* renamed from: b */
    public void mo49462b(C17422t c17422t) throws IOException {
        if (!this.f41441a.putString(this.f41442b, AbstractC17665k.m57566b(c17422t.mo42311a())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
