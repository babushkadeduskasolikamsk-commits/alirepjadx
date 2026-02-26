package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.z */
/* loaded from: classes6.dex */
public final class C18605z extends NamedUnsignedIntFieldFormatDirective {

    /* renamed from: d */
    public final MonthNames f54045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18605z(MonthNames names) {
        super(DateFields.f53858a.m59564c(), names.m59596b(), "monthName");
        Intrinsics.checkNotNullParameter(names, "names");
        this.f54045d = names;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18605z) && Intrinsics.areEqual(this.f54045d.m59596b(), ((C18605z) obj).f54045d.m59596b());
    }

    public int hashCode() {
        return this.f54045d.m59596b().hashCode();
    }
}
