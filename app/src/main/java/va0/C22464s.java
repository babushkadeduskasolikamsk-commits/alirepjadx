package va0;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.C18696n0;
import kotlinx.serialization.modules.AbstractC18721b;
import kotlinx.serialization.modules.AbstractC18722c;

/* renamed from: va0.s */
/* loaded from: classes3.dex */
public final class C22464s extends AbstractC22443a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22464s(C22450e configuration, AbstractC18721b module) {
        super(configuration, module, null);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(module, "module");
        m71737i();
    }

    /* renamed from: i */
    public final void m71737i() {
        if (Intrinsics.areEqual(mo65355a(), AbstractC18722c.m60270a())) {
            return;
        }
        mo65355a().mo60264a(new C18696n0(m71659f().m71692p(), m71659f().m71681e()));
    }
}
