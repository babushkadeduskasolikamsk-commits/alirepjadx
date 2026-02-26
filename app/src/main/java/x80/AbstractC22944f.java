package x80;

import androidx.paging.AbstractC2394o;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o60.AbstractC19579b;
import o60.InterfaceC19582e;

/* renamed from: x80.f */
/* loaded from: classes4.dex */
public abstract class AbstractC22944f extends AbstractC19579b {

    /* renamed from: a */
    public final String f67924a;

    /* renamed from: b */
    public final Map f67925b;

    /* renamed from: c */
    public final String f67926c;

    /* renamed from: x80.f$a */
    public static final class a extends AbstractC22944f implements InterfaceC19582e {

        /* renamed from: d */
        public final boolean f67927d;

        public a(boolean z11) {
            super("create_payment_session", MapsKt.mapOf(TuplesKt.m57998to("is_internal_session", String.valueOf(z11))), "Платежная сессия создана", null);
            this.f67927d = z11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f67927d == ((a) obj).f67927d;
        }

        public int hashCode() {
            return AbstractC2394o.m11299a(this.f67927d);
        }

        public String toString() {
            return "CreatePaymentSession(isInternalSession=" + this.f67927d + ")";
        }
    }

    public /* synthetic */ AbstractC22944f(String str, Map map, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, str2);
    }

    @Override // o60.AbstractC19579b
    /* renamed from: a */
    public Map mo48054a() {
        return this.f67925b;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: c */
    public String mo48055c() {
        return this.f67924a;
    }

    public AbstractC22944f(String str, Map map, String str2) {
        this.f67924a = str;
        this.f67925b = map;
        this.f67926c = str2;
    }
}
