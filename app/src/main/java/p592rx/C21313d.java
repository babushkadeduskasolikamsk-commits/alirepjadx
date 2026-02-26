package p592rx;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p761xx.C23048a;

/* renamed from: rx.d */
/* loaded from: classes.dex */
public final class C21313d {

    /* renamed from: a */
    public final byte f63260a;

    /* renamed from: b */
    public final int f63261b;

    public /* synthetic */ C21313d(byte b11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(b11, i11);
    }

    /* renamed from: a */
    public final int m68536a() {
        return this.f63261b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21313d)) {
            return false;
        }
        C21313d c21313d = (C21313d) obj;
        return C23048a.m73010d(this.f63260a, c21313d.f63260a) && this.f63261b == c21313d.f63261b;
    }

    public int hashCode() {
        return (C23048a.m73011e(this.f63260a) * 31) + this.f63261b;
    }

    public String toString() {
        return "AtomTypeId(namespaceId=" + C23048a.m73012f(this.f63260a) + ", id=" + this.f63261b + ")";
    }

    public C21313d(byte b11, int i11) {
        this.f63260a = b11;
        this.f63261b = i11;
    }
}
