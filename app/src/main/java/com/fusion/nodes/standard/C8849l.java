package com.fusion.nodes.standard;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.standard.l */
/* loaded from: classes.dex */
public final class C8849l extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f27550g;

    /* renamed from: h */
    public final AbstractC8853p.a f27551h;

    /* renamed from: i */
    public final AbstractC8853p.e f27552i;

    /* renamed from: j */
    public final InterfaceC8816f f27553j;

    /* renamed from: k */
    public final InterfaceC8816f f27554k;

    /* renamed from: l */
    public final InterfaceC8816f f27555l;

    /* renamed from: m */
    public final String f27556m;

    public C8849l(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f templateWidgetId, InterfaceC8816f instanceId, InterfaceC8816f instanceParams) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(templateWidgetId, "templateWidgetId");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(instanceParams, "instanceParams");
        this.f27550g = viewAttributes;
        this.f27551h = layoutAttributes;
        this.f27552i = tapAttributes;
        this.f27553j = templateWidgetId;
        this.f27554k = instanceId;
        this.f27555l = instanceParams;
        this.f27556m = "MixerWidget";
    }

    /* renamed from: B */
    public final InterfaceC8816f m33349B() {
        return this.f27554k;
    }

    /* renamed from: C */
    public final InterfaceC8816f m33350C() {
        return this.f27555l;
    }

    /* renamed from: D */
    public final InterfaceC8816f m33351D() {
        return this.f27553j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27556m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8849l)) {
            return false;
        }
        C8849l c8849l = (C8849l) obj;
        return Intrinsics.areEqual(this.f27550g, c8849l.f27550g) && Intrinsics.areEqual(this.f27551h, c8849l.f27551h) && Intrinsics.areEqual(this.f27552i, c8849l.f27552i) && Intrinsics.areEqual(this.f27553j, c8849l.f27553j) && Intrinsics.areEqual(this.f27554k, c8849l.f27554k) && Intrinsics.areEqual(this.f27555l, c8849l.f27555l);
    }

    public int hashCode() {
        return (((((((((this.f27550g.hashCode() * 31) + this.f27551h.hashCode()) * 31) + this.f27552i.hashCode()) * 31) + this.f27553j.hashCode()) * 31) + this.f27554k.hashCode()) * 31) + this.f27555l.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27551h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27552i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27550g;
    }

    public String toString() {
        return "MixerWidgetNode(viewAttributes=" + this.f27550g + ", layoutAttributes=" + this.f27551h + ", tapAttributes=" + this.f27552i + ", templateWidgetId=" + this.f27553j + ", instanceId=" + this.f27554k + ", instanceParams=" + this.f27555l + ")";
    }
}
