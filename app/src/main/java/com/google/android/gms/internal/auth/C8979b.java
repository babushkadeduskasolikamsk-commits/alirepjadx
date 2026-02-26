package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import b00.AbstractC3210u;
import b00.AbstractC3214v;
import b00.InterfaceC3190p;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13910m;
import g00.C14674a;
import i10.C15270j;
import p501pz.AbstractC20307e;
import p501pz.AbstractC20308f;

/* renamed from: com.google.android.gms.internal.auth.b */
/* loaded from: classes5.dex */
public final class C8979b extends AbstractC8909c implements InterfaceC9082t2 {

    /* renamed from: m */
    public static final C8907a.g f28596m;

    /* renamed from: n */
    public static final C8907a.a f28597n;

    /* renamed from: o */
    public static final C8907a f28598o;

    /* renamed from: p */
    public static final C14674a f28599p;

    /* renamed from: l */
    public final Context f28600l;

    static {
        C8907a.g gVar = new C8907a.g();
        f28596m = gVar;
        C9026i4 c9026i4 = new C9026i4();
        f28597n = c9026i4;
        f28598o = new C8907a("GoogleAuthService.API", c9026i4, gVar);
        f28599p = AbstractC20307e.m64994a("GoogleAuthServiceClient");
    }

    public C8979b(Context context) {
        super(context, f28598o, C8907a.d.f28147T, AbstractC8909c.a.f28159c);
        this.f28600l = context;
    }

    /* renamed from: A */
    public static /* bridge */ /* synthetic */ void m34371A(Status status, Object obj, C15270j c15270j) {
        if (AbstractC3214v.m14848c(status, obj, c15270j)) {
            return;
        }
        f28599p.m51760e("The task is already complete.", new Object[0]);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9082t2
    /* renamed from: f */
    public final Task mo34372f(final zzbw zzbwVar) {
        return m34048q(AbstractC3210u.m14834a().m14841d(AbstractC20308f.f59767j).m14839b(new InterfaceC3190p() { // from class: com.google.android.gms.internal.auth.h4
            @Override // b00.InterfaceC3190p
            public final void accept(Object obj, Object obj2) {
                C8979b c8979b = this.f28641a;
                ((C9008f4) ((C8990c4) obj).m49200H()).m34421D2(new BinderC9038k4(c8979b, (C15270j) obj2), zzbwVar);
            }
        }).m14842e(1513).m14838a());
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9082t2
    /* renamed from: h */
    public final Task mo34373h(final Account account, final String str, final Bundle bundle) {
        AbstractC13910m.m49336m(account, "Account name cannot be null!");
        AbstractC13910m.m49330g(str, "Scope cannot be null!");
        return m34048q(AbstractC3210u.m14834a().m14841d(AbstractC20308f.f59767j).m14839b(new InterfaceC3190p() { // from class: com.google.android.gms.internal.auth.g4
            @Override // b00.InterfaceC3190p
            public final void accept(Object obj, Object obj2) {
                C8979b c8979b = this.f28637a;
                ((C9008f4) ((C8990c4) obj).m49200H()).m34422E2(new BinderC9032j4(c8979b, (C15270j) obj2), account, str, bundle);
            }
        }).m14842e(1512).m14838a());
    }
}
