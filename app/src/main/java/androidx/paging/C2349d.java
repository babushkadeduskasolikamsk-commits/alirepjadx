package androidx.paging;

import androidx.paging.AbstractC2397p;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.d */
/* loaded from: classes3.dex */
public final class C2349d {

    /* renamed from: f */
    public static final C2349d f8486f;

    /* renamed from: g */
    public static final a f8487g = new a(null);

    /* renamed from: a */
    public final AbstractC2397p f8488a;

    /* renamed from: b */
    public final AbstractC2397p f8489b;

    /* renamed from: c */
    public final AbstractC2397p f8490c;

    /* renamed from: d */
    public final C2402r f8491d;

    /* renamed from: e */
    public final C2402r f8492e;

    /* renamed from: androidx.paging.d$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        AbstractC2397p.c.a aVar = AbstractC2397p.c.f8588d;
        f8486f = new C2349d(aVar.m11310b(), aVar.m11310b(), aVar.m11310b(), C2402r.f8591e.m11328a(), null, 16, null);
    }

    public C2349d(AbstractC2397p refresh, AbstractC2397p prepend, AbstractC2397p append, C2402r source, C2402r c2402r) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f8488a = refresh;
        this.f8489b = prepend;
        this.f8490c = append;
        this.f8491d = source;
        this.f8492e = c2402r;
    }

    /* renamed from: a */
    public final void m11179a(Function3 op2) {
        Intrinsics.checkNotNullParameter(op2, "op");
        C2402r c2402r = this.f8491d;
        LoadType loadType = LoadType.REFRESH;
        AbstractC2397p abstractC2397pM11326g = c2402r.m11326g();
        Boolean bool = Boolean.FALSE;
        op2.invoke(loadType, bool, abstractC2397pM11326g);
        LoadType loadType2 = LoadType.PREPEND;
        op2.invoke(loadType2, bool, c2402r.m11325f());
        LoadType loadType3 = LoadType.APPEND;
        op2.invoke(loadType3, bool, c2402r.m11324e());
        C2402r c2402r2 = this.f8492e;
        if (c2402r2 != null) {
            AbstractC2397p abstractC2397pM11326g2 = c2402r2.m11326g();
            Boolean bool2 = Boolean.TRUE;
            op2.invoke(loadType, bool2, abstractC2397pM11326g2);
            op2.invoke(loadType2, bool2, c2402r2.m11325f());
            op2.invoke(loadType3, bool2, c2402r2.m11324e());
        }
    }

    /* renamed from: b */
    public final AbstractC2397p m11180b() {
        return this.f8490c;
    }

    /* renamed from: c */
    public final C2402r m11181c() {
        return this.f8492e;
    }

    /* renamed from: d */
    public final AbstractC2397p m11182d() {
        return this.f8489b;
    }

    /* renamed from: e */
    public final AbstractC2397p m11183e() {
        return this.f8488a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C2349d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.CombinedLoadStates");
        }
        C2349d c2349d = (C2349d) obj;
        return Intrinsics.areEqual(this.f8488a, c2349d.f8488a) && Intrinsics.areEqual(this.f8489b, c2349d.f8489b) && Intrinsics.areEqual(this.f8490c, c2349d.f8490c) && Intrinsics.areEqual(this.f8491d, c2349d.f8491d) && Intrinsics.areEqual(this.f8492e, c2349d.f8492e);
    }

    /* renamed from: f */
    public final C2402r m11184f() {
        return this.f8491d;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f8488a.hashCode() * 31) + this.f8489b.hashCode()) * 31) + this.f8490c.hashCode()) * 31) + this.f8491d.hashCode()) * 31;
        C2402r c2402r = this.f8492e;
        return iHashCode + (c2402r != null ? c2402r.hashCode() : 0);
    }

    public String toString() {
        return "CombinedLoadStates(refresh=" + this.f8488a + ", prepend=" + this.f8489b + ", append=" + this.f8490c + AVFSCacheConstants.COMMA_SEP + "source=" + this.f8491d + ", mediator=" + this.f8492e + ')';
    }

    public /* synthetic */ C2349d(AbstractC2397p abstractC2397p, AbstractC2397p abstractC2397p2, AbstractC2397p abstractC2397p3, C2402r c2402r, C2402r c2402r2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2397p, abstractC2397p2, abstractC2397p3, c2402r, (i11 & 16) != 0 ? null : c2402r2);
    }
}
