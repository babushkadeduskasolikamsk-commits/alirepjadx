package kotlinx.datetime.format;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.StringFieldFormatDirective;

/* renamed from: kotlinx.datetime.format.d0 */
/* loaded from: classes6.dex */
public final class C18574d0 extends StringFieldFormatDirective {

    /* renamed from: c */
    public final Set f53917c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18574d0(Set knownZones) {
        super(DateTimeComponentsKt.m59581c(), knownZones);
        Intrinsics.checkNotNullParameter(knownZones, "knownZones");
        this.f53917c = knownZones;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18574d0) && Intrinsics.areEqual(((C18574d0) obj).f53917c, this.f53917c);
    }

    public int hashCode() {
        return this.f53917c.hashCode();
    }
}
