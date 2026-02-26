package dz;

/* renamed from: dz.c */
/* loaded from: classes.dex */
public final class C14098c implements InterfaceC14097b {

    /* renamed from: b */
    public static final C14098c f41675b = new C14098c(null);

    /* renamed from: a */
    public final Object f41676a;

    public C14098c(Object obj) {
        this.f41676a = obj;
    }

    /* renamed from: a */
    public static InterfaceC14097b m49800a(Object obj) {
        return new C14098c(AbstractC14099d.m49803c(obj, "instance cannot be null"));
    }

    @Override // ia0.InterfaceC15348a
    public Object get() {
        return this.f41676a;
    }
}
