package p597s1;

/* renamed from: s1.a */
/* loaded from: classes3.dex */
public final class C21366a extends AbstractC21370e {

    /* renamed from: g */
    public final int f63295g;

    /* renamed from: h */
    public final int f63296h;

    /* renamed from: i */
    public final int f63297i;

    /* renamed from: j */
    public final String f63298j;

    public C21366a(int i11, int i12, int i13, String str) {
        this.f63295g = i11;
        this.f63296h = i12;
        this.f63297i = i13;
        if (str == null) {
            throw new NullPointerException("Null description");
        }
        this.f63298j = str;
    }

    @Override // p597s1.AbstractC21370e
    /* renamed from: i */
    public String mo68554i() {
        return this.f63298j;
    }

    @Override // p597s1.AbstractC21370e
    /* renamed from: j */
    public int mo68555j() {
        return this.f63295g;
    }

    @Override // p597s1.AbstractC21370e
    /* renamed from: k */
    public int mo68556k() {
        return this.f63296h;
    }

    @Override // p597s1.AbstractC21370e
    /* renamed from: l */
    public int mo68557l() {
        return this.f63297i;
    }
}
