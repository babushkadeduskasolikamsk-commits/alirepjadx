package fusion.p228ds.parser.node.old;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.parser.node.old.c */
/* loaded from: classes3.dex */
public final class C14634c extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43384g;

    /* renamed from: h */
    public final AbstractC8853p.a f43385h;

    /* renamed from: i */
    public final AbstractC8853p.e f43386i;

    /* renamed from: j */
    public final InterfaceC8816f f43387j;

    /* renamed from: k */
    public final InterfaceC8816f f43388k;

    /* renamed from: l */
    public final String f43389l;

    public C14634c(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f shape, InterfaceC8816f color) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(color, "color");
        this.f43384g = viewAttributes;
        this.f43385h = layoutAttributes;
        this.f43386i = tapAttributes;
        this.f43387j = shape;
        this.f43388k = color;
        this.f43389l = "Shimmer";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51539B() {
        return this.f43388k;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51540C() {
        return this.f43387j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43389l;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43385h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43386i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43384g;
    }
}
