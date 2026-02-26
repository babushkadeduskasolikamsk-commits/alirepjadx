package c60;

/* renamed from: c60.c */
/* loaded from: classes5.dex */
public class C3619c {

    /* renamed from: a */
    public final InterfaceC3617a f12431a;

    /* renamed from: b */
    public final InterfaceC3620d f12432b;

    /* renamed from: c */
    public final String f12433c;

    public C3619c(InterfaceC3617a interfaceC3617a, InterfaceC3620d interfaceC3620d, String str) {
        this.f12431a = interfaceC3617a;
        this.f12432b = interfaceC3620d;
        this.f12433c = str;
    }

    /* renamed from: a */
    public void m15754a() {
        this.f12431a.edit().remove(this.f12433c).commit();
    }

    /* renamed from: b */
    public Object m15755b() {
        return this.f12432b.mo15757a(this.f12431a.get().getString(this.f12433c, null));
    }

    /* renamed from: c */
    public void m15756c(Object obj) {
        InterfaceC3617a interfaceC3617a = this.f12431a;
        interfaceC3617a.mo15753a(interfaceC3617a.edit().putString(this.f12433c, this.f12432b.mo15758b(obj)));
    }
}
