package ea0;

import ea0.C14208h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ea0.c */
/* loaded from: classes3.dex */
public final class C14203c {

    /* renamed from: a */
    public final C14208h.b f41977a;

    /* renamed from: b */
    public final int f41978b;

    public C14203c(C14208h.b collector, int i11) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        this.f41977a = collector;
        this.f41978b = i11;
    }

    /* renamed from: a */
    public final C14208h.b m50235a() {
        return this.f41977a;
    }

    /* renamed from: b */
    public final int m50236b() {
        return this.f41978b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14203c)) {
            return false;
        }
        C14203c c14203c = (C14203c) obj;
        return Intrinsics.areEqual(this.f41977a, c14203c.f41977a) && this.f41978b == c14203c.f41978b;
    }

    public int hashCode() {
        return (this.f41977a.hashCode() * 31) + this.f41978b;
    }

    public String toString() {
        return "ComposedCollector(collector=" + this.f41977a + ", printMask=" + this.f41978b + ")";
    }

    public /* synthetic */ C14203c(C14208h.b bVar, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i12 & 2) != 0 ? 15 : i11);
    }
}
