package p221fl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: fl.a */
/* loaded from: classes4.dex */
public final class C14507a {

    /* renamed from: a */
    public final int f42886a;

    /* renamed from: b */
    public final String f42887b;

    public C14507a(int i11, String regex) {
        Intrinsics.checkNotNullParameter(regex, "regex");
        this.f42886a = i11;
        this.f42887b = regex;
    }

    /* renamed from: a */
    public final int m51054a() {
        return this.f42886a;
    }

    /* renamed from: b */
    public final String m51055b() {
        return this.f42887b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14507a)) {
            return false;
        }
        C14507a c14507a = (C14507a) obj;
        return this.f42886a == c14507a.f42886a && Intrinsics.areEqual(this.f42887b, c14507a.f42887b);
    }

    public int hashCode() {
        return (this.f42886a * 31) + this.f42887b.hashCode();
    }

    public String toString() {
        return "Rule(description=" + this.f42886a + ", regex=" + this.f42887b + ")";
    }
}
