package p560rm;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rm.c */
/* loaded from: classes4.dex */
public abstract class AbstractC20851c {

    /* renamed from: rm.c$a */
    public static final class a extends AbstractC20851c {

        /* renamed from: a */
        public final int f61707a;

        public a(int i11) {
            super(null);
            this.f61707a = i11;
        }

        /* renamed from: a */
        public final int m66732a() {
            return this.f61707a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f61707a == ((a) obj).f61707a;
        }

        public int hashCode() {
            return this.f61707a;
        }

        public String toString() {
            return "Error(code=" + this.f61707a + ")";
        }
    }

    /* renamed from: rm.c$b */
    public static final class b extends AbstractC20851c {

        /* renamed from: a */
        public final boolean f61708a;

        /* renamed from: b */
        public final String f61709b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z11, String identifier) {
            super(null);
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            this.f61708a = z11;
            this.f61709b = identifier;
        }

        /* renamed from: a */
        public final String m66733a() {
            return this.f61709b;
        }

        /* renamed from: b */
        public final boolean m66734b() {
            return this.f61708a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f61708a == bVar.f61708a && Intrinsics.areEqual(this.f61709b, bVar.f61709b);
        }

        public int hashCode() {
            return (AbstractC2394o.m11299a(this.f61708a) * 31) + this.f61709b.hashCode();
        }

        public String toString() {
            return "Success(isChecked=" + this.f61708a + ", identifier=" + this.f61709b + ")";
        }
    }

    public /* synthetic */ AbstractC20851c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC20851c() {
    }
}
