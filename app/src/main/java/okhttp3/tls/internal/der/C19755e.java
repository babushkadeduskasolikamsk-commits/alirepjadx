package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: okhttp3.tls.internal.der.e */
/* loaded from: classes6.dex */
public final class C19755e {

    /* renamed from: a */
    public final ByteString f58250a;

    /* renamed from: b */
    public final int f58251b;

    public C19755e(ByteString byteString, int i11) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        this.f58250a = byteString;
        this.f58251b = i11;
    }

    /* renamed from: a */
    public final ByteString m63463a() {
        return this.f58250a;
    }

    /* renamed from: b */
    public final int m63464b() {
        return this.f58251b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19755e)) {
            return false;
        }
        C19755e c19755e = (C19755e) obj;
        return Intrinsics.areEqual(this.f58250a, c19755e.f58250a) && this.f58251b == c19755e.f58251b;
    }

    public int hashCode() {
        return (this.f58250a.hashCode() * 31) + this.f58251b;
    }

    public String toString() {
        return "BitString(byteString=" + this.f58250a + ", unusedBitsCount=" + this.f58251b + ")";
    }
}
