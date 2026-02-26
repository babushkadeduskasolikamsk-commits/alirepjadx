package p001a.p002a.p003a;

/* renamed from: a.a.a.b */
/* loaded from: classes3.dex */
public final class C0003b extends Exception {

    /* renamed from: a */
    private Throwable f1a;

    public C0003b(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f1a;
    }

    public C0003b(Throwable th2) {
        super(th2.getMessage());
        this.f1a = th2;
    }
}
