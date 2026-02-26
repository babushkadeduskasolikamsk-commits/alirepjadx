package com.fusion.engine.image.glide;

import com.bumptech.glide.load.DataSource;
import kotlin.jvm.internal.Intrinsics;
import p591rv.C21304c;
import p591rv.InterfaceC21305d;
import p591rv.InterfaceC21306e;

/* renamed from: com.fusion.engine.image.glide.a */
/* loaded from: classes.dex */
public final class C8642a implements InterfaceC21306e {

    /* renamed from: a */
    public static final C8642a f26803a = new C8642a();

    /* renamed from: com.fusion.engine.image.glide.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26804a;

        static {
            int[] iArr = new int[DataSource.values().length];
            try {
                iArr[DataSource.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f26804a = iArr;
        }
    }

    @Override // p591rv.InterfaceC21306e
    /* renamed from: a */
    public InterfaceC21305d mo32749a(DataSource dataSource, boolean z11) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (a.f26804a[dataSource.ordinal()] != 1) {
            return CrossFadeTransition.f26802a;
        }
        InterfaceC21305d interfaceC21305dM68508b = C21304c.m68508b();
        Intrinsics.checkNotNullExpressionValue(interfaceC21305dM68508b, "get(...)");
        return interfaceC21305dM68508b;
    }
}
