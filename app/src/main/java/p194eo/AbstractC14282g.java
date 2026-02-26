package p194eo;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: eo.g */
/* loaded from: classes4.dex */
public abstract class AbstractC14282g {

    /* renamed from: eo.g$a */
    public static final class a extends AbstractC14282g {

        /* renamed from: a */
        public final String f42193a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f42193a = text;
        }

        /* renamed from: a */
        public final String m50418a() {
            return this.f42193a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f42193a, ((a) obj).f42193a);
        }

        public int hashCode() {
            return this.f42193a.hashCode();
        }

        public String toString() {
            return "GenericReason(text=" + this.f42193a + ")";
        }
    }

    /* renamed from: eo.g$b */
    public static final class b extends AbstractC14282g {

        /* renamed from: a */
        public static final b f42194a = new b();

        public b() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC14282g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC14282g() {
    }
}
