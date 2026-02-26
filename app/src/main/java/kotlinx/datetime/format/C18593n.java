package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.n */
/* loaded from: classes6.dex */
public final class C18593n extends NamedUnsignedIntFieldFormatDirective {

    /* renamed from: d */
    public final DayOfWeekNames f54011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18593n(DayOfWeekNames names) {
        super(DateFields.f53858a.m59563b(), names.m59583b(), "dayOfWeekName");
        Intrinsics.checkNotNullParameter(names, "names");
        this.f54011d = names;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18593n) && Intrinsics.areEqual(this.f54011d.m59583b(), ((C18593n) obj).f54011d.m59583b());
    }

    public int hashCode() {
        return this.f54011d.m59583b().hashCode();
    }
}
