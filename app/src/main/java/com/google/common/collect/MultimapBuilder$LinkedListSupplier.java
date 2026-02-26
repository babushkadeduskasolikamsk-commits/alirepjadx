package com.google.common.collect;

import com.google.common.base.InterfaceC11271s;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes5.dex */
enum MultimapBuilder$LinkedListSupplier implements InterfaceC11271s {
    INSTANCE;

    public static <V> InterfaceC11271s instance() {
        return INSTANCE;
    }

    @Override // com.google.common.base.InterfaceC11271s
    public List<?> get() {
        return new LinkedList();
    }
}
