package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;

@DoNotMock
@Beta
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public interface Funnel<T> extends Serializable {
    void funnel(@ParametricNullness T t11, InterfaceC11672k interfaceC11672k);
}
