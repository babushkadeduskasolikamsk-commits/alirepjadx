package sj;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.aer.core.navigation.presenter.impl.C5163h;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import k10.AbstractC17639g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p365kj.AbstractC17783g;
import p365kj.AbstractC17785i;
import rd0.AbstractC20765e;

@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R4\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010!2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&RR\u00103\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\b0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\b048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u001c¨\u0006<"}, m57991d2 = {"Lsj/d;", "Lcom/aliexpress/aer/core/navigation/presenter/impl/h;", "", "layout", "<init>", "(Ljava/lang/Integer;)V", "Landroid/os/Bundle;", "savedInstanceState", "", "i3", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "V4", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "U4", "()I", "dialog", "q5", "(Landroid/app/Dialog;)V", "", "s5", "()Z", "l5", "()V", "L0", "Ljava/lang/Integer;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "value", "M0", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "n5", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "bottomSheet", "newState", "N0", "Lkotlin/jvm/functions/Function2;", "o5", "()Lkotlin/jvm/functions/Function2;", "setOnStateChange", "(Lkotlin/jvm/functions/Function2;)V", "onStateChange", "Lkotlin/Function0;", "O0", "Lkotlin/jvm/functions/Function0;", "getClose", "()Lkotlin/jvm/functions/Function0;", "close", "p5", "openExpanded", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: sj.d */
/* loaded from: classes.dex */
public abstract class AbstractC21559d extends C5163h {

    /* renamed from: L0, reason: from kotlin metadata */
    public final Integer layout;

    /* renamed from: M0, reason: from kotlin metadata */
    public BottomSheetBehavior behavior;

    /* renamed from: N0, reason: from kotlin metadata */
    public Function2 onStateChange;

    /* renamed from: O0, reason: from kotlin metadata */
    public final Function0 close;

    /* renamed from: sj.d$a */
    public static final class a extends BottomSheetBehavior.AbstractC10821g {

        /* renamed from: a */
        public final /* synthetic */ BottomSheetBehavior f63869a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC21559d f63870b;

        public a(BottomSheetBehavior bottomSheetBehavior, AbstractC21559d abstractC21559d) {
            this.f63869a = bottomSheetBehavior;
            this.f63870b = abstractC21559d;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: b */
        public void mo28294b(View bottomSheet, float f11) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (f11 >= -0.9d || this.f63869a.m38212u0() != 2) {
                return;
            }
            this.f63869a.m38180Z0(5);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: c */
        public void mo28196c(View bottomSheet, int i11) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i11 == 5) {
                this.f63870b.mo9956Q4();
            }
            this.f63870b.getOnStateChange().invoke(bottomSheet, Integer.valueOf(i11));
        }
    }

    public AbstractC21559d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: m5 */
    public static final Unit m69159m5(AbstractC21559d abstractC21559d) {
        abstractC21559d.m69162l5();
        return Unit.INSTANCE;
    }

    /* renamed from: r5 */
    public static final void m69160r5(Dialog dialog, DialogInterface dialogInterface) {
        BottomSheetBehavior bottomSheetBehaviorM38155q0 = BottomSheetBehavior.m38155q0(dialog.findViewById(AbstractC17639g.f51075f));
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM38155q0, "from(...)");
        bottomSheetBehaviorM38155q0.m38180Z0(3);
    }

    /* renamed from: t5 */
    public static final Unit m69161t5(View view, int i11) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: U4 */
    public int mo9960U4() {
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        return AbstractC20765e.m66496e(contextM9619r4) ? AbstractC17785i.f53012m : AbstractC17785i.f53011l;
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.impl.C5163h, com.google.android.material.bottomsheet.C10826b, androidx.appcompat.app.C0527n, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle savedInstanceState) {
        Dialog dialogMo74V4 = super.mo74V4(savedInstanceState);
        m69165q5(dialogMo74V4);
        return dialogMo74V4;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        super.mo9592i3(savedInstanceState);
        View viewM9549S2 = m9549S2();
        if (viewM9549S2 != null) {
            Object parent = viewM9549S2.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            view.setBackgroundColor(0);
            BottomSheetBehavior bottomSheetBehaviorM38155q0 = BottomSheetBehavior.m38155q0(view);
            bottomSheetBehaviorM38155q0.m38166L0(new a(bottomSheetBehaviorM38155q0, this));
            this.behavior = bottomSheetBehaviorM38155q0;
        }
    }

    /* renamed from: l5 */
    public void m69162l5() {
        mo9956Q4();
    }

    /* renamed from: n5, reason: from getter */
    public final BottomSheetBehavior getBehavior() {
        return this.behavior;
    }

    /* renamed from: o5, reason: from getter */
    public final Function2 getOnStateChange() {
        return this.onStateChange;
    }

    /* renamed from: p5 */
    public boolean getOpenExpanded() {
        return false;
    }

    /* renamed from: q5 */
    public final void m69165q5(final Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (getOpenExpanded()) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: sj.a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    AbstractC21559d.m69160r5(dialog, dialogInterface);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.layout == null) {
            return super.mo9621s3(inflater, container, savedInstanceState);
        }
        View viewInflate = inflater.inflate(AbstractC17783g.f52951d, container, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        inflater.inflate(this.layout.intValue(), viewGroup, true);
        return viewGroup;
    }

    /* renamed from: s5 */
    public boolean m69166s5() {
        return false;
    }

    public /* synthetic */ AbstractC21559d(Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num);
    }

    public AbstractC21559d(Integer num) {
        this.layout = num;
        this.onStateChange = new Function2() { // from class: sj.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC21559d.m69161t5((View) obj, ((Integer) obj2).intValue());
            }
        };
        this.close = new Function0() { // from class: sj.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC21559d.m69159m5(this.f63864a);
            }
        };
    }
}
