package com.fusion.nodes.attribute;

import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.attribute.g */
/* loaded from: classes.dex */
public final class C8817g {

    /* renamed from: e */
    public static final a f27339e = new a(null);

    /* renamed from: a */
    public int f27340a;

    /* renamed from: b */
    public int f27341b;

    /* renamed from: c */
    public FusionContext f27342c;

    /* renamed from: d */
    public FusionScope f27343d;

    /* renamed from: com.fusion.nodes.attribute.g$a */
    /* loaded from: classes4.dex */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C8817g(FusionContext initialContext, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(initialContext, "initialContext");
        this.f27341b = initialContext.m32433z();
        this.f27342c = initialContext;
        this.f27343d = fusionScope;
    }

    /* renamed from: a */
    public final FusionContext m33171a() {
        return this.f27342c;
    }

    /* renamed from: b */
    public final FusionScope m33172b() {
        return this.f27343d;
    }

    /* renamed from: c */
    public final int m33173c() {
        return this.f27340a;
    }

    /* renamed from: d */
    public final void m33174d(FusionContext fusionContext) {
        this.f27341b = fusionContext.m32433z();
        this.f27342c = fusionContext;
    }

    /* renamed from: e */
    public final void m33175e(FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(this.f27343d, fusionScope) && this.f27342c == context && this.f27341b == context.m32433z()) {
            return;
        }
        this.f27343d = fusionScope;
        m33174d(context);
        this.f27340a++;
    }
}
