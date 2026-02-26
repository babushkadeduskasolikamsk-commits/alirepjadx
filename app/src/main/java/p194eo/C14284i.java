package p194eo;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: eo.i */
/* loaded from: classes4.dex */
public final class C14284i {

    /* renamed from: a */
    public final String f42199a;

    /* renamed from: b */
    public final String f42200b;

    /* renamed from: c */
    public final String f42201c;

    public C14284i(String str, String name, String base64) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(base64, "base64");
        this.f42199a = str;
        this.f42200b = name;
        this.f42201c = base64;
    }

    /* renamed from: a */
    public final String m50425a() {
        return this.f42201c;
    }

    /* renamed from: b */
    public final String m50426b() {
        return this.f42200b;
    }

    /* renamed from: c */
    public final String m50427c() {
        return this.f42199a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14284i)) {
            return false;
        }
        C14284i c14284i = (C14284i) obj;
        return Intrinsics.areEqual(this.f42199a, c14284i.f42199a) && Intrinsics.areEqual(this.f42200b, c14284i.f42200b) && Intrinsics.areEqual(this.f42201c, c14284i.f42201c);
    }

    public int hashCode() {
        String str = this.f42199a;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.f42200b.hashCode()) * 31) + this.f42201c.hashCode();
    }

    public String toString() {
        return "ShareFile(title=" + this.f42199a + ", name=" + this.f42200b + ", base64=" + this.f42201c + ")";
    }
}
