package coil.size;

import coil.size.AbstractC3809c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.size.g */
/* loaded from: classes3.dex */
public final class C3813g {

    /* renamed from: c */
    public static final a f13097c = new a(null);

    /* renamed from: d */
    public static final C3813g f13098d;

    /* renamed from: a */
    public final AbstractC3809c f13099a;

    /* renamed from: b */
    public final AbstractC3809c f13100b;

    /* renamed from: coil.size.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        AbstractC3809c.b bVar = AbstractC3809c.b.f13092a;
        f13098d = new C3813g(bVar, bVar);
    }

    public C3813g(AbstractC3809c abstractC3809c, AbstractC3809c abstractC3809c2) {
        this.f13099a = abstractC3809c;
        this.f13100b = abstractC3809c2;
    }

    /* renamed from: a */
    public final AbstractC3809c m16488a() {
        return this.f13099a;
    }

    /* renamed from: b */
    public final AbstractC3809c m16489b() {
        return this.f13100b;
    }

    /* renamed from: c */
    public final AbstractC3809c m16490c() {
        return this.f13100b;
    }

    /* renamed from: d */
    public final AbstractC3809c m16491d() {
        return this.f13099a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3813g)) {
            return false;
        }
        C3813g c3813g = (C3813g) obj;
        return Intrinsics.areEqual(this.f13099a, c3813g.f13099a) && Intrinsics.areEqual(this.f13100b, c3813g.f13100b);
    }

    public int hashCode() {
        return (this.f13099a.hashCode() * 31) + this.f13100b.hashCode();
    }

    public String toString() {
        return "Size(width=" + this.f13099a + ", height=" + this.f13100b + ')';
    }
}
