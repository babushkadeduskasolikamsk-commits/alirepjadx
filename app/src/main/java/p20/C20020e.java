package p20;

import p20.AbstractC20018c;

/* renamed from: p20.e */
/* loaded from: classes5.dex */
public final class C20020e extends AbstractC20018c.a {

    /* renamed from: a */
    public String f58745a;

    /* renamed from: b */
    public Long f58746b;

    @Override // p20.AbstractC20018c.a
    /* renamed from: a */
    public final AbstractC20018c mo64310a() {
        String str = this.f58745a;
        if (str != null) {
            return new C20022g(str, this.f58746b, null);
        }
        throw new IllegalStateException("Missing required properties: nonce");
    }

    @Override // p20.AbstractC20018c.a
    /* renamed from: b */
    public final AbstractC20018c.a mo64311b(long j11) {
        this.f58746b = Long.valueOf(j11);
        return this;
    }

    @Override // p20.AbstractC20018c.a
    /* renamed from: c */
    public final AbstractC20018c.a mo64312c(String str) {
        if (str == null) {
            throw new NullPointerException("Null nonce");
        }
        this.f58745a = str;
        return this;
    }
}
