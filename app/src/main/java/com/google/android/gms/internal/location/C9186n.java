package com.google.android.gms.internal.location;

import android.content.Context;
import android.os.Looper;
import b00.C3170k;
import b00.C3174l;
import b00.C3186o;
import b00.InterfaceC3190p;
import c10.InterfaceC3535e;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13910m;
import i10.C15270j;
import i10.InterfaceC15256c;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.location.n */
/* loaded from: classes5.dex */
public final class C9186n extends AbstractC8909c implements InterfaceC3535e {

    /* renamed from: l */
    public static final C8907a.g f28879l;

    /* renamed from: m */
    public static final C8907a f28880m;

    static {
        C8907a.g gVar = new C8907a.g();
        f28879l = gVar;
        f28880m = new C8907a("LocationServices.API", new C9180k(), gVar);
    }

    public C9186n(Context context) {
        super(context, f28880m, C8907a.d.f28147T, AbstractC8909c.a.f28159c);
    }

    /* renamed from: A */
    public final Task m34678A(final LocationRequest locationRequest, C3170k c3170k) {
        final C9184m c9184m = new C9184m(this, c3170k, new InterfaceC9182l() { // from class: com.google.android.gms.internal.location.f
            @Override // com.google.android.gms.internal.location.InterfaceC9182l
            /* renamed from: a */
            public final void mo34669a(C9209z c9209z, C3170k.a aVar, boolean z11, C15270j c15270j) {
                c9209z.m34695s0(aVar, z11, c15270j);
            }
        });
        return m34045n(C3186o.m14798a().m14800b(new InterfaceC3190p() { // from class: com.google.android.gms.internal.location.g
            @Override // b00.InterfaceC3190p
            public final void accept(Object obj, Object obj2) {
                C8907a.g gVar = C9186n.f28879l;
                ((C9209z) obj).m34697u0(c9184m, locationRequest, (C15270j) obj2);
            }
        }).m14802d(c9184m).m14803e(c3170k).m14801c(2436).m14799a());
    }

    @Override // c10.InterfaceC3535e
    /* renamed from: d */
    public final Task mo15510d(LocationRequest locationRequest, LocationCallback locationCallback, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            AbstractC13910m.m49336m(looper, "invalid null looper");
        }
        return m34678A(locationRequest, C3174l.m14749a(locationCallback, looper, LocationCallback.class.getSimpleName()));
    }

    @Override // c10.InterfaceC3535e
    /* renamed from: e */
    public final Task mo15511e(LocationCallback locationCallback) {
        return m34046o(C3174l.m14750b(locationCallback, LocationCallback.class.getSimpleName()), 2418).mo37725i(new Executor() { // from class: com.google.android.gms.internal.location.j
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new InterfaceC15256c() { // from class: com.google.android.gms.internal.location.i
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                C8907a.g gVar = C9186n.f28879l;
                return null;
            }
        });
    }
}
