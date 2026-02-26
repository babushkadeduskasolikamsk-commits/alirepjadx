package com.aliexpress.aer.core.analytics.aer.mutexes;

import com.aliexpress.service.app.AbstractC8160a;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes4.dex */
public final class InterprocessAnalyticsMutexImpl implements InterfaceC4740a {

    /* renamed from: a */
    public final AbstractC18385i0 f17069a;

    /* renamed from: b */
    public final File f17070b;

    /* renamed from: c */
    public final InterfaceC18492a f17071c;

    public InterprocessAnalyticsMutexImpl(String name, AbstractC18385i0 dispatcher) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.f17069a = dispatcher;
        this.f17070b = new File(AbstractC8160a.m30717b().getCacheDir(), name + ".lock");
        this.f17071c = MutexKt.m59323b(false, 1, null);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.mutexes.InterfaceC4740a
    /* renamed from: a */
    public Object mo19802a(Function1 function1, Continuation continuation) {
        return AbstractC18380h.m58946g(this.f17069a, new InterprocessAnalyticsMutexImpl$withLock$2(this, function1, null), continuation);
    }

    public /* synthetic */ InterprocessAnalyticsMutexImpl(String str, AbstractC18385i0 abstractC18385i0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? C18527z0.m59437b() : abstractC18385i0);
    }
}
