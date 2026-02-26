package com.google.android.gms.internal.auth;

import android.util.Base64;

/* renamed from: com.google.android.gms.internal.auth.b4 */
/* loaded from: classes5.dex */
public final class C8984b4 implements InterfaceC9113z3 {

    /* renamed from: a */
    public static final AbstractC9060p0 f28602a;

    /* renamed from: b */
    public static final AbstractC9060p0 f28603b;

    /* renamed from: c */
    public static final AbstractC9060p0 f28604c;

    /* renamed from: d */
    public static final AbstractC9060p0 f28605d;

    /* renamed from: e */
    public static final AbstractC9060p0 f28606e;

    /* renamed from: f */
    public static final AbstractC9060p0 f28607f;

    /* renamed from: g */
    public static final AbstractC9060p0 f28608g;

    /* renamed from: h */
    public static final AbstractC9060p0 f28609h;

    /* renamed from: i */
    public static final AbstractC9060p0 f28610i;

    /* renamed from: j */
    public static final AbstractC9060p0 f28611j;

    /* renamed from: k */
    public static final AbstractC9060p0 f28612k;

    /* renamed from: l */
    public static final AbstractC9060p0 f28613l;

    /* renamed from: m */
    public static final AbstractC9060p0 f28614m;

    /* renamed from: n */
    public static final AbstractC9060p0 f28615n;

    static {
        C9040l0 c9040l0M34440a = new C9040l0(AbstractC8992d0.m34401a("com.google.android.gms.auth_account")).m34441b().m34440a();
        f28602a = c9040l0M34440a.m34442c("getTokenRefactor__account_data_service_sample_percentage", 0.0d);
        f28603b = c9040l0M34440a.m34444e("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        f28604c = c9040l0M34440a.m34443d("getTokenRefactor__account_manager_timeout_seconds", 20L);
        f28605d = c9040l0M34440a.m34443d("getTokenRefactor__android_id_shift", 0L);
        f28606e = c9040l0M34440a.m34444e("getTokenRefactor__authenticator_logic_improved", false);
        try {
            f28607f = c9040l0M34440a.m34445f("getTokenRefactor__blocked_packages", C9103x3.m34602m(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)), C8978a4.f28595a);
            f28608g = c9040l0M34440a.m34444e("getTokenRefactor__chimera_get_token_evolved", true);
            f28609h = c9040l0M34440a.m34443d("getTokenRefactor__clear_token_timeout_seconds", 20L);
            f28610i = c9040l0M34440a.m34443d("getTokenRefactor__default_task_timeout_seconds", 20L);
            f28611j = c9040l0M34440a.m34444e("getTokenRefactor__gaul_accounts_api_evolved", false);
            f28612k = c9040l0M34440a.m34444e("getTokenRefactor__gaul_token_api_evolved", false);
            f28613l = c9040l0M34440a.m34443d("getTokenRefactor__get_token_timeout_seconds", 120L);
            f28614m = c9040l0M34440a.m34444e("getTokenRefactor__gms_account_authenticator_evolved", true);
            f28615n = c9040l0M34440a.m34442c("getTokenRefactor__gms_account_authenticator_sample_percentage", 0.0d);
        } catch (Exception e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9113z3
    /* renamed from: c */
    public final boolean mo34396c() {
        return ((Boolean) f28612k.m34477b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9113z3
    public final C9103x3 zza() {
        return (C9103x3) f28607f.m34477b();
    }
}
