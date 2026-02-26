package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.a4 */
/* loaded from: classes6.dex */
public final class C16121a4 extends AbstractC15837O7 {
    @Override // io.appmetrica.analytics.impl.AbstractC15837O7
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean mo53829a(@NotNull C15904R3 c15904r3, @NotNull C15904R3 c15904r32) {
        if (AbstractC16391kn.m55075a(c15904r32.f46760a)) {
            return true;
        }
        if (AbstractC16391kn.m55075a(c15904r3.f46760a)) {
            return false;
        }
        EnumC15861P7 enumC15861P7 = c15904r3.f46761b;
        if (enumC15861P7 == EnumC15861P7.f46652c) {
            if (((Number) this.f46630a.m55208a(enumC15861P7)).intValue() >= ((Number) this.f46630a.m55208a(c15904r32.f46761b)).intValue()) {
                return true;
            }
        } else if (((Number) this.f46630a.m55208a(enumC15861P7)).intValue() > ((Number) this.f46630a.m55208a(c15904r32.f46761b)).intValue()) {
            return true;
        }
        return false;
    }
}
