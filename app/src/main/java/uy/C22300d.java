package uy;

import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;

/* renamed from: uy.d */
/* loaded from: classes.dex */
public final class C22300d {

    /* renamed from: e */
    public static final a f66325e = new a(null);

    /* renamed from: a */
    public final AbstractC22301e.b f66326a;

    /* renamed from: b */
    public final AbstractC22301e.b f66327b;

    /* renamed from: c */
    public final AbstractC22301e.b f66328c;

    /* renamed from: d */
    public final AbstractC22301e.b f66329d;

    /* renamed from: uy.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C22300d m71173a(Object obj) {
            if (obj instanceof C22300d) {
                return (C22300d) obj;
            }
            if (!(obj instanceof Map)) {
                return null;
            }
            Map map = (Map) obj;
            Object obj2 = map.get("leftTop");
            Object obj3 = map.get("rightTop");
            Object obj4 = map.get("leftBottom");
            Object obj5 = map.get("rightBottom");
            ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
            return new C22300d(c8855a.m33479c(obj2), c8855a.m33479c(obj3), c8855a.m33479c(obj4), c8855a.m33479c(obj5));
        }

        public a() {
        }
    }

    public C22300d(AbstractC22301e.b bVar, AbstractC22301e.b bVar2, AbstractC22301e.b bVar3, AbstractC22301e.b bVar4) {
        this.f66326a = bVar;
        this.f66327b = bVar2;
        this.f66328c = bVar3;
        this.f66329d = bVar4;
    }

    /* renamed from: a */
    public final AbstractC22301e.b m71169a() {
        return this.f66328c;
    }

    /* renamed from: b */
    public final AbstractC22301e.b m71170b() {
        return this.f66326a;
    }

    /* renamed from: c */
    public final AbstractC22301e.b m71171c() {
        return this.f66329d;
    }

    /* renamed from: d */
    public final AbstractC22301e.b m71172d() {
        return this.f66327b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22300d)) {
            return false;
        }
        C22300d c22300d = (C22300d) obj;
        return Intrinsics.areEqual(this.f66326a, c22300d.f66326a) && Intrinsics.areEqual(this.f66327b, c22300d.f66327b) && Intrinsics.areEqual(this.f66328c, c22300d.f66328c) && Intrinsics.areEqual(this.f66329d, c22300d.f66329d);
    }

    public int hashCode() {
        AbstractC22301e.b bVar = this.f66326a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        AbstractC22301e.b bVar2 = this.f66327b;
        int iHashCode2 = (iHashCode + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        AbstractC22301e.b bVar3 = this.f66328c;
        int iHashCode3 = (iHashCode2 + (bVar3 == null ? 0 : bVar3.hashCode())) * 31;
        AbstractC22301e.b bVar4 = this.f66329d;
        return iHashCode3 + (bVar4 != null ? bVar4.hashCode() : 0);
    }

    public String toString() {
        return "FusionCornersRadius(leftTop=" + this.f66326a + ", rightTop=" + this.f66327b + ", leftBottom=" + this.f66328c + ", rightBottom=" + this.f66329d + ")";
    }
}
