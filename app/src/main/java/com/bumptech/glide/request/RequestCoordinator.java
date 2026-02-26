package com.bumptech.glide.request;

/* loaded from: classes.dex */
public interface RequestCoordinator {

    /* loaded from: classes4.dex */
    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z11) {
            this.isComplete = z11;
        }

        public boolean isComplete() {
            return this.isComplete;
        }
    }

    /* renamed from: a */
    boolean mo31804a();

    /* renamed from: b */
    boolean mo31805b(InterfaceC8445d interfaceC8445d);

    /* renamed from: c */
    boolean mo31806c(InterfaceC8445d interfaceC8445d);

    /* renamed from: d */
    void mo31807d(InterfaceC8445d interfaceC8445d);

    /* renamed from: f */
    void mo31808f(InterfaceC8445d interfaceC8445d);

    RequestCoordinator getRoot();

    /* renamed from: i */
    boolean mo31809i(InterfaceC8445d interfaceC8445d);
}
