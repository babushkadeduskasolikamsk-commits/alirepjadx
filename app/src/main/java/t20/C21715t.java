package t20;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

/* renamed from: t20.t */
/* loaded from: classes.dex */
public final class C21715t {

    /* renamed from: a */
    public final Context f64118a;

    public C21715t(Context context) {
        this.f64118a = context;
    }

    /* renamed from: a */
    public final Set m69514a() {
        Set<String> hashSet;
        synchronized (C21715t.class) {
            try {
                hashSet = m69516c().getStringSet("modules_to_uninstall_if_emulated", new HashSet());
            } catch (Exception unused) {
                hashSet = new HashSet<>();
            }
            if (hashSet == null) {
                hashSet = new HashSet<>();
            }
        }
        return hashSet;
    }

    /* renamed from: b */
    public final void m69515b() {
        synchronized (C21715t.class) {
            m69516c().edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();
        }
    }

    /* renamed from: c */
    public final SharedPreferences m69516c() {
        return this.f64118a.getSharedPreferences("playcore_split_install_internal", 0);
    }
}
