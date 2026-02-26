package com.google.android.play.core.appupdate;

/* renamed from: com.google.android.play.core.appupdate.g */
/* loaded from: classes5.dex */
public final class C11132g {

    /* renamed from: a */
    public C11138m f34787a;

    public /* synthetic */ C11132g(AbstractC11131f abstractC11131f) {
    }

    /* renamed from: a */
    public final InterfaceC11130e m40400a() {
        C11138m c11138m = this.f34787a;
        if (c11138m != null) {
            return new C11127b0(c11138m, null);
        }
        throw new IllegalStateException(String.valueOf(C11138m.class.getCanonicalName()).concat(" must be set"));
    }

    /* renamed from: b */
    public final C11132g m40401b(C11138m c11138m) {
        this.f34787a = c11138m;
        return this;
    }
}
