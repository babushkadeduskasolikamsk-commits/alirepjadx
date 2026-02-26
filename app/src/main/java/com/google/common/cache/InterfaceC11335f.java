package com.google.common.cache;

import com.google.common.base.InterfaceC11259g;
import com.google.common.collect.ImmutableMap;

/* renamed from: com.google.common.cache.f */
/* loaded from: classes5.dex */
public interface InterfaceC11335f extends InterfaceC11332c, InterfaceC11259g {
    @Override // com.google.common.base.InterfaceC11259g
    Object apply(Object obj);

    Object get(Object obj);

    ImmutableMap getAll(Iterable iterable);

    Object getUnchecked(Object obj);

    void refresh(Object obj);
}
