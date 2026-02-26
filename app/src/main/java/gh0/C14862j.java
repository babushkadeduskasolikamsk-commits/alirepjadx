package gh0;

import dagger.internal.C13996b;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;
import ia0.InterfaceC15348a;
import ih0.InterfaceC15398a;
import java.lang.Thread;
import java.util.concurrent.RejectedExecutionHandler;

/* renamed from: gh0.j */
/* loaded from: classes6.dex */
public final class C14862j implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f43949a;

    /* renamed from: b */
    public final C14870r f43950b;

    /* renamed from: c */
    public final C14869q f43951c;

    /* renamed from: d */
    public final C14866n f43952d;

    /* renamed from: e */
    public final C14867o f43953e;

    /* renamed from: f */
    public final InterfaceC15348a f43954f;

    public C14862j(InterfaceC15348a interfaceC15348a, C14870r c14870r, C14869q c14869q, C14866n c14866n, C14867o c14867o, InterfaceC15348a interfaceC15348a2) {
        this.f43949a = interfaceC15348a;
        this.f43950b = c14870r;
        this.f43951c = c14869q;
        this.f43952d = c14866n;
        this.f43953e = c14867o;
        this.f43954f = interfaceC15348a2;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        InterfaceC15398a interfaceC15398a = (InterfaceC15398a) this.f43949a.get();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = (Thread.UncaughtExceptionHandler) this.f43950b.get();
        C14855c.d dVar = (C14855c.d) this.f43951c.get();
        this.f43952d.get();
        return new C14860h(interfaceC15398a, uncaughtExceptionHandler, dVar, (RejectedExecutionHandler) this.f43953e.get(), C13996b.m49557c(this.f43954f));
    }
}
