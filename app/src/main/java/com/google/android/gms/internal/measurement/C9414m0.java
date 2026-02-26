package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.m0 */
/* loaded from: classes5.dex */
public final class C9414m0 extends AbstractC9613y {
    @Override // com.google.android.gms.internal.measurement.AbstractC9613y
    /* renamed from: a */
    public final InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list) {
        if (str == null || str.isEmpty() || !c9486q4.m35423d(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        InterfaceC9498r interfaceC9498rM35427h = c9486q4.m35427h(str);
        if (interfaceC9498rM35427h instanceof AbstractC9379k) {
            return ((AbstractC9379k) interfaceC9498rM35427h).mo34726a(c9486q4, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
