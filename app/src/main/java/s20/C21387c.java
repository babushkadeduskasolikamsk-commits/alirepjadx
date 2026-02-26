package s20;

import java.io.File;

/* renamed from: s20.c */
/* loaded from: classes5.dex */
public final class C21387c extends AbstractC21405u {

    /* renamed from: a */
    public final File f63352a;

    /* renamed from: b */
    public final String f63353b;

    public C21387c(File file, String str) {
        if (file == null) {
            throw new NullPointerException("Null splitFile");
        }
        this.f63352a = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.f63353b = str;
    }

    @Override // s20.AbstractC21405u
    /* renamed from: a */
    public final File mo68681a() {
        return this.f63352a;
    }

    @Override // s20.AbstractC21405u
    /* renamed from: b */
    public final String mo68682b() {
        return this.f63353b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC21405u) {
            AbstractC21405u abstractC21405u = (AbstractC21405u) obj;
            if (this.f63352a.equals(abstractC21405u.mo68681a()) && this.f63353b.equals(abstractC21405u.mo68682b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f63352a.hashCode() ^ 1000003) * 1000003) ^ this.f63353b.hashCode();
    }

    public final String toString() {
        return "SplitFileInfo{splitFile=" + this.f63352a.toString() + ", splitId=" + this.f63353b + "}";
    }
}
