package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p533qv.InterfaceC20534i;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.manager.r */
/* loaded from: classes.dex */
public final class C8441r implements InterfaceC8434k {
    private final Set<InterfaceC20534i> targets = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public void m31800b() {
        this.targets.clear();
    }

    /* renamed from: c */
    public List m31801c() {
        return AbstractC21946l.m70065k(this.targets);
    }

    /* renamed from: j */
    public void m31802j(InterfaceC20534i interfaceC20534i) {
        this.targets.add(interfaceC20534i);
    }

    /* renamed from: l */
    public void m31803l(InterfaceC20534i interfaceC20534i) {
        this.targets.remove(interfaceC20534i);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onDestroy() {
        Iterator it = AbstractC21946l.m70065k(this.targets).iterator();
        while (it.hasNext()) {
            ((InterfaceC20534i) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStart() {
        Iterator it = AbstractC21946l.m70065k(this.targets).iterator();
        while (it.hasNext()) {
            ((InterfaceC20534i) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStop() {
        Iterator it = AbstractC21946l.m70065k(this.targets).iterator();
        while (it.hasNext()) {
            ((InterfaceC20534i) it.next()).onStop();
        }
    }
}
