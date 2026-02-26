package p20;

/* renamed from: p20.h */
/* loaded from: classes5.dex */
public final class C20023h extends AbstractC20016a0 {

    /* renamed from: a */
    public String f58749a;

    @Override // p20.AbstractC20016a0
    /* renamed from: a */
    public final AbstractC20016a0 mo64304a(String str) {
        this.f58749a = str;
        return this;
    }

    @Override // p20.AbstractC20016a0
    /* renamed from: b */
    public final AbstractC20019d mo64305b() {
        String str = this.f58749a;
        if (str != null) {
            return new C20025j(str, null);
        }
        throw new IllegalStateException("Missing required properties: token");
    }
}
