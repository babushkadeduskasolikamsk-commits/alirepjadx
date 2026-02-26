package f70;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: f70.a */
/* loaded from: classes4.dex */
public final class C14451a {

    /* renamed from: a */
    public final String f42760a;

    public C14451a(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f42760a = value;
    }

    /* renamed from: a */
    public final String m50879a() {
        return this.f42760a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14451a) && Intrinsics.areEqual(this.f42760a, ((C14451a) obj).f42760a);
    }

    public int hashCode() {
        return this.f42760a.hashCode();
    }

    public String toString() {
        return "SessionId(value=" + this.f42760a + ")";
    }
}
