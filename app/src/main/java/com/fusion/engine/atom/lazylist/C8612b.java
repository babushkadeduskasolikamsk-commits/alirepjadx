package com.fusion.engine.atom.lazylist;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.atom.lazylist.b */
/* loaded from: classes.dex */
public final class C8612b extends AbstractC8615e implements InterfaceC8616f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8612b(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutManager(new LazyListLayoutManager(this, context, 0, false, false, 16, null));
    }
}
