package androidx.privacysandbox.ads.adservices.appsetid;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.appsetid.a */
/* loaded from: classes3.dex */
public final class C2469a {

    /* renamed from: c */
    public static final a f8926c = new a(null);

    /* renamed from: a */
    public final String f8927a;

    /* renamed from: b */
    public final int f8928b;

    /* renamed from: androidx.privacysandbox.ads.adservices.appsetid.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C2469a(String id2, int i11) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f8927a = id2;
        this.f8928b = i11;
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("Scope undefined.");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2469a)) {
            return false;
        }
        C2469a c2469a = (C2469a) obj;
        return Intrinsics.areEqual(this.f8927a, c2469a.f8927a) && this.f8928b == c2469a.f8928b;
    }

    public int hashCode() {
        return (this.f8927a.hashCode() * 31) + this.f8928b;
    }

    public String toString() {
        return "AppSetId: id=" + this.f8927a + ", scope=" + (this.f8928b == 1 ? "SCOPE_APP" : "SCOPE_DEVELOPER");
    }
}
