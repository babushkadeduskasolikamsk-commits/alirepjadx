package p400lw;

import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: lw.g */
/* loaded from: classes.dex */
public abstract class AbstractC18993g {

    /* renamed from: lw.g$a */
    public static final class a extends AbstractC18993g {

        /* renamed from: a */
        public static final a f55356a = new a();

        public a() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -883485968;
        }

        public String toString() {
            return "Full";
        }
    }

    /* renamed from: lw.g$b */
    public static final class b extends AbstractC18993g {

        /* renamed from: c */
        public static final a f55357c = new a(null);

        /* renamed from: d */
        public static final b f55358d = new b(SetsKt.emptySet(), CollectionsKt.emptyList());

        /* renamed from: a */
        public final Set f55359a;

        /* renamed from: b */
        public final List f55360b;

        /* renamed from: lw.g$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final b m60949a() {
                return b.f55358d;
            }

            public a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Set nodes, List toArrayAddition) {
            super(null);
            Intrinsics.checkNotNullParameter(nodes, "nodes");
            Intrinsics.checkNotNullParameter(toArrayAddition, "toArrayAddition");
            this.f55359a = nodes;
            this.f55360b = toArrayAddition;
        }

        /* renamed from: b */
        public final Set m60947b() {
            return this.f55359a;
        }

        /* renamed from: c */
        public final List m60948c() {
            return this.f55360b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f55359a, bVar.f55359a) && Intrinsics.areEqual(this.f55360b, bVar.f55360b);
        }

        public int hashCode() {
            return (this.f55359a.hashCode() * 31) + this.f55360b.hashCode();
        }

        public String toString() {
            return "Partial(nodes=" + this.f55359a + ", toArrayAddition=" + this.f55360b + ")";
        }
    }

    public /* synthetic */ AbstractC18993g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC18993g() {
    }
}
