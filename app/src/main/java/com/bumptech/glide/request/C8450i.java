package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* renamed from: com.bumptech.glide.request.i */
/* loaded from: classes4.dex */
public class C8450i implements RequestCoordinator, InterfaceC8445d {

    /* renamed from: a */
    public final RequestCoordinator f26120a;

    /* renamed from: b */
    public final Object f26121b;

    /* renamed from: c */
    public volatile InterfaceC8445d f26122c;

    /* renamed from: d */
    public volatile InterfaceC8445d f26123d;

    /* renamed from: e */
    public RequestCoordinator.RequestState f26124e;

    /* renamed from: f */
    public RequestCoordinator.RequestState f26125f;

    /* renamed from: g */
    public boolean f26126g;

    public C8450i(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f26124e = requestState;
        this.f26125f = requestState;
        this.f26121b = obj;
        this.f26120a = requestCoordinator;
    }

    /* renamed from: j */
    private boolean m31922j() {
        RequestCoordinator requestCoordinator = this.f26120a;
        return requestCoordinator == null || requestCoordinator.mo31809i(this);
    }

    /* renamed from: k */
    private boolean m31923k() {
        RequestCoordinator requestCoordinator = this.f26120a;
        return requestCoordinator == null || requestCoordinator.mo31805b(this);
    }

    /* renamed from: l */
    private boolean m31924l() {
        RequestCoordinator requestCoordinator = this.f26120a;
        return requestCoordinator == null || requestCoordinator.mo31806c(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: a */
    public boolean mo31804a() {
        boolean z11;
        synchronized (this.f26121b) {
            try {
                z11 = this.f26123d.mo31804a() || this.f26122c.mo31804a();
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public boolean mo31805b(InterfaceC8445d interfaceC8445d) {
        boolean z11;
        synchronized (this.f26121b) {
            try {
                z11 = m31923k() && interfaceC8445d.equals(this.f26122c) && !mo31804a();
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo31806c(InterfaceC8445d interfaceC8445d) {
        boolean z11;
        synchronized (this.f26121b) {
            try {
                z11 = m31924l() && (interfaceC8445d.equals(this.f26122c) || this.f26124e != RequestCoordinator.RequestState.SUCCESS);
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public void clear() {
        synchronized (this.f26121b) {
            this.f26126g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f26124e = requestState;
            this.f26125f = requestState;
            this.f26123d.clear();
            this.f26122c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public void mo31807d(InterfaceC8445d interfaceC8445d) {
        synchronized (this.f26121b) {
            try {
                if (!interfaceC8445d.equals(this.f26122c)) {
                    this.f26125f = RequestCoordinator.RequestState.FAILED;
                    return;
                }
                this.f26124e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f26120a;
                if (requestCoordinator != null) {
                    requestCoordinator.mo31807d(this);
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
        synchronized (this.f26121b) {
            z11 = this.f26124e == RequestCoordinator.RequestState.CLEARED;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public void mo31808f(InterfaceC8445d interfaceC8445d) {
        synchronized (this.f26121b) {
            try {
                if (interfaceC8445d.equals(this.f26123d)) {
                    this.f26125f = RequestCoordinator.RequestState.SUCCESS;
                    return;
                }
                this.f26124e = RequestCoordinator.RequestState.SUCCESS;
                RequestCoordinator requestCoordinator = this.f26120a;
                if (requestCoordinator != null) {
                    requestCoordinator.mo31808f(this);
                }
                if (!this.f26125f.isComplete()) {
                    this.f26123d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: g */
    public boolean mo31818g(InterfaceC8445d interfaceC8445d) {
        if (interfaceC8445d instanceof C8450i) {
            C8450i c8450i = (C8450i) interfaceC8445d;
            if (this.f26122c != null ? this.f26122c.mo31818g(c8450i.f26122c) : c8450i.f26122c == null) {
                if (this.f26123d == null) {
                    if (c8450i.f26123d == null) {
                        return true;
                    }
                } else if (this.f26123d.mo31818g(c8450i.f26123d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f26121b) {
            try {
                RequestCoordinator requestCoordinator = this.f26120a;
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
        synchronized (this.f26121b) {
            try {
                this.f26126g = true;
                try {
                    if (this.f26124e != RequestCoordinator.RequestState.SUCCESS) {
                        RequestCoordinator.RequestState requestState = this.f26125f;
                        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState != requestState2) {
                            this.f26125f = requestState2;
                            this.f26123d.mo31819h();
                        }
                    }
                    if (this.f26126g) {
                        RequestCoordinator.RequestState requestState3 = this.f26124e;
                        RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState3 != requestState4) {
                            this.f26124e = requestState4;
                            this.f26122c.mo31819h();
                        }
                    }
                    this.f26126g = false;
                } catch (Throwable th2) {
                    this.f26126g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: i */
    public boolean mo31809i(InterfaceC8445d interfaceC8445d) {
        boolean z11;
        synchronized (this.f26121b) {
            try {
                z11 = m31922j() && interfaceC8445d.equals(this.f26122c) && this.f26124e != RequestCoordinator.RequestState.PAUSED;
            } finally {
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f26121b) {
            z11 = this.f26124e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f26121b) {
            z11 = this.f26124e == RequestCoordinator.RequestState.RUNNING;
        }
        return z11;
    }

    /* renamed from: m */
    public void m31925m(InterfaceC8445d interfaceC8445d, InterfaceC8445d interfaceC8445d2) {
        this.f26122c = interfaceC8445d;
        this.f26123d = interfaceC8445d2;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public void pause() {
        synchronized (this.f26121b) {
            try {
                if (!this.f26125f.isComplete()) {
                    this.f26125f = RequestCoordinator.RequestState.PAUSED;
                    this.f26123d.pause();
                }
                if (!this.f26124e.isComplete()) {
                    this.f26124e = RequestCoordinator.RequestState.PAUSED;
                    this.f26122c.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
