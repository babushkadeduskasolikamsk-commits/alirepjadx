package x80;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import o60.InterfaceC19582e;

/* renamed from: x80.d */
/* loaded from: classes4.dex */
public abstract class AbstractC22942d extends AbstractC19579b {

    /* renamed from: a */
    public final String f67913a;

    /* renamed from: b */
    public final Map f67914b;

    /* renamed from: c */
    public final String f67915c;

    /* renamed from: x80.d$a */
    public static final class a extends AbstractC22942d implements InterfaceC19582e {

        /* renamed from: d */
        public final String f67916d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String orderToken) {
            super("pay_intent_start", MapsKt.mapOf(TuplesKt.m57998to("order_token", orderToken)), "Платежный контракт вызван");
            Intrinsics.checkNotNullParameter(orderToken, "orderToken");
            this.f67916d = orderToken;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f67916d, ((a) obj).f67916d);
        }

        public int hashCode() {
            return this.f67916d.hashCode();
        }

        public String toString() {
            return "PayIntentStart(orderToken=" + this.f67916d + ")";
        }
    }

    public AbstractC22942d(String name, Map additionalParams, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f67913a = name;
        this.f67914b = additionalParams;
        this.f67915c = description;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: a */
    public Map mo48054a() {
        return this.f67914b;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: c */
    public String mo48055c() {
        return this.f67913a;
    }
}
