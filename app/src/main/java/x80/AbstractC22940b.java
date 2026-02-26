package x80;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19578a;
import o60.AbstractC19579b;
import p005a1.AbstractC0051k;

/* renamed from: x80.b */
/* loaded from: classes4.dex */
public abstract class AbstractC22940b extends AbstractC19579b {

    /* renamed from: a */
    public final String f67908a;

    /* renamed from: b */
    public final String f67909b;

    /* renamed from: c */
    public final Map f67910c;

    /* renamed from: d */
    public final AbstractC19578a f67911d;

    /* renamed from: x80.b$a */
    public static final class a extends AbstractC22940b {

        /* renamed from: e */
        public final long f67912e;

        public a(long j11) {
            super("launch_contract_from_button", "Запуск контракта из кнопки", MapsKt.mapOf(TuplesKt.m57998to("time", String.valueOf(j11))), null, 8, null);
            this.f67912e = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f67912e == ((a) obj).f67912e;
        }

        public int hashCode() {
            return AbstractC0051k.m126a(this.f67912e);
        }

        public String toString() {
            return "ContractLaunchFromButton(time=" + this.f67912e + ")";
        }
    }

    public /* synthetic */ AbstractC22940b(String str, String str2, Map map, AbstractC19578a abstractC19578a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? MapsKt.emptyMap() : map, (i11 & 8) != 0 ? null : abstractC19578a);
    }

    @Override // o60.AbstractC19579b
    /* renamed from: a */
    public Map mo48054a() {
        return this.f67910c;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: b */
    public AbstractC19578a mo62598b() {
        return this.f67911d;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: c */
    public String mo48055c() {
        return this.f67908a;
    }

    public AbstractC22940b(String name, String description, Map additionalParams, AbstractC19578a abstractC19578a) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        this.f67908a = name;
        this.f67909b = description;
        this.f67910c = additionalParams;
        this.f67911d = abstractC19578a;
    }
}
