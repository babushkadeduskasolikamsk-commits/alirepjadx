package p724wx;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p761xx.C23048a;

/* renamed from: wx.a */
/* loaded from: classes.dex */
public final class C22840a {

    /* renamed from: a */
    public final byte f67759a;

    /* renamed from: b */
    public final int f67760b;

    public /* synthetic */ C22840a(byte b11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(b11, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22840a)) {
            return false;
        }
        C22840a c22840a = (C22840a) obj;
        return C23048a.m73010d(this.f67759a, c22840a.f67759a) && this.f67760b == c22840a.f67760b;
    }

    public int hashCode() {
        return (C23048a.m73011e(this.f67759a) * 31) + this.f67760b;
    }

    public String toString() {
        return "FunctionId(namespaceId=" + C23048a.m73012f(this.f67759a) + ", id=" + this.f67760b + ")";
    }

    public C22840a(byte b11, int i11) {
        this.f67759a = b11;
        this.f67760b = i11;
    }
}
