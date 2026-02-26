package io.appmetrica.analytics.impl;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.m */
/* loaded from: classes6.dex */
public final class C16417m implements InterfaceC16467o {

    /* renamed from: a */
    public final HashSet f48116a = new HashSet();

    /* renamed from: b */
    public final ICommonExecutor f48117b;

    public C16417m(@NonNull C16517q c16517q, @NonNull ICommonExecutor iCommonExecutor) {
        this.f48117b = iCommonExecutor;
        c16517q.m55244a(this, new EnumC16442n[0]);
    }

    /* renamed from: a */
    public final synchronized void m55096a(@NonNull InterfaceC16392l interfaceC16392l) {
        this.f48116a.add(interfaceC16392l);
    }

    /* renamed from: a */
    public final void m55095a(@NonNull Activity activity) {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f48116a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C16736yi) ((InterfaceC16392l) it.next())).m55584a(activity);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16467o
    @MainThread
    /* renamed from: a */
    public final void mo53879a(@NonNull Activity activity, @NonNull EnumC16442n enumC16442n) {
        this.f48117b.execute(new RunnableC16367k(this, activity));
    }
}
