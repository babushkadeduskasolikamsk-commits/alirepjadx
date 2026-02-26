package com.google.android.gms.internal.appset;

import a00.C0015e;
import android.content.Context;
import b00.AbstractC3210u;
import b00.InterfaceC3190p;
import com.google.android.gms.appset.zza;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import i10.AbstractC15274l;
import i10.C15270j;
import p478oz.AbstractC19994d;
import p478oz.InterfaceC19991a;

/* renamed from: com.google.android.gms.internal.appset.o */
/* loaded from: classes.dex */
public final class C8970o extends AbstractC8909c implements InterfaceC19991a {

    /* renamed from: n */
    public static final C8907a.g f28572n;

    /* renamed from: o */
    public static final C8907a.a f28573o;

    /* renamed from: p */
    public static final C8907a f28574p;

    /* renamed from: l */
    public final Context f28575l;

    /* renamed from: m */
    public final C0015e f28576m;

    static {
        C8907a.g gVar = new C8907a.g();
        f28572n = gVar;
        C8968m c8968m = new C8968m();
        f28573o = c8968m;
        f28574p = new C8907a("AppSet.API", c8968m, gVar);
    }

    public C8970o(Context context, C0015e c0015e) {
        super(context, f28574p, C8907a.d.f28147T, AbstractC8909c.a.f28159c);
        this.f28575l = context;
        this.f28576m = c0015e;
    }

    @Override // p478oz.InterfaceC19991a
    /* renamed from: g */
    public final Task mo34355g() {
        return this.f28576m.mo13j(this.f28575l, 212800000) == 0 ? m34044m(AbstractC3210u.m14834a().m14841d(AbstractC19994d.f58710a).m14839b(new InterfaceC3190p() { // from class: com.google.android.gms.internal.appset.l
            @Override // b00.InterfaceC3190p
            public final void accept(Object obj, Object obj2) {
                ((C8962g) ((C8959d) obj).m49200H()).m34347C2(new zza(null, null), new BinderC8969n(this.f28570a, (C15270j) obj2));
            }
        }).m14840c(false).m14842e(27601).m14838a()) : AbstractC15274l.m53185d(new ApiException(new Status(17)));
    }
}
