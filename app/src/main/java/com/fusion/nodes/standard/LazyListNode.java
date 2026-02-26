package com.fusion.nodes.standard;

import com.fusion.FusionContext;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.parser.atom.standard.LazyListNodeFactory;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import uy.C22302f;

/* loaded from: classes.dex */
public abstract class LazyListNode extends AbstractC8853p {

    /* renamed from: g */
    public Function2 f27388g;

    /* renamed from: h */
    public LazyListNode f27389h;

    /* renamed from: i */
    public final Map f27390i = new LinkedHashMap();

    /* renamed from: B */
    public final void m33210B(List additions, FusionContext context) {
        Intrinsics.checkNotNullParameter(additions, "additions");
        Intrinsics.checkNotNullParameter(context, "context");
        LazyListNode lazyListNode = this.f27389h;
        if (lazyListNode != null) {
            lazyListNode.mo33216H().mo33160a();
            lazyListNode.m33210B(additions, context);
        } else {
            Function2 function2 = this.f27388g;
            if (function2 != null) {
                function2.invoke(additions, context);
            }
        }
    }

    /* renamed from: C */
    public final void m33211C(String childId, LazyListNode node) {
        Intrinsics.checkNotNullParameter(childId, "childId");
        Intrinsics.checkNotNullParameter(node, "node");
        node.m33355b(new Function0<Unit>() { // from class: com.fusion.nodes.standard.LazyListNode$addInlined$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.mo33216H().mo33160a();
                this.this$0.m33365o().m33177b();
            }
        });
        LazyListNode lazyListNode = (LazyListNode) this.f27390i.put(childId, node);
        if (lazyListNode != null) {
            lazyListNode.mo33226v();
        }
    }

    /* renamed from: D */
    public final void m33212D(Function2 arrayAdditionApplier) {
        Intrinsics.checkNotNullParameter(arrayAdditionApplier, "arrayAdditionApplier");
        if (this.f27388g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f27388g = arrayAdditionApplier;
    }

    /* renamed from: E */
    public final void m33213E(int i11, Object obj) {
        C22302f c22302fMo33217I = mo33217I();
        if (c22302fMo33217I != null) {
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("itemIndex", Integer.valueOf(i11));
            if (obj != null) {
                mapCreateMapBuilder.put("itemKey", obj);
            }
            c22302fMo33217I.m71180c(MapsKt.build(mapCreateMapBuilder));
        }
    }

    /* renamed from: F */
    public final void m33214F(int i11, Object obj) {
        C22302f c22302fMo33218J = mo33218J();
        if (c22302fMo33218J != null) {
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("itemIndex", Integer.valueOf(i11));
            if (obj != null) {
                mapCreateMapBuilder.put("itemKey", obj);
            }
            c22302fMo33218J.m71180c(MapsKt.build(mapCreateMapBuilder));
        }
    }

    /* renamed from: G */
    public abstract InterfaceC8816f mo33215G();

    /* renamed from: H */
    public abstract InterfaceC8816f mo33216H();

    /* renamed from: I */
    public abstract C22302f mo33217I();

    /* renamed from: J */
    public abstract C22302f mo33218J();

    /* renamed from: K */
    public abstract InterfaceC8816f mo33219K();

    /* renamed from: L */
    public abstract InterfaceC8816f mo33220L();

    /* renamed from: M */
    public final List m33221M(String childId, LazyListNode parentNode) {
        Intrinsics.checkNotNullParameter(childId, "childId");
        Intrinsics.checkNotNullParameter(parentNode, "parentNode");
        this.f27389h = parentNode;
        parentNode.m33211C(childId, this);
        return ((C8846i) mo33216H().getValue()).m33329k();
    }

    /* renamed from: N */
    public abstract InterfaceC8816f mo33222N();

    /* renamed from: O */
    public abstract InterfaceC8816f mo33223O();

    /* renamed from: P */
    public abstract InterfaceC8816f mo33224P();

    /* renamed from: Q */
    public final void m33225Q() {
        ViewNodeFactory viewNodeFactoryM33382c = m33362k().m33382c();
        if (!(viewNodeFactoryM33382c instanceof LazyListNodeFactory)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ((LazyListNodeFactory) viewNodeFactoryM33382c).m33452b(m33360h());
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: v */
    public void mo33226v() {
        Iterator it = this.f27390i.entrySet().iterator();
        while (it.hasNext()) {
            ((LazyListNode) ((Map.Entry) it.next()).getValue()).mo33226v();
        }
        this.f27390i.clear();
        super.mo33226v();
    }
}
