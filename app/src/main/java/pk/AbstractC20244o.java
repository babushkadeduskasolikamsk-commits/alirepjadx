package pk;

import com.aliexpress.aer.login.tools.mask.PhoneMask;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pk.o */
/* loaded from: classes4.dex */
public abstract class AbstractC20244o {

    /* renamed from: a */
    public final String f59544a;

    /* renamed from: pk.o$b */
    public static final class b extends AbstractC20244o {

        /* renamed from: b */
        public final String f59546b;

        /* renamed from: c */
        public final PhoneMask f59547c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String number, PhoneMask mask) {
            super(number, null);
            Intrinsics.checkNotNullParameter(number, "number");
            Intrinsics.checkNotNullParameter(mask, "mask");
            this.f59546b = number;
            this.f59547c = mask;
        }

        /* renamed from: b */
        public final PhoneMask m64797b() {
            return this.f59547c;
        }

        /* renamed from: c */
        public final String m64798c() {
            return this.f59546b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f59546b, bVar.f59546b) && Intrinsics.areEqual(this.f59547c, bVar.f59547c);
        }

        public int hashCode() {
            return (this.f59546b.hashCode() * 31) + this.f59547c.hashCode();
        }

        public String toString() {
            return "Phone(number=" + this.f59546b + ", mask=" + this.f59547c + ")";
        }
    }

    public /* synthetic */ AbstractC20244o(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* renamed from: a */
    public final String m64795a() {
        return this.f59544a;
    }

    /* renamed from: pk.o$a */
    public static final class a extends AbstractC20244o {

        /* renamed from: b */
        public final String f59545b;

        public /* synthetic */ a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str);
        }

        /* renamed from: b */
        public final String m64796b() {
            return this.f59545b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f59545b, ((a) obj).f59545b);
        }

        public int hashCode() {
            return this.f59545b.hashCode();
        }

        public String toString() {
            return "Email(email=" + this.f59545b + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String email) {
            super(email, null);
            Intrinsics.checkNotNullParameter(email, "email");
            this.f59545b = email;
        }
    }

    public AbstractC20244o(String str) {
        this.f59544a = str;
    }
}
