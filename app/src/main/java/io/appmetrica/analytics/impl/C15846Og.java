package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Og */
/* loaded from: classes6.dex */
public final class C15846Og extends AbstractC16534qg {

    /* renamed from: b */
    public final C15868Pe f46637b;

    /* renamed from: c */
    public final C16741yn f46638c;

    /* renamed from: d */
    public final SafePackageManager f46639d;

    /* renamed from: e */
    public final TimeProvider f46640e;

    public C15846Og(@NonNull C16348j5 c16348j5) {
        this(c16348j5, c16348j5.m55008u(), C16278ga.m54855h().m54872q(), new SafePackageManager(), new SystemTimeProvider());
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        C16348j5 c16348j5 = this.f48404a;
        if (this.f46638c.m55605d()) {
            return false;
        }
        C15954T5 c15954t5M54250a = ((C15798Mg) c16348j5.f47963l.m55468a()).f46523f ? C15954T5.m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_APP_UPDATE) : C15954T5.m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_INIT);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appInstaller", (String) WrapUtils.getOrDefault(this.f46639d.getInstallerPackageName(c16348j5.f47952a, c16348j5.f47953b.f47412a), ""));
            C15868Pe c15868Pe = this.f46637b;
            c15868Pe.f46500h.mo53630a(c15868Pe.f46493a);
            jSONObject.put("preloadInfo", ((C15796Me) c15868Pe.m54008c()).m54016b());
        } catch (Throwable unused) {
        }
        c15954t5M54250a.setValue(jSONObject.toString());
        C16327i9 c16327i9 = c16348j5.f47966o;
        c16327i9.m54955a(c15954t5M54250a, C16064Xj.m54448a(c16327i9.f47893c.m54452b(c15954t5M54250a), c15954t5M54250a.f46875i));
        C16741yn c16741yn = this.f46638c;
        synchronized (c16741yn) {
            C16766zn c16766zn = c16741yn.f48915a;
            c16766zn.m55624a(c16766zn.m55623a().put("init_event_done", true));
        }
        this.f46638c.m55597a(this.f46640e.currentTimeMillis());
        return false;
    }

    public C15846Og(C16348j5 c16348j5, C16741yn c16741yn, C15868Pe c15868Pe, SafePackageManager safePackageManager, SystemTimeProvider systemTimeProvider) {
        super(c16348j5);
        this.f46638c = c16741yn;
        this.f46637b = c15868Pe;
        this.f46639d = safePackageManager;
        this.f46640e = systemTimeProvider;
    }
}
