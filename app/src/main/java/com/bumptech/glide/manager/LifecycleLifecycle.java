package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import tv.AbstractC21946l;

/* loaded from: classes.dex */
final class LifecycleLifecycle implements InterfaceC8433j, InterfaceC2176u {

    /* renamed from: a */
    public final Set f25991a = new HashSet();

    /* renamed from: b */
    public final Lifecycle f25992b;

    public LifecycleLifecycle(Lifecycle lifecycle) {
        this.f25992b = lifecycle;
        lifecycle.mo10257a(this);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8433j
    /* renamed from: a */
    public void mo31758a(InterfaceC8434k interfaceC8434k) {
        this.f25991a.remove(interfaceC8434k);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8433j
    /* renamed from: c */
    public void mo31759c(InterfaceC8434k interfaceC8434k) {
        this.f25991a.add(interfaceC8434k);
        if (this.f25992b.mo10258b() == Lifecycle.State.DESTROYED) {
            interfaceC8434k.onDestroy();
        } else if (this.f25992b.mo10258b().isAtLeast(Lifecycle.State.STARTED)) {
            interfaceC8434k.onStart();
        } else {
            interfaceC8434k.onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull InterfaceC2178v interfaceC2178v) {
        Iterator it = AbstractC21946l.m70065k(this.f25991a).iterator();
        while (it.hasNext()) {
            ((InterfaceC8434k) it.next()).onDestroy();
        }
        interfaceC2178v.mo1133U1().mo10260d(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull InterfaceC2178v interfaceC2178v) {
        Iterator it = AbstractC21946l.m70065k(this.f25991a).iterator();
        while (it.hasNext()) {
            ((InterfaceC8434k) it.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull InterfaceC2178v interfaceC2178v) {
        Iterator it = AbstractC21946l.m70065k(this.f25991a).iterator();
        while (it.hasNext()) {
            ((InterfaceC8434k) it.next()).onStop();
        }
    }
}
