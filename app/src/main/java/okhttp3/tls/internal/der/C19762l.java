package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: okhttp3.tls.internal.der.l */
/* loaded from: classes6.dex */
public final class C19762l {

    /* renamed from: a */
    public final long f58280a;

    /* renamed from: b */
    public final C19751a f58281b;

    /* renamed from: c */
    public final ByteString f58282c;

    public C19762l(long j11, C19751a algorithmIdentifier, ByteString privateKey) {
        Intrinsics.checkNotNullParameter(algorithmIdentifier, "algorithmIdentifier");
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        this.f58280a = j11;
        this.f58281b = algorithmIdentifier;
        this.f58282c = privateKey;
    }

    /* renamed from: a */
    public final C19751a m63526a() {
        return this.f58281b;
    }

    /* renamed from: b */
    public final ByteString m63527b() {
        return this.f58282c;
    }

    /* renamed from: c */
    public final long m63528c() {
        return this.f58280a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19762l)) {
            return false;
        }
        C19762l c19762l = (C19762l) obj;
        return this.f58280a == c19762l.f58280a && Intrinsics.areEqual(this.f58281b, c19762l.f58281b) && Intrinsics.areEqual(this.f58282c, c19762l.f58282c);
    }

    public int hashCode() {
        return (((((int) this.f58280a) * 31) + this.f58281b.hashCode()) * 31) + this.f58282c.hashCode();
    }

    public String toString() {
        return "PrivateKeyInfo(version=" + this.f58280a + ", algorithmIdentifier=" + this.f58281b + ", privateKey=" + this.f58282c + ")";
    }
}
