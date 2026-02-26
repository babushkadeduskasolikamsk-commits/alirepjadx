package be0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: be0.b */
/* loaded from: classes6.dex */
public final class C3376b {

    /* renamed from: a */
    public final String f11910a;

    /* renamed from: b */
    public final Object f11911b;

    public C3376b(String instanceId, Object obj) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.f11910a = instanceId;
        this.f11911b = obj;
    }

    /* renamed from: a */
    public final String m15187a() {
        return this.f11910a;
    }

    /* renamed from: b */
    public final Object m15188b() {
        return this.f11911b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3376b)) {
            return false;
        }
        C3376b c3376b = (C3376b) obj;
        return Intrinsics.areEqual(this.f11910a, c3376b.f11910a) && Intrinsics.areEqual(this.f11911b, c3376b.f11911b);
    }

    public int hashCode() {
        int iHashCode = this.f11910a.hashCode() * 31;
        Object obj = this.f11911b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "WidgetInstanceParams(instanceId=" + this.f11910a + ", params=" + this.f11911b + ")";
    }
}
