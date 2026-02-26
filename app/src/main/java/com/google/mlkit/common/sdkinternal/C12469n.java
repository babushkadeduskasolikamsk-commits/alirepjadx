package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.sdkinternal.C12456a;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* renamed from: com.google.mlkit.common.sdkinternal.n */
/* loaded from: classes5.dex */
public final class C12469n extends PhantomReference implements C12456a.a {

    /* renamed from: a */
    public final Set f37451a;

    /* renamed from: b */
    public final Runnable f37452b;

    public /* synthetic */ C12469n(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, AbstractC12468m abstractC12468m) {
        super(obj, referenceQueue);
        this.f37451a = set;
        this.f37452b = runnable;
    }

    @Override // com.google.mlkit.common.sdkinternal.C12456a.a
    public final void clean() {
        if (this.f37451a.remove(this)) {
            clear();
            this.f37452b.run();
        }
    }
}
