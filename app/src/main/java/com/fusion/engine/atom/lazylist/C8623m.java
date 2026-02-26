package com.fusion.engine.atom.lazylist;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.atom.lazylist.m */
/* loaded from: classes.dex */
public final class C8623m extends AbstractC8615e implements InterfaceC8616f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8623m(Context context, boolean z11) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutManager(new LazyListLayoutManager(this, context, 1, false, z11));
    }
}
