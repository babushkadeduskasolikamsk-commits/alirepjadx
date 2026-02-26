package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* renamed from: com.bumptech.glide.request.b */
/* loaded from: classes4.dex */
public final class C8443b implements RequestCoordinator, InterfaceC8445d {

    /* renamed from: a */
    public final Object f26100a;

    /* renamed from: b */
    public final RequestCoordinator f26101b;

    /* renamed from: c */
    public volatile InterfaceC8445d f26102c;

    /* renamed from: d */
    public volatile InterfaceC8445d f26103d;

    /* renamed from: e */
    public RequestCoordinator.RequestState f26104e;

    /* renamed from: f */
    public RequestCoordinator.RequestState f26105f;

    public C8443b(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f26104e = requestState;
        this.f26105f = requestState;
        this.f26100a = obj;
        this.f26101b = requestCoordinator;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: a */
    public boolean mo31804a() {
        boolean z11;
        synchronized (this.f26100a) {
            try {
                z11 = this.f26102c.mo31804a() || this.f26103d.mo31804a();
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public boolean mo31805b(InterfaceC8445d interfaceC8445d) {
        boolean z11;
        synchronized (this.f26100a) {
            try {
                z11 = m31906l() && m31904j(interfaceC8445d);
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo31806c(InterfaceC8445d interfaceC8445d) {
        boolean zM31907m;
        synchronized (this.f26100a) {
            zM31907m = m31907m();
        }
        return zM31907m;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public void clear() {
        synchronized (this.f26100a) {
            try {
                RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
                this.f26104e = requestState;
                this.f26102c.clear();
                if (this.f26105f != requestState) {
                    this.f26105f = requestState;
                    this.f26103d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public void mo31807d(InterfaceC8445d interfaceC8445d) {
        synchronized (this.f26100a) {
            try {
                if (interfaceC8445d.equals(this.f26103d)) {
                    this.f26105f = RequestCoordinator.RequestState.FAILED;
                    RequestCoordinator requestCoordinator = this.f26101b;
                    if (requestCoordinator != null) {
                        requestCoordinator.mo31807d(this);
                    }
                    return;
                }
                this.f26104e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f26105f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f26105f = requestState2;
                    this.f26103d.mo31819h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: e */
    public boolean mo31816e() {
        boolean z11;
        synchronized (this.f26100a) {
            try {
                RequestCoordinator.RequestState requestState = this.f26104e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
                z11 = requestState == requestState2 && this.f26105f == requestState2;
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public void mo31808f(InterfaceC8445d interfaceC8445d) {
        synchronized (this.f26100a) {
            try {
                if (interfaceC8445d.equals(this.f26102c)) {
                    this.f26104e = RequestCoordinator.RequestState.SUCCESS;
                } else if (interfaceC8445d.equals(this.f26103d)) {
                    this.f26105f = RequestCoordinator.RequestState.SUCCESS;
                }
                RequestCoordinator requestCoordinator = this.f26101b;
                if (requestCoordinator != null) {
                    requestCoordinator.mo31808f(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: g */
    public boolean mo31818g(InterfaceC8445d interfaceC8445d) {
        if (interfaceC8445d instanceof C8443b) {
            C8443b c8443b = (C8443b) interfaceC8445d;
            if (this.f26102c.mo31818g(c8443b.f26102c) && this.f26103d.mo31818g(c8443b.f26103d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f26100a) {
            try {
                RequestCoordinator requestCoordinator = this.f26101b;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: h */
    public void mo31819h() {
        synchronized (this.f26100a) {
            try {
                RequestCoordinator.RequestState requestState = this.f26104e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f26104e = requestState2;
                    this.f26102c.mo31819h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: i */
    public boolean mo31809i(InterfaceC8445d interfaceC8445d) {
        boolean z11;
        synchronized (this.f26100a) {
            try {
                z11 = m31905k() && interfaceC8445d.equals(this.f26102c);
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f26100a) {
            try {
                RequestCoordinator.RequestState requestState = this.f26104e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
                z11 = requestState == requestState2 || this.f26105f == requestState2;
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f26100a) {
            try {
                RequestCoordinator.RequestState requestState = this.f26104e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                z11 = requestState == requestState2 || this.f26105f == requestState2;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: j */
    public final boolean m31904j(InterfaceC8445d interfaceC8445d) {
        RequestCoordinator.RequestState requestState = this.f26104e;
        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.FAILED;
        if (requestState != requestState2) {
            return interfaceC8445d.equals(this.f26102c);
        }
        if (!interfaceC8445d.equals(this.f26103d)) {
            return false;
        }
        RequestCoordinator.RequestState requestState3 = this.f26105f;
        return requestState3 == RequestCoordinator.RequestState.SUCCESS || requestState3 == requestState2;
    }

    /* renamed from: k */
    public final boolean m31905k() {
        RequestCoordinator requestCoordinator = this.f26101b;
        return requestCoordinator == null || requestCoordinator.mo31809i(this);
    }

    /* renamed from: l */
    public final boolean m31906l() {
        RequestCoordinator requestCoordinator = this.f26101b;
        return requestCoordinator == null || requestCoordinator.mo31805b(this);
    }

    /* renamed from: m */
    public final boolean m31907m() {
        RequestCoordinator requestCoordinator = this.f26101b;
        return requestCoordinator == null || requestCoordinator.mo31806c(this);
    }

    /* renamed from: n */
    public void m31908n(InterfaceC8445d interfaceC8445d, InterfaceC8445d interfaceC8445d2) {
        this.f26102c = interfaceC8445d;
        this.f26103d = interfaceC8445d2;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public void pause() {
        synchronized (this.f26100a) {
            try {
                RequestCoordinator.RequestState requestState = this.f26104e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState == requestState2) {
                    this.f26104e = RequestCoordinator.RequestState.PAUSED;
                    this.f26102c.pause();
                }
                if (this.f26105f == requestState2) {
                    this.f26105f = RequestCoordinator.RequestState.PAUSED;
                    this.f26103d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
