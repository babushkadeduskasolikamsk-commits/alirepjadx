package va0;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractC18710u0;
import sa0.InterfaceC21492f;

/* renamed from: va0.u */
/* loaded from: classes3.dex */
public final class C22466u extends JsonPrimitive {

    /* renamed from: a */
    public final boolean f66777a;

    /* renamed from: b */
    public final InterfaceC21492f f66778b;

    /* renamed from: c */
    public final String f66779c;

    public /* synthetic */ C22466u(Object obj, boolean z11, InterfaceC21492f interfaceC21492f, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z11, (i11 & 4) != 0 ? null : interfaceC21492f);
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    /* renamed from: b */
    public String mo59971b() {
        return this.f66779c;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    /* renamed from: d */
    public boolean mo59972d() {
        return this.f66777a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C22466u.class != obj.getClass()) {
            return false;
        }
        C22466u c22466u = (C22466u) obj;
        return mo59972d() == c22466u.mo59972d() && Intrinsics.areEqual(mo59971b(), c22466u.mo59971b());
    }

    /* renamed from: f */
    public final InterfaceC21492f m71740f() {
        return this.f66778b;
    }

    public int hashCode() {
        return (AbstractC2394o.m11299a(mo59972d()) * 31) + mo59971b().hashCode();
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public String toString() {
        if (!mo59972d()) {
            return mo59971b();
        }
        StringBuilder sb2 = new StringBuilder();
        AbstractC18710u0.m60236c(sb2, mo59971b());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22466u(Object body, boolean z11, InterfaceC21492f interfaceC21492f) {
        super(null);
        Intrinsics.checkNotNullParameter(body, "body");
        this.f66777a = z11;
        this.f66778b = interfaceC21492f;
        this.f66779c = body.toString();
        if (interfaceC21492f != null && !interfaceC21492f.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
