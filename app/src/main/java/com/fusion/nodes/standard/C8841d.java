package com.fusion.nodes.standard;

import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.standard.d */
/* loaded from: classes4.dex */
public final class C8841d {

    /* renamed from: a */
    public final int f27473a;

    /* renamed from: b */
    public final Function1 f27474b;

    /* renamed from: c */
    public final ViewNodeFactory f27475c;

    public C8841d(int i11, Function1 useWhen, ViewNodeFactory factory) {
        Intrinsics.checkNotNullParameter(useWhen, "useWhen");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.f27473a = i11;
        this.f27474b = useWhen;
        this.f27475c = factory;
    }

    /* renamed from: a */
    public final ViewNodeFactory m33287a() {
        return this.f27475c;
    }

    /* renamed from: b */
    public final int m33288b() {
        return this.f27473a;
    }

    /* renamed from: c */
    public final Function1 m33289c() {
        return this.f27474b;
    }
}
