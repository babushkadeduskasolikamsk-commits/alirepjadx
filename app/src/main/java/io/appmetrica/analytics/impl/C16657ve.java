package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.ve */
/* loaded from: classes6.dex */
public final class C16657ve extends AbstractC16156bd implements InterfaceC15558Cn {

    /* renamed from: d */
    public static final C16632ue f48766d = new C16632ue("LOCATION_TRACKING_ENABLED", null);

    /* renamed from: e */
    public static final C16632ue f48767e = new C16632ue("PREF_KEY_OFFSET", null);

    /* renamed from: f */
    public static final C16632ue f48768f = new C16632ue("UNCHECKED_TIME", null);

    /* renamed from: g */
    public static final C16632ue f48769g = new C16632ue("STATISTICS_RESTRICTED_IN_MAIN", null);

    /* renamed from: h */
    public static final C16632ue f48770h = new C16632ue("LAST_IDENTITY_LIGHT_SEND_TIME", null);

    /* renamed from: i */
    public static final C16632ue f48771i = new C16632ue("NEXT_REPORT_SEND_ATTEMPT_NUMBER", null);

    /* renamed from: j */
    public static final C16632ue f48772j = new C16632ue("NEXT_LOCATION_SEND_ATTEMPT_NUMBER", null);

    /* renamed from: k */
    public static final C16632ue f48773k = new C16632ue("NEXT_STARTUP_SEND_ATTEMPT_NUMBER", null);

    /* renamed from: l */
    public static final C16632ue f48774l = new C16632ue("LAST_REPORT_SEND_ATTEMPT_TIME", null);

    /* renamed from: m */
    public static final C16632ue f48775m = new C16632ue("LAST_LOCATION_SEND_ATTEMPT_TIME", null);

    /* renamed from: n */
    public static final C16632ue f48776n = new C16632ue("LAST_STARTUP_SEND_ATTEMPT_TIME", null);

    /* renamed from: o */
    public static final C16632ue f48777o = new C16632ue("SATELLITE_PRELOAD_INFO_CHECKED", null);

    /* renamed from: p */
    public static final C16632ue f48778p = new C16632ue("SATELLITE_CLIDS_CHECKED", null);

    /* renamed from: q */
    public static final C16632ue f48779q = new C16632ue("VITAL_DATA", null);

    /* renamed from: r */
    public static final C16632ue f48780r = new C16632ue("LAST_KOTLIN_VERSION_SEND_TIME", null);

    public C16657ve(InterfaceC15495Aa interfaceC15495Aa) {
        super(interfaceC15495Aa);
    }

    /* renamed from: a */
    public final long m55507a(int i11) {
        return this.f48618a.getLong(f48767e.f48697b, i11);
    }

    /* renamed from: b */
    public final C16657ve m55514b(boolean z11) {
        return (C16657ve) m55440b(f48769g.f48697b, z11);
    }

    /* renamed from: c */
    public final C16657ve m55516c(boolean z11) {
        return (C16657ve) m55440b(f48768f.f48697b, z11);
    }

    /* renamed from: d */
    public final void m55519d(boolean z11) {
        m55440b(f48766d.f48697b, z11).m55441b();
    }

    /* renamed from: e */
    public final boolean m55520e() {
        return this.f48618a.getBoolean(f48766d.f48697b, false);
    }

    /* renamed from: f */
    public final long m55521f() {
        return this.f48618a.getLong(f48780r.f48697b, 0L);
    }

    /* renamed from: g */
    public final C16657ve m55522g() {
        return (C16657ve) m55440b(f48778p.f48697b, true);
    }

    /* renamed from: h */
    public final C16657ve m55523h() {
        return (C16657ve) m55440b(f48777o.f48697b, true);
    }

    /* renamed from: i */
    public final boolean m55524i() {
        return this.f48618a.getBoolean(f48777o.f48697b, false);
    }

    /* renamed from: j */
    public final boolean m55525j() {
        return this.f48618a.getBoolean(f48778p.f48697b, false);
    }

    /* renamed from: a */
    public final boolean m55510a(boolean z11) {
        return this.f48618a.getBoolean(f48768f.f48697b, z11);
    }

    /* renamed from: b */
    public final C16657ve m55511b(long j11) {
        return (C16657ve) m55438b(f48770h.f48697b, j11);
    }

    /* renamed from: c */
    public final C16657ve m55515c(long j11) {
        return (C16657ve) m55438b(f48780r.f48697b, j11);
    }

    /* renamed from: d */
    public final C16657ve m55517d(long j11) {
        return (C16657ve) m55438b(f48767e.f48697b, j11);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16156bd
    @NonNull
    /* renamed from: f */
    public final String mo54637f(@NonNull String str) {
        return new C16632ue(str, null).f48697b;
    }

    /* renamed from: a */
    public final long m55508a(long j11) {
        return this.f48618a.getLong(f48770h.f48697b, j11);
    }

    /* renamed from: b */
    public final C16657ve m55512b(@NonNull EnumC16531qd enumC16531qd, int i11) {
        C16632ue c16632ue;
        int iOrdinal = enumC16531qd.ordinal();
        if (iOrdinal == 0) {
            c16632ue = f48771i;
        } else if (iOrdinal != 1) {
            c16632ue = iOrdinal != 2 ? null : f48773k;
        } else {
            c16632ue = f48772j;
        }
        return c16632ue != null ? (C16657ve) m55437b(c16632ue.f48697b, i11) : this;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16607te
    @NonNull
    /* renamed from: c */
    public final Set<String> mo55381c() {
        return this.f48618a.mo53636a();
    }

    @Nullable
    /* renamed from: d */
    public final Boolean m55518d() {
        C16632ue c16632ue = f48769g;
        if (!this.f48618a.mo53637a(c16632ue.f48697b)) {
            return null;
        }
        return Boolean.valueOf(this.f48618a.getBoolean(c16632ue.f48697b, true));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15558Cn
    @Nullable
    /* renamed from: a */
    public final String mo53723a() {
        return this.f48618a.getString(f48779q.f48697b, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15558Cn
    /* renamed from: a */
    public final void mo53724a(@NonNull String str) {
        m55439b(f48779q.f48697b, str).m55441b();
    }

    /* renamed from: b */
    public final C16657ve m55513b(@NonNull EnumC16531qd enumC16531qd, long j11) {
        C16632ue c16632ue;
        int iOrdinal = enumC16531qd.ordinal();
        if (iOrdinal == 0) {
            c16632ue = f48774l;
        } else if (iOrdinal != 1) {
            c16632ue = iOrdinal != 2 ? null : f48776n;
        } else {
            c16632ue = f48775m;
        }
        return c16632ue != null ? (C16657ve) m55438b(c16632ue.f48697b, j11) : this;
    }

    /* renamed from: a */
    public final int m55506a(@NonNull EnumC16531qd enumC16531qd, int i11) {
        C16632ue c16632ue;
        int iOrdinal = enumC16531qd.ordinal();
        if (iOrdinal == 0) {
            c16632ue = f48771i;
        } else if (iOrdinal != 1) {
            c16632ue = iOrdinal != 2 ? null : f48773k;
        } else {
            c16632ue = f48772j;
        }
        if (c16632ue == null) {
            return i11;
        }
        return this.f48618a.getInt(c16632ue.f48697b, i11);
    }

    /* renamed from: a */
    public final long m55509a(@NonNull EnumC16531qd enumC16531qd, long j11) {
        C16632ue c16632ue;
        int iOrdinal = enumC16531qd.ordinal();
        if (iOrdinal == 0) {
            c16632ue = f48774l;
        } else if (iOrdinal != 1) {
            c16632ue = iOrdinal != 2 ? null : f48776n;
        } else {
            c16632ue = f48775m;
        }
        if (c16632ue == null) {
            return j11;
        }
        return this.f48618a.getLong(c16632ue.f48697b, j11);
    }
}
