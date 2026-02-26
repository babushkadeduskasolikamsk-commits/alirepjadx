package com.alibaba.aliexpresshd.home.p059ui.navanim;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewGroupKt;
import com.alibaba.aliexpresshd.C4145R;
import com.aliexpress.aer.core.mixer.experimental.view.NewAerMixerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p651um.AbstractC22266d;
import te0.AbstractC21851a;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0012\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ'\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00028\u0000H\u0002¢\u0006\u0004\b$\u0010%R\"\u0010+\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/home/ui/navanim/ResizeContainerOnBottomNavigationChangeBehavior;", "Landroid/view/ViewGroup;", "V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "Landroid/view/View;", "dependency", "", "N", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/ViewGroup;Landroid/view/View;)Z", "O", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$e;", "", "newMargin", "", "P", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout$e;I)V", "view", "", "K", "(Landroid/view/View;)F", "I", "shownY", "hiddenY", "currentY", "M", "(FFF)I", "J", "L", "(Landroid/view/ViewGroup;)V", "a", "getDefaultMargin", "()I", "setDefaultMargin", "(I)V", "defaultMargin", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nResizeContainerOnBottomNavigationChangeBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResizeContainerOnBottomNavigationChangeBehavior.kt\ncom/alibaba/aliexpresshd/home/ui/navanim/ResizeContainerOnBottomNavigationChangeBehavior\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,81:1\n1321#2:82\n1321#2:83\n1321#2,2:84\n1322#2:86\n1322#2:87\n*S KotlinDebug\n*F\n+ 1 ResizeContainerOnBottomNavigationChangeBehavior.kt\ncom/alibaba/aliexpresshd/home/ui/navanim/ResizeContainerOnBottomNavigationChangeBehavior\n*L\n68#1:82\n69#1:83\n71#1:84,2\n69#1:86\n68#1:87\n*E\n"})
/* loaded from: classes4.dex */
public final class ResizeContainerOnBottomNavigationChangeBehavior<V extends ViewGroup> extends CoordinatorLayout.AbstractC1500c {

    /* renamed from: a, reason: from kotlin metadata */
    public int defaultMargin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ResizeContainerOnBottomNavigationChangeBehavior(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: I */
    public final float m17743I(View view) {
        return m17745K(view) + view.getHeight();
    }

    /* renamed from: J */
    public final int m17744J(float shownY, float hiddenY, float currentY) {
        int i11 = this.defaultMargin;
        return i11 - ((int) (((currentY - shownY) / (hiddenY - shownY)) * i11));
    }

    /* renamed from: K */
    public final float m17745K(View view) {
        return view.getY() - view.getTranslationY();
    }

    /* renamed from: L */
    public final void m17746L(ViewGroup view) {
        Sequence sequenceM7411a;
        ViewGroup viewGroup;
        Sequence<View> sequenceM7411a2;
        View viewFindViewById = view.findViewById(C4145R.c.f14125d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        for (View view2 : ViewGroupKt.m7411a((ViewGroup) viewFindViewById)) {
            ViewGroup viewGroup2 = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
            if (viewGroup2 != null && (sequenceM7411a = ViewGroupKt.m7411a(viewGroup2)) != null) {
                Iterator it = sequenceM7411a.iterator();
                while (it.hasNext()) {
                    NewAerMixerView newAerMixerView = (NewAerMixerView) ((View) it.next()).findViewById(AbstractC22266d.f66025D);
                    if (newAerMixerView != null && (viewGroup = (ViewGroup) newAerMixerView.findViewById(AbstractC21851a.f64905a)) != null && (sequenceM7411a2 = ViewGroupKt.m7411a(viewGroup)) != null) {
                        for (View view3 : sequenceM7411a2) {
                            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                            layoutParams.height = -1;
                            view3.setLayoutParams(layoutParams);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: M */
    public final int m17747M(float shownY, float hiddenY, float currentY) {
        if (currentY <= shownY) {
            return this.defaultMargin;
        }
        if (currentY >= hiddenY) {
            return 0;
        }
        return m17744J(shownY, hiddenY, currentY);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public boolean mo6537i(CoordinatorLayout parent, ViewGroup child, View dependency) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        boolean z11 = dependency instanceof BottomNavigationView;
        if (z11) {
            m17746L(child);
        }
        return z11;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public boolean mo6540l(CoordinatorLayout parent, ViewGroup child, View dependency) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.C1502e c1502e = (CoordinatorLayout.C1502e) layoutParams;
        m17750P(c1502e, m17747M(m17745K(dependency), m17743I(dependency), dependency.getY()));
        child.setLayoutParams(c1502e);
        return true;
    }

    /* renamed from: P */
    public final void m17750P(CoordinatorLayout.C1502e c1502e, int i11) {
        c1502e.setMargins(0, 0, 0, i11);
    }
}
