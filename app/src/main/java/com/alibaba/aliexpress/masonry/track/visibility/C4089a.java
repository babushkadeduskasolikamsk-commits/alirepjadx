package com.alibaba.aliexpress.masonry.track.visibility;

import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import p487p7.InterfaceC20091a;

/* renamed from: com.alibaba.aliexpress.masonry.track.visibility.a */
/* loaded from: classes.dex */
public class C4089a implements VisibilityLifecycle {

    /* renamed from: a */
    public Set f13907a = new HashSet();

    /* renamed from: b */
    public VisibilityLifecycle.VisibleState f13908b = VisibilityLifecycle.VisibleState.INITIALIZED;

    /* renamed from: c */
    public WeakReference f13909c;

    public C4089a(InterfaceC20091a interfaceC20091a) {
        m17183g(interfaceC20091a);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    /* renamed from: a */
    public void mo17177a() {
        VisibilityLifecycle.VisibleState visibleState = this.f13908b;
        VisibilityLifecycle.VisibleState visibleState2 = VisibilityLifecycle.VisibleState.VISIBLE;
        if (visibleState == visibleState2) {
            return;
        }
        this.f13908b = visibleState2;
        m17182f(visibleState2);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    /* renamed from: b */
    public void mo17178b(InterfaceC4090b interfaceC4090b) {
        Set set;
        if (interfaceC4090b == null || (set = this.f13907a) == null) {
            return;
        }
        set.add(interfaceC4090b);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    /* renamed from: c */
    public void mo17179c() {
        Set set = this.f13907a;
        if (set == null || set.size() <= 0) {
            return;
        }
        this.f13907a.clear();
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    /* renamed from: d */
    public void mo17180d() {
        VisibilityLifecycle.VisibleState visibleState = this.f13908b;
        VisibilityLifecycle.VisibleState visibleState2 = VisibilityLifecycle.VisibleState.INVISIBLE;
        if (visibleState == visibleState2) {
            return;
        }
        this.f13908b = visibleState2;
        m17182f(visibleState2);
    }

    /* renamed from: e */
    public InterfaceC20091a m17181e() {
        WeakReference weakReference = this.f13909c;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return (InterfaceC20091a) this.f13909c.get();
    }

    /* renamed from: f */
    public void m17182f(VisibilityLifecycle.VisibleState visibleState) {
        Set set = this.f13907a;
        if (set == null || set.size() <= 0) {
            return;
        }
        for (InterfaceC4090b interfaceC4090b : this.f13907a) {
            interfaceC4090b.mo17184G0(m17181e(), visibleState);
            if (VisibilityLifecycle.VisibleState.VISIBLE.equals(visibleState)) {
                interfaceC4090b.mo17186W0(m17181e());
            } else if (VisibilityLifecycle.VisibleState.INVISIBLE.equals(visibleState)) {
                interfaceC4090b.mo17185L0(m17181e());
            }
        }
    }

    /* renamed from: g */
    public void m17183g(InterfaceC20091a interfaceC20091a) {
        this.f13909c = new WeakReference(interfaceC20091a);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle
    public VisibilityLifecycle.VisibleState getCurrentState() {
        return this.f13908b;
    }
}
