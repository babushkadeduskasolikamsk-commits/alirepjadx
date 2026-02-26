package com.google.common.collect;

import java.util.Set;

/* renamed from: com.google.common.collect.r0 */
/* loaded from: classes5.dex */
public interface InterfaceC11620r0 {
    Set asRanges();

    InterfaceC11620r0 complement();

    boolean encloses(Range range);

    boolean isEmpty();

    void removeAll(InterfaceC11620r0 interfaceC11620r0);
}
