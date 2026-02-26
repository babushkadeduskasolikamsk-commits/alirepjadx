package com.fusion.nodes.standard;

import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.standard.o */
/* loaded from: classes4.dex */
public final class C8852o extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f27562g;

    /* renamed from: h */
    public final AbstractC8853p.a f27563h;

    /* renamed from: i */
    public final AbstractC8853p.e f27564i;

    /* renamed from: j */
    public final String f27565j;

    public C8852o(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        this.f27562g = viewAttributes;
        this.f27563h = layoutAttributes;
        this.f27564i = tapAttributes;
        this.f27565j = "Unsupported";
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27565j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27563h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27564i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27562g;
    }
}
