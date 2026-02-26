package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import b00.AbstractC3210u;
import b00.BinderC3198r;
import b00.InterfaceC3190p;
import c10.C3543i;
import c10.InterfaceC3531c;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.location.zzb;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13910m;
import i10.C15270j;

/* renamed from: com.google.android.gms.internal.location.d */
/* loaded from: classes5.dex */
public final class C9166d extends AbstractC8909c implements InterfaceC3531c {

    /* renamed from: l */
    public static final C8907a.g f28862l;

    /* renamed from: m */
    public static final C8907a f28863m;

    static {
        C8907a.g gVar = new C8907a.g();
        f28862l = gVar;
        f28863m = new C8907a("ActivityRecognition.API", new C9162b(), gVar);
    }

    public C9166d(Context context) {
        super(context, f28863m, C8907a.d.f28147T, AbstractC8909c.a.f28159c);
    }

    @Override // c10.InterfaceC3531c
    /* renamed from: b */
    public final Task mo15508b(final PendingIntent pendingIntent) {
        return m34048q(AbstractC3210u.m14834a().m14839b(new InterfaceC3190p() { // from class: com.google.android.gms.internal.location.w0
            @Override // b00.InterfaceC3190p
            public final void accept(Object obj, Object obj2) {
                PendingIntent pendingIntent2 = pendingIntent;
                C8907a.g gVar = C9166d.f28862l;
                ((C9189o0) obj).m34679s0(pendingIntent2);
                ((C15270j) obj2).m53169c(null);
            }
        }).m14842e(SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_NO_APPKEY).m14838a());
    }

    @Override // c10.InterfaceC3531c
    /* renamed from: i */
    public final Task mo15509i(long j11, final PendingIntent pendingIntent) {
        C3543i c3543i = new C3543i();
        c3543i.m15520a(j11);
        final zzb zzbVarM15521b = c3543i.m15521b();
        zzbVarM15521b.m36673i(m34051t());
        return m34048q(AbstractC3210u.m14834a().m14839b(new InterfaceC3190p() { // from class: com.google.android.gms.internal.location.x0
            @Override // b00.InterfaceC3190p
            public final void accept(Object obj, Object obj2) {
                zzb zzbVar = zzbVarM15521b;
                PendingIntent pendingIntent2 = pendingIntent;
                C8907a.g gVar = C9166d.f28862l;
                C9164c c9164c = new C9164c((C15270j) obj2);
                AbstractC13910m.m49336m(zzbVar, "ActivityRecognitionRequest can't be null.");
                AbstractC13910m.m49336m(pendingIntent2, "PendingIntent must be specified.");
                AbstractC13910m.m49336m(c9164c, "ResultHolder not provided.");
                ((InterfaceC9201u0) ((C9189o0) obj).m49200H()).mo34687G1(zzbVar, pendingIntent2, new BinderC3198r(c9164c));
            }
        }).m14842e(SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_INVALID_PARA).m14838a());
    }
}
