package coil.size;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: coil.size.c */
/* loaded from: classes3.dex */
public abstract class AbstractC3809c {

    /* renamed from: coil.size.c$a */
    public static final class a extends AbstractC3809c {

        /* renamed from: a */
        public final int f13091a;

        public a(int i11) {
            super(null);
            this.f13091a = i11;
            if (i11 <= 0) {
                throw new IllegalArgumentException("px must be > 0.");
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f13091a == ((a) obj).f13091a;
        }

        public int hashCode() {
            return this.f13091a;
        }

        public String toString() {
            return String.valueOf(this.f13091a);
        }
    }

    /* renamed from: coil.size.c$b */
    public static final class b extends AbstractC3809c {

        /* renamed from: a */
        public static final b f13092a = new b();

        public b() {
            super(null);
        }

        public String toString() {
            return "Dimension.Undefined";
        }
    }

    public /* synthetic */ AbstractC3809c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC3809c() {
    }
}
