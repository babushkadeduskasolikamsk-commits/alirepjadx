package com.fusion.nodes.standard;

import com.fusion.C8775g;
import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: com.fusion.nodes.standard.j */
/* loaded from: classes.dex */
public final class C8847j {

    /* renamed from: a */
    public final Object f27528a;

    /* renamed from: b */
    public final C8810a f27529b;

    /* renamed from: c */
    public final C8810a f27530c;

    /* renamed from: d */
    public final int f27531d;

    /* renamed from: e */
    public final FusionContext f27532e;

    /* renamed from: f */
    public final FusionScope f27533f;

    /* renamed from: g */
    public final ViewNodeFactory f27534g;

    /* renamed from: h */
    public final int f27535h;

    /* renamed from: i */
    public final int f27536i;

    public C8847j(Object obj, C8810a cellAttributes, C8810a partAttributes, int i11, FusionContext context, FusionScope fusionScope, ViewNodeFactory factory, int i12, int i13) {
        Intrinsics.checkNotNullParameter(cellAttributes, "cellAttributes");
        Intrinsics.checkNotNullParameter(partAttributes, "partAttributes");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.f27528a = obj;
        this.f27529b = cellAttributes;
        this.f27530c = partAttributes;
        this.f27531d = i11;
        this.f27532e = context;
        this.f27533f = fusionScope;
        this.f27534g = factory;
        this.f27535h = i12;
        this.f27536i = i13;
    }

    /* renamed from: c */
    public final Object m33337c(InterfaceC8820b interfaceC8820b, FusionScope fusionScope) {
        return interfaceC8820b.mo33178a(this.f27532e, fusionScope);
    }

    /* renamed from: d */
    public final void m33338d() {
        InterfaceC8820b interfaceC8820bM33146c = this.f27530c.m33146c(AtomTypes.f27163d.m32982n().m65654m());
        if (interfaceC8820bM33146c != null) {
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("index", Integer.valueOf(this.f27535h));
            mapCreateMapBuilder.put("itemsTillEnd", Integer.valueOf(this.f27536i));
            FusionScope fusionScopeM33138b = FusionScope.f27302j.m33138b(this.f27533f, MapsKt.build(mapCreateMapBuilder));
            C8775g c8775gM32936b = C8775g.f27107e.m32936b(true);
            try {
                m33337c(interfaceC8820bM33146c, fusionScopeM33138b);
                c8775gM32936b.m32932f();
            } finally {
                c8775gM32936b.m32930a();
            }
        }
    }

    /* renamed from: e */
    public final void m33339e() {
        InterfaceC8820b interfaceC8820bM33146c = this.f27530c.m33146c(AtomTypes.f27163d.m32982n().m65655n());
        if (interfaceC8820bM33146c != null) {
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("index", Integer.valueOf(this.f27535h));
            FusionScope fusionScopeM33138b = FusionScope.f27302j.m33138b(this.f27533f, MapsKt.build(mapCreateMapBuilder));
            C8775g c8775gM32936b = C8775g.f27107e.m32936b(true);
            try {
                m33337c(interfaceC8820bM33146c, fusionScopeM33138b);
                c8775gM32936b.m32932f();
            } finally {
                c8775gM32936b.m32930a();
            }
        }
    }

    /* renamed from: f */
    public final void m33340f(double d11) {
        InterfaceC8820b interfaceC8820bM33146c = this.f27529b.m33146c(AtomTypes.f27163d.m32981m().m65649l());
        if (interfaceC8820bM33146c == null) {
            return;
        }
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("offset", Double.valueOf(d11));
        FusionScope fusionScopeM33138b = FusionScope.f27302j.m33138b(this.f27533f, MapsKt.build(mapCreateMapBuilder));
        C8775g c8775gM32936b = C8775g.f27107e.m32936b(true);
        try {
            m33337c(interfaceC8820bM33146c, fusionScopeM33138b);
            Unit unit = Unit.INSTANCE;
            c8775gM32936b.m32932f();
        } finally {
            c8775gM32936b.m32930a();
        }
    }

    /* renamed from: g */
    public final void m33341g() {
        Object obj;
        InterfaceC8820b interfaceC8820bM33146c = this.f27529b.m33146c(AtomTypes.f27163d.m32981m().m65648k());
        if (interfaceC8820bM33146c == null || (obj = this.f27528a) == null || !this.f27532e.m32401G(this.f27531d, obj)) {
            return;
        }
        C8775g c8775gM32936b = C8775g.f27107e.m32936b(true);
        try {
            m33342h().m32399E(this.f27531d, m33344j());
            m33337c(interfaceC8820bM33146c, m33345k());
            c8775gM32936b.m32932f();
        } finally {
            c8775gM32936b.m32930a();
        }
    }

    /* renamed from: h */
    public final FusionContext m33342h() {
        return this.f27532e;
    }

    /* renamed from: i */
    public final ViewNodeFactory m33343i() {
        return this.f27534g;
    }

    /* renamed from: j */
    public final Object m33344j() {
        return this.f27528a;
    }

    /* renamed from: k */
    public final FusionScope m33345k() {
        return this.f27533f;
    }

    /* renamed from: l */
    public final void m33346l() {
        m33338d();
        m33341g();
    }

    /* renamed from: m */
    public final void m33347m() {
        m33339e();
    }

    /* renamed from: n */
    public final void m33348n(double d11) {
        m33340f(d11);
    }

    public String toString() {
        return "LazyListItem(key=[" + this.f27528a + "], factory=" + Reflection.getOrCreateKotlinClass(this.f27534g.getClass()).getSimpleName() + ", listGlobalFactoryId=" + this.f27531d + ", scope=" + this.f27533f + ")";
    }
}
