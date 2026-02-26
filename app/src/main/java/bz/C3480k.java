package bz;

import dz.AbstractC14099d;
import dz.InterfaceC14097b;
import java.util.concurrent.Executor;

/* renamed from: bz.k */
/* loaded from: classes.dex */
public final class C3480k implements InterfaceC14097b {

    /* renamed from: bz.k$a */
    public static final class a {

        /* renamed from: a */
        public static final C3480k f12140a = new C3480k();
    }

    /* renamed from: a */
    public static C3480k m15432a() {
        return a.f12140a;
    }

    /* renamed from: b */
    public static Executor m15433b() {
        return (Executor) AbstractC14099d.m49804d(AbstractC3479j.m15431a());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return m15433b();
    }
}
