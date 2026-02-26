package com.alibaba.aliexpress.masonry.track.visibility;

/* loaded from: classes.dex */
public interface VisibilityLifecycle {

    public enum VisibleState {
        INITIALIZED,
        VISIBLE,
        INVISIBLE
    }

    /* renamed from: a */
    void mo17177a();

    /* renamed from: b */
    void mo17178b(InterfaceC4090b interfaceC4090b);

    /* renamed from: c */
    void mo17179c();

    /* renamed from: d */
    void mo17180d();

    VisibleState getCurrentState();
}
