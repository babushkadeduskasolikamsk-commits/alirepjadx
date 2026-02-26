package p560rm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rm.b */
/* loaded from: classes4.dex */
public abstract class AbstractC20850b {

    /* renamed from: rm.b$a */
    public static final class a extends AbstractC20850b {

        /* renamed from: a */
        public final String f61704a;

        /* renamed from: b */
        public final Exception f61705b;

        public a(String str, Exception exc) {
            super(null);
            this.f61704a = str;
            this.f61705b = exc;
        }

        /* renamed from: a */
        public final String m66730a() {
            return this.f61704a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f61704a, aVar.f61704a) && Intrinsics.areEqual(this.f61705b, aVar.f61705b);
        }

        public int hashCode() {
            String str = this.f61704a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Exception exc = this.f61705b;
            return iHashCode + (exc != null ? exc.hashCode() : 0);
        }

        public String toString() {
            return "Failed(message=" + this.f61704a + ", exception=" + this.f61705b + ")";
        }
    }

    /* renamed from: rm.b$b */
    public static final class b extends AbstractC20850b {

        /* renamed from: a */
        public final Object f61706a;

        public b(Object obj) {
            super(null);
            this.f61706a = obj;
        }

        /* renamed from: a */
        public final Object m66731a() {
            return this.f61706a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f61706a, ((b) obj).f61706a);
        }

        public int hashCode() {
            Object obj = this.f61706a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.f61706a + ")";
        }
    }

    public /* synthetic */ AbstractC20850b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC20850b() {
    }
}
