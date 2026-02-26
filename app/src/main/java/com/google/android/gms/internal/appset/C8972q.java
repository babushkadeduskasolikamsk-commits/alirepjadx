package com.google.android.gms.internal.appset;

import a00.C0015e;
import android.content.Context;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import p478oz.InterfaceC19991a;

/* renamed from: com.google.android.gms.internal.appset.q */
/* loaded from: classes.dex */
public final class C8972q implements InterfaceC19991a {

    /* renamed from: a */
    public final InterfaceC19991a f28578a;

    /* renamed from: b */
    public final InterfaceC19991a f28579b;

    public C8972q(Context context) {
        this.f28578a = new C8970o(context, C0015e.m31h());
        this.f28579b = C8966k.m34349c(context);
    }

    /* renamed from: a */
    public static /* synthetic */ Task m34357a(C8972q c8972q, Task task) {
        if (!task.mo37733q() && !task.mo37731o()) {
            Exception excMo37728l = task.mo37728l();
            if (excMo37728l instanceof ApiException) {
                int statusCode = ((ApiException) excMo37728l).getStatusCode();
                if (statusCode == 43001 || statusCode == 43002 || statusCode == 43003 || statusCode == 17) {
                    return c8972q.f28579b.mo34355g();
                }
                if (statusCode == 43000) {
                    return AbstractC15274l.m53185d(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                if (statusCode == 15) {
                    return AbstractC15274l.m53185d(new Exception("The operation to get app set ID timed out. Please try again later."));
                }
            }
        }
        return task;
    }

    @Override // p478oz.InterfaceC19991a
    /* renamed from: g */
    public final Task mo34355g() {
        return this.f28578a.mo34355g().mo37726j(new InterfaceC15256c() { // from class: com.google.android.gms.internal.appset.p
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                return C8972q.m34357a(this.f28577a, task);
            }
        });
    }
}
