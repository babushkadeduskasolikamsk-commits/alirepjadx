package com.fusion.engine.atom;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.C1403q;
import androidx.collection.C1408v;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.Rendering;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8657a;
import com.fusion.engine.utils.AbstractC8671o;
import com.fusion.engine.utils.TestIdsGenerationUtilsKt;
import com.fusion.nodes.standard.AbstractC8842e;
import com.fusion.nodes.standard.AbstractC8853p;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import p629tx.C21952a;

/* loaded from: classes.dex */
public abstract class Layout extends ViewRendering {
    /* renamed from: P */
    public abstract ViewGroup mo32574P(FusionView fusionView);

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final ViewGroup mo22295B(FusionView fusionView, AbstractC8842e node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        ViewGroup viewGroupMo32574P = mo32574P(fusionView);
        viewGroupMo32574P.setClipToPadding(false);
        viewGroupMo32574P.setClipChildren(false);
        return viewGroupMo32574P;
    }

    /* renamed from: R */
    public final void m32576R(View view, AbstractC8842e abstractC8842e) {
        if (Build.VERSION.SDK_INT >= 31 && abstractC8842e.mo33277B().m33292c().mo33159c()) {
            AbstractC8657a.m32792a(view, Intrinsics.areEqual(abstractC8842e.mo33277B().m33292c().getValue(), Boolean.TRUE));
        }
    }

    /* renamed from: S */
    public abstract void mo32577S(View view, AbstractC8853p abstractC8853p);

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    /* renamed from: T */
    public final void m32578T(ViewGroup viewGroup, List list, FusionView fusionView, String str) {
        int childCount = viewGroup.getChildCount();
        if (list.isEmpty()) {
            if (childCount > 0) {
                viewGroup.removeAllViews();
                return;
            }
            return;
        }
        if (childCount == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC8842e.b bVar = (AbstractC8842e.b) it.next();
                View viewM32770a = Rendering.f26812a.m32770a(null, fusionView, bVar.m33295a(), bVar.m33297c(), bVar.m33296b(), new Layout$updateChildren$1$childView$1(this));
                if (viewM32770a != null) {
                    viewGroup.addView(viewM32770a);
                }
            }
            m32579U(fusionView, viewGroup, str);
            return;
        }
        FusionView fusionView2 = fusionView;
        List list2 = list;
        if (list2.size() < childCount) {
            IntProgression intProgressionReversed = RangesKt.reversed(RangesKt.until(list2.size(), childCount));
            int first = intProgressionReversed.getFirst();
            int last = intProgressionReversed.getLast();
            int step = intProgressionReversed.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    viewGroup.removeView(viewGroup.getChildAt(first));
                    if (first == last) {
                        break;
                    } else {
                        first += step;
                    }
                }
            }
        }
        int childCount2 = viewGroup.getChildCount();
        C1403q c1403q = new C1403q(0, 1, null);
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AbstractC8842e.b bVar2 = (AbstractC8842e.b) obj;
            View childAt = i11 < childCount2 ? viewGroup.getChildAt(i11) : null;
            View viewM32770a2 = Rendering.f26812a.m32770a(childAt, fusionView2, bVar2.m33295a(), bVar2.m33297c(), bVar2.m33296b(), new Layout$updateChildren$2$newChildView$1(this));
            if (viewM32770a2 != null && viewM32770a2 != childAt) {
                viewGroup.addView(viewM32770a2);
                if (childAt != null) {
                    c1403q.m5573e(i11);
                }
            }
            fusionView2 = fusionView;
            i11 = i12;
        }
        C1408v c1408v = new C1408v(0, 1, null);
        int[] iArr = c1403q.f4810a;
        int i13 = c1403q.f4811b;
        for (int i14 = 0; i14 < i13; i14++) {
            c1408v.m5599c(viewGroup.getChildAt(iArr[i14]));
        }
        Object[] objArr = c1408v.f4766a;
        int i15 = c1408v.f4767b;
        for (int i16 = 0; i16 < i15; i16++) {
            viewGroup.removeView((View) objArr[i16]);
        }
    }

    /* renamed from: U */
    public final void m32579U(FusionView fusionView, View view, String str) {
        if (fusionView.getIsTestIdsGenerationEnabled()) {
            String strM32819a = AbstractC8671o.m32819a(view);
            if (strM32819a == null || strM32819a.length() == 0) {
                AbstractC8671o.m32820b(view, str);
            }
            if (view instanceof ViewGroup) {
                TestIdsGenerationUtilsKt.m32790b((ViewGroup) view);
            }
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: V */
    public void mo32580V(ViewGroup view, AbstractC8842e node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        m32576R(view, node);
        if (node.mo33277B().m33293d()) {
            if (Intrinsics.areEqual(node.mo33277B().m33294e().getValue(), Boolean.TRUE)) {
                m32578T(view, (List) node.mo33277B().m33291b().getValue(), fusionView, node.m33358f());
            } else {
                m32578T(view, (List) node.mo33277B().m33290a().getValue(), fusionView, node.m33358f());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* renamed from: W */
    public final int m32581W(C21952a gravity) {
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        boolean zM70121b = gravity.m70121b();
        boolean z11 = zM70121b;
        if (gravity.m70122c()) {
            z11 = (zM70121b ? 1 : 0) | 16;
        }
        boolean z12 = z11;
        if (gravity.m70123d()) {
            z12 = (z11 ? 1 : 0) | 3;
        }
        boolean z13 = z12;
        if (gravity.m70124e()) {
            z13 = (z12 ? 1 : 0) | 5;
        }
        ?? r02 = z13;
        if (gravity.m70125f()) {
            r02 = (z13 ? 1 : 0) | 48;
        }
        return gravity.m70120a() ? r02 | 80 : r02;
    }
}
