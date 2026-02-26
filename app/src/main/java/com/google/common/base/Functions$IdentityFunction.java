package com.google.common.base;

import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
enum Functions$IdentityFunction implements InterfaceC11259g {
    INSTANCE;

    @Override // com.google.common.base.InterfaceC11259g
    @CheckForNull
    public Object apply(@CheckForNull Object obj) {
        return obj;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.identity()";
    }
}
