package androidx.paging;

import androidx.paging.AbstractC2397p;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.r */
/* loaded from: classes3.dex */
public final class C2402r {

    /* renamed from: d */
    public static final C2402r f8590d;

    /* renamed from: e */
    public static final a f8591e = new a(null);

    /* renamed from: a */
    public final AbstractC2397p f8592a;

    /* renamed from: b */
    public final AbstractC2397p f8593b;

    /* renamed from: c */
    public final AbstractC2397p f8594c;

    /* renamed from: androidx.paging.r$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final C2402r m11328a() {
            return C2402r.f8590d;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        AbstractC2397p.c.a aVar = AbstractC2397p.c.f8588d;
        f8590d = new C2402r(aVar.m11310b(), aVar.m11310b(), aVar.m11310b());
    }

    public C2402r(AbstractC2397p refresh, AbstractC2397p prepend, AbstractC2397p append) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        this.f8592a = refresh;
        this.f8593b = prepend;
        this.f8594c = append;
    }

    /* renamed from: c */
    public static /* synthetic */ C2402r m11321c(C2402r c2402r, AbstractC2397p abstractC2397p, AbstractC2397p abstractC2397p2, AbstractC2397p abstractC2397p3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            abstractC2397p = c2402r.f8592a;
        }
        if ((i11 & 2) != 0) {
            abstractC2397p2 = c2402r.f8593b;
        }
        if ((i11 & 4) != 0) {
            abstractC2397p3 = c2402r.f8594c;
        }
        return c2402r.m11322b(abstractC2397p, abstractC2397p2, abstractC2397p3);
    }

    /* renamed from: b */
    public final C2402r m11322b(AbstractC2397p refresh, AbstractC2397p prepend, AbstractC2397p append) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        return new C2402r(refresh, prepend, append);
    }

    /* renamed from: d */
    public final AbstractC2397p m11323d(LoadType loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i11 = AbstractC2404s.f8596b[loadType.ordinal()];
        if (i11 == 1) {
            return this.f8592a;
        }
        if (i11 == 2) {
            return this.f8594c;
        }
        if (i11 == 3) {
            return this.f8593b;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: e */
    public final AbstractC2397p m11324e() {
        return this.f8594c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2402r)) {
            return false;
        }
        C2402r c2402r = (C2402r) obj;
        return Intrinsics.areEqual(this.f8592a, c2402r.f8592a) && Intrinsics.areEqual(this.f8593b, c2402r.f8593b) && Intrinsics.areEqual(this.f8594c, c2402r.f8594c);
    }

    /* renamed from: f */
    public final AbstractC2397p m11325f() {
        return this.f8593b;
    }

    /* renamed from: g */
    public final AbstractC2397p m11326g() {
        return this.f8592a;
    }

    /* renamed from: h */
    public final C2402r m11327h(LoadType loadType, AbstractC2397p newState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i11 = AbstractC2404s.f8595a[loadType.ordinal()];
        if (i11 == 1) {
            return m11321c(this, null, null, newState, 3, null);
        }
        if (i11 == 2) {
            return m11321c(this, null, newState, null, 5, null);
        }
        if (i11 == 3) {
            return m11321c(this, newState, null, null, 6, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    public int hashCode() {
        AbstractC2397p abstractC2397p = this.f8592a;
        int iHashCode = (abstractC2397p != null ? abstractC2397p.hashCode() : 0) * 31;
        AbstractC2397p abstractC2397p2 = this.f8593b;
        int iHashCode2 = (iHashCode + (abstractC2397p2 != null ? abstractC2397p2.hashCode() : 0)) * 31;
        AbstractC2397p abstractC2397p3 = this.f8594c;
        return iHashCode2 + (abstractC2397p3 != null ? abstractC2397p3.hashCode() : 0);
    }

    public String toString() {
        return "LoadStates(refresh=" + this.f8592a + ", prepend=" + this.f8593b + ", append=" + this.f8594c + ")";
    }
}
