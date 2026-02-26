package p170dx;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: dx.b */
/* loaded from: classes.dex */
public final class C14093b implements InterfaceC14094c {

    /* renamed from: a */
    public static final C14093b f41665a;

    /* renamed from: b */
    public static final C14092a f41666b;

    /* renamed from: c */
    public static InterfaceC14094c f41667c;

    /* renamed from: d */
    public static final Integer f41668d;

    static {
        C14093b c14093b = new C14093b();
        f41665a = c14093b;
        f41666b = new C14092a();
        f41668d = c14093b.m49794c().mo49793b();
    }

    @Override // p170dx.InterfaceC14094c
    /* renamed from: a */
    public boolean mo21546a() {
        return m49794c().mo21546a();
    }

    @Override // p170dx.InterfaceC14094c
    /* renamed from: b */
    public Integer mo49793b() {
        return f41668d;
    }

    /* renamed from: c */
    public final InterfaceC14094c m49794c() {
        InterfaceC14094c interfaceC14094c = f41667c;
        return interfaceC14094c == null ? f41666b : interfaceC14094c;
    }

    /* renamed from: d */
    public final void m49795d(InterfaceC14094c provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (f41667c == null) {
            f41667c = provider;
        }
    }
}
