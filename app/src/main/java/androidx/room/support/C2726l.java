package androidx.room.support;

import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3595e;

/* renamed from: androidx.room.support.l */
/* loaded from: classes3.dex */
public final class C2726l implements InterfaceC3595e.c {

    /* renamed from: a */
    public final InterfaceC3595e.c f9868a;

    /* renamed from: b */
    public final AutoCloser f9869b;

    public C2726l(InterfaceC3595e.c delegate, AutoCloser autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f9868a = delegate;
        this.f9869b = autoCloser;
    }

    @Override // p050c4.InterfaceC3595e.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AutoClosingRoomOpenHelper mo12983a(InterfaceC3595e.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new AutoClosingRoomOpenHelper(this.f9868a.mo12983a(configuration), this.f9869b);
    }
}
