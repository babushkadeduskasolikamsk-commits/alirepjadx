package k50;

import j50.InterfaceC17436a;

/* renamed from: k50.c */
/* loaded from: classes5.dex */
public final class C17680c implements InterfaceC17679b, InterfaceC17436a {

    /* renamed from: b */
    public static final C17680c f52507b = new C17680c(null);

    /* renamed from: a */
    public final Object f52508a;

    public C17680c(Object obj) {
        this.f52508a = obj;
    }

    /* renamed from: a */
    public static InterfaceC17679b m57602a(Object obj) {
        return new C17680c(AbstractC17681d.m57605c(obj, "instance cannot be null"));
    }

    @Override // ia0.InterfaceC15348a
    public Object get() {
        return this.f52508a;
    }
}
