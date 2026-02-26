package bz;

import java.util.Arrays;
import p797yy.C23271c;

/* renamed from: bz.h */
/* loaded from: classes.dex */
public final class C3477h {

    /* renamed from: a */
    public final C23271c f12138a;

    /* renamed from: b */
    public final byte[] f12139b;

    public C3477h(C23271c c23271c, byte[] bArr) {
        if (c23271c == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f12138a = c23271c;
        this.f12139b = bArr;
    }

    /* renamed from: a */
    public byte[] m15420a() {
        return this.f12139b;
    }

    /* renamed from: b */
    public C23271c m15421b() {
        return this.f12138a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3477h)) {
            return false;
        }
        C3477h c3477h = (C3477h) obj;
        if (this.f12138a.equals(c3477h.f12138a)) {
            return Arrays.equals(this.f12139b, c3477h.f12139b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f12138a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f12139b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f12138a + ", bytes=[...]}";
    }
}
