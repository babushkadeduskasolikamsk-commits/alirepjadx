package com.fusion.nodes.attribute;

import com.fusion.FusionContext;
import com.fusion.nodes.standard.AbstractC8853p;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.UInt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p400lw.InterfaceC18994h;

/* renamed from: com.fusion.nodes.attribute.e */
/* loaded from: classes.dex */
public class C8815e implements InterfaceC8816f, InterfaceC18994h {

    /* renamed from: a */
    public final String f27330a;

    /* renamed from: b */
    public final C8819i f27331b;

    /* renamed from: c */
    public final C8817g f27332c;

    /* renamed from: d */
    public final Function2 f27333d;

    /* renamed from: e */
    public AbstractC8853p f27334e;

    /* renamed from: f */
    public C8812b f27335f;

    /* renamed from: g */
    public Integer f27336g;

    /* renamed from: h */
    public Object f27337h;

    /* renamed from: i */
    public UInt f27338i;

    public C8815e(String name, C8819i updateCallbackHolder, C8817g scopeContext, Function2 evaluate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(updateCallbackHolder, "updateCallbackHolder");
        Intrinsics.checkNotNullParameter(scopeContext, "scopeContext");
        Intrinsics.checkNotNullParameter(evaluate, "evaluate");
        this.f27330a = name;
        this.f27331b = updateCallbackHolder;
        this.f27332c = scopeContext;
        this.f27333d = evaluate;
        this.f27335f = new C8812b(this);
    }

    @Override // com.fusion.nodes.attribute.InterfaceC8816f
    /* renamed from: a */
    public void mo33160a() {
        this.f27336g = null;
    }

    @Override // p400lw.InterfaceC18994h
    /* renamed from: b */
    public C8819i mo33165b() {
        return this.f27331b;
    }

    @Override // com.fusion.nodes.attribute.InterfaceC8816f
    /* renamed from: c */
    public boolean mo33159c() {
        Integer num = this.f27336g;
        int iM33173c = this.f27332c.m33173c();
        if (num == null || num.intValue() != iM33173c) {
            m33170j(this.f27332c.m33171a().mo32421m().m60482j(this, new DynamicFusionAttribute$computeValueIfNeeded$1(this)));
        }
        UInt uInt = this.f27338i;
        return uInt != null && uInt.getData() == mo33166d().m33366p();
    }

    @Override // p400lw.InterfaceC18994h
    /* renamed from: d */
    public AbstractC8853p mo33166d() {
        AbstractC8853p abstractC8853p = this.f27334e;
        if (abstractC8853p != null) {
            return abstractC8853p;
        }
        Intrinsics.throwUninitializedPropertyAccessException("node");
        return null;
    }

    /* renamed from: g */
    public final C8812b m33167g() {
        return this.f27335f;
    }

    @Override // p400lw.InterfaceC18994h
    public FusionContext getContext() {
        return this.f27332c.m33171a();
    }

    @Override // com.fusion.nodes.attribute.InterfaceC8816f
    public Object getValue() {
        Integer num = this.f27336g;
        int iM33173c = this.f27332c.m33173c();
        if (num == null || num.intValue() != iM33173c) {
            m33170j(this.f27332c.m33171a().mo32421m().m60482j(this, new DynamicFusionAttribute$computeValueIfNeeded$1(this)));
        }
        return this.f27337h;
    }

    /* renamed from: h */
    public final void m33168h() {
        this.f27335f.m33157a();
        this.f27335f = new C8812b(this);
        this.f27332c.m33171a().mo32421m().m60480h(this);
        mo33160a();
    }

    /* renamed from: i */
    public void m33169i(AbstractC8853p abstractC8853p) {
        Intrinsics.checkNotNullParameter(abstractC8853p, "<set-?>");
        this.f27334e = abstractC8853p;
    }

    /* renamed from: j */
    public final void m33170j(Object obj) {
        if (!Intrinsics.areEqual(this.f27337h, obj) || this.f27338i == null) {
            this.f27338i = UInt.m74406boximpl(mo33166d().m33366p());
        }
        this.f27336g = Integer.valueOf(this.f27332c.m33173c());
        this.f27337h = obj;
    }

    public String toString() {
        String string;
        String simpleName = Reflection.getOrCreateKotlinClass(mo33166d().getClass()).getSimpleName();
        String str = this.f27330a;
        if (this.f27338i != null) {
            Object obj = this.f27337h;
            string = obj != null ? obj.toString() : null;
        } else {
            string = "<UNDEFINED>";
        }
        Integer num = this.f27336g;
        return "Attr(" + simpleName + StringUtils.PROCESS_POSTFIX_DELIMITER + str + ", value=[" + string + "], isValueActual=[" + (num != null && num.intValue() == this.f27332c.m33173c()) + "], scope=" + this.f27332c.m33172b() + ")#" + hashCode();
    }
}
