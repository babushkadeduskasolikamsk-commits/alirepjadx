package wg0;

import android.content.SharedPreferences;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import xf0.InterfaceC22983a;

/* renamed from: wg0.a */
/* loaded from: classes6.dex */
public final class C22755a {

    /* renamed from: a */
    public final SharedPreferences f67610a;

    /* renamed from: b */
    public final InterfaceC22983a f67611b;

    public C22755a(SharedPreferences sharedPreferences, InterfaceC22983a interfaceC22983a) {
        this.f67610a = sharedPreferences;
        this.f67611b = interfaceC22983a;
    }

    /* renamed from: a */
    public final void m72407a(String str) {
        this.f67610a.edit().remove(Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 3)).apply();
    }

    /* renamed from: b */
    public final void m72408b(String str, Long l11) {
        this.f67610a.edit().putLong(Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 3), l11.longValue()).apply();
    }

    /* renamed from: c */
    public final boolean m72409c(String str, long j11, TimeUnit timeUnit) {
        return new Date(timeUnit.toMillis(j11) + this.f67610a.getLong(Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 3), 0L)).before(new Date(this.f67611b.mo72843b()));
    }
}
