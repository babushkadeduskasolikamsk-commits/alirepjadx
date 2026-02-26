package tj;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.bar.TopBarView;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.C10826b;
import com.google.android.material.bottomsheet.DialogC10825a;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import k10.AbstractC17639g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p365kj.AbstractC17780d;
import p365kj.AbstractC17783g;

@Metadata(m57990d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001^B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JS\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJS\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010%\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00132\b\b\u0002\u0010!\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\n2\b\b\u0002\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J-\u0010.\u001a\u0004\u0018\u00010\u00132\u0006\u0010,\u001a\u00020+2\b\u0010\u0012\u001a\u0004\u0018\u00010-2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b0\u00101R(\u00108\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R(\u0010=\u001a\u0004\u0018\u00010\u00132\b\u00103\u001a\u0004\u0018\u00010\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R(\u0010C\u001a\u0004\u0018\u00010>2\b\u00103\u001a\u0004\u0018\u00010>8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR(\u0010F\u001a\u0004\u0018\u00010\u00132\b\u00103\u001a\u0004\u0018\u00010\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bD\u0010:\u001a\u0004\bE\u0010<R(\u0010I\u001a\u0004\u0018\u00010>2\b\u00103\u001a\u0004\u0018\u00010>8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bG\u0010@\u001a\u0004\bH\u0010BR(\u0010L\u001a\u0004\u0018\u00010\u00132\b\u00103\u001a\u0004\u0018\u00010\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bJ\u0010:\u001a\u0004\bK\u0010<R$\u0010P\u001a\u00020M2\u0006\u00103\u001a\u00020M8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR$\u0010S\u001a\u00020M2\u0006\u00103\u001a\u00020M8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bR\u0010O\u001a\u0004\bS\u0010QR\u001e\u0010W\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00040X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\¨\u0006_"}, m57991d2 = {"Ltj/c;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "", "v5", "Landroid/app/Dialog;", "dialog", "C5", "(Landroid/app/Dialog;)V", "", "y5", "()I", "Landroid/content/Context;", "context", "Landroid/widget/LinearLayout;", "z5", "(Landroid/content/Context;)Landroid/widget/LinearLayout;", "container", "Landroid/view/View;", ANetBridge.KEY_HEADER, "icon", ShareConstants.SHARE_TITLE, "content", "disclaimer", "footer", "u5", "(Landroid/widget/LinearLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "Landroid/content/res/Resources;", "resources", "B5", "(Landroid/content/res/Resources;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", MtopJSBridge.MtopJSParam.f38572V, "left", "top", "right", "bottom", "s5", "(Landroid/view/View;IIII)V", "Landroid/os/Bundle;", "savedInstanceState", "i3", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "V4", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/aliexpress/aer/kernel/design/bar/TopBarView;", "value", "K0", "Lcom/aliexpress/aer/kernel/design/bar/TopBarView;", "getHeaderView", "()Lcom/aliexpress/aer/kernel/design/bar/TopBarView;", "headerView", "L0", "Landroid/view/View;", "getIconView", "()Landroid/view/View;", "iconView", "Landroid/widget/TextView;", "M0", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "N0", "getContentView", "contentView", "O0", "getDisclaimerView", "disclaimerView", "P0", "getFooterView", "footerView", "", "Q0", "Z", "isModal", "()Z", "R0", "isFullScreen", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "S0", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Lkotlin/Function0;", "T0", "Lkotlin/jvm/functions/Function0;", "x5", "()Lkotlin/jvm/functions/Function0;", "close", "a", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNotificationPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationPopup.kt\ncom/aliexpress/aer/kernel/design/dialog/popup/NotificationPopup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
/* renamed from: tj.c */
/* loaded from: classes4.dex */
public final class C21883c extends C10826b {

    /* renamed from: K0, reason: from kotlin metadata */
    public TopBarView headerView;

    /* renamed from: L0, reason: from kotlin metadata */
    public View iconView;

    /* renamed from: M0, reason: from kotlin metadata */
    public TextView titleView;

    /* renamed from: N0, reason: from kotlin metadata */
    public View contentView;

    /* renamed from: O0, reason: from kotlin metadata */
    public TextView disclaimerView;

    /* renamed from: P0, reason: from kotlin metadata */
    public View footerView;

    /* renamed from: Q0, reason: from kotlin metadata */
    public boolean isModal;

    /* renamed from: R0, reason: from kotlin metadata */
    public boolean isFullScreen;

    /* renamed from: S0, reason: from kotlin metadata */
    public BottomSheetBehavior behavior;

    /* renamed from: T0, reason: from kotlin metadata */
    public final Function0 close = new Function0() { // from class: tj.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21883c.m69916w5(this.f65046a);
        }
    };

    /* renamed from: tj.c$a */
    public static final class a {

        /* renamed from: a */
        public TopBarView f65058a;

        /* renamed from: b */
        public View f65059b;

        /* renamed from: c */
        public TextView f65060c;

        /* renamed from: d */
        public View f65061d;

        /* renamed from: e */
        public TextView f65062e;

        /* renamed from: f */
        public View f65063f;

        /* renamed from: g */
        public boolean f65064g;

        /* renamed from: h */
        public boolean f65065h;

        /* renamed from: a */
        public final C21883c m69924a() {
            C21883c c21883c = new C21883c();
            c21883c.headerView = this.f65058a;
            c21883c.iconView = this.f65059b;
            c21883c.titleView = this.f65060c;
            c21883c.contentView = this.f65061d;
            c21883c.disclaimerView = this.f65062e;
            c21883c.footerView = this.f65063f;
            c21883c.isModal = this.f65064g;
            c21883c.isFullScreen = this.f65065h;
            return c21883c;
        }

        /* renamed from: b */
        public final a m69925b(View content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.f65061d = content;
            return this;
        }

        /* renamed from: c */
        public final a m69926c(TopBarView header) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.f65058a = header;
            return this;
        }

        /* renamed from: d */
        public final a m69927d(TextView title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.f65060c = title;
            return this;
        }
    }

    /* renamed from: A5 */
    public static final void m69903A5(C21883c c21883c, DialogInterface dialogInterface) {
        DialogC10825a dialogC10825a = (DialogC10825a) dialogInterface;
        if (dialogC10825a != null) {
            c21883c.m69919C5(dialogC10825a);
        }
    }

    /* renamed from: t5 */
    public static /* synthetic */ void m69914t5(C21883c c21883c, View view, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i11 = 0;
        }
        if ((i15 & 4) != 0) {
            i12 = 0;
        }
        if ((i15 & 8) != 0) {
            i13 = 0;
        }
        if ((i15 & 16) != 0) {
            i14 = 0;
        }
        c21883c.m69920s5(view, i11, i12, i13, i14);
    }

    /* renamed from: v5 */
    private final void m69915v5() {
        mo9955P4();
    }

    /* renamed from: w5 */
    public static final Unit m69916w5(C21883c c21883c) {
        c21883c.m69915v5();
        return Unit.INSTANCE;
    }

    /* renamed from: y5 */
    private final int m69917y5() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    /* renamed from: B5 */
    public final void m69918B5(Resources resources, View header, View icon, View title, View content, View disclaimer, View footer) throws Resources.NotFoundException {
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC17780d.f52812m);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC17780d.f52811l);
        if (icon != null) {
            m69914t5(this, icon, dimensionPixelSize2, 0, dimensionPixelSize2, dimensionPixelSize, 4, null);
        }
        if (title != null) {
            m69914t5(this, title, dimensionPixelSize2, 0, dimensionPixelSize2, dimensionPixelSize, 4, null);
        }
        if (content != null) {
            m69914t5(this, content, dimensionPixelSize2, 0, dimensionPixelSize2, dimensionPixelSize, 4, null);
        }
        if (disclaimer != null) {
            m69914t5(this, disclaimer, dimensionPixelSize2, 0, dimensionPixelSize2, dimensionPixelSize, 4, null);
        }
        if (footer != null) {
            m69914t5(this, footer, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, 0, 16, null);
        }
    }

    /* renamed from: C5 */
    public final void m69919C5(Dialog dialog) {
        View viewFindViewById = dialog.findViewById(AbstractC17639g.f51075f);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        BottomSheetBehavior bottomSheetBehaviorM38155q0 = BottomSheetBehavior.m38155q0(frameLayout);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM38155q0, "from(...)");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        if (this.isFullScreen) {
            layoutParams.height = -1;
            bottomSheetBehaviorM38155q0.m38175U0(m69917y5());
        }
        frameLayout.setLayoutParams(layoutParams);
        bottomSheetBehaviorM38155q0.m38180Z0(3);
        bottomSheetBehaviorM38155q0.m38172R0(!this.isModal);
    }

    @Override // com.google.android.material.bottomsheet.C10826b, androidx.appcompat.app.C0527n, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle savedInstanceState) {
        Dialog dialogMo74V4 = super.mo74V4(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogMo74V4, "onCreateDialog(...)");
        dialogMo74V4.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tj.b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C21883c.m69903A5(this.f65047a, dialogInterface);
            }
        });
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
            this.behavior = BottomSheetBehavior.m38155q0(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = m9626u2().inflate(AbstractC17783g.f52951d, container, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        Context contextM9594j2 = m9594j2();
        if (contextM9594j2 != null) {
            LinearLayout linearLayoutM69923z5 = m69923z5(contextM9594j2);
            Resources resources = contextM9594j2.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            m69918B5(resources, this.headerView, this.iconView, this.titleView, this.contentView, this.disclaimerView, this.footerView);
            m69921u5(linearLayoutM69923z5, this.headerView, this.iconView, this.titleView, this.contentView, this.disclaimerView, this.footerView);
            viewGroup.addView(linearLayoutM69923z5);
        }
        return viewGroup;
    }

    /* renamed from: s5 */
    public final void m69920s5(View v11, int left, int top, int right, int bottom) {
        v11.setPadding(v11.getPaddingLeft() + left, v11.getPaddingTop() + top, v11.getPaddingRight() + right, v11.getPaddingBottom() + bottom);
    }

    /* renamed from: u5 */
    public final void m69921u5(LinearLayout container, View header, View icon, View title, View content, View disclaimer, View footer) {
        if (header != null) {
            container.addView(header);
        }
        if (icon != null) {
            container.addView(icon);
        }
        if (title != null) {
            container.addView(title);
        }
        if (content != null) {
            container.addView(content);
        }
        if (disclaimer != null) {
            container.addView(disclaimer);
        }
        if (footer != null) {
            container.addView(footer);
        }
    }

    /* renamed from: x5, reason: from getter */
    public final Function0 getClose() {
        return this.close;
    }

    /* renamed from: z5 */
    public final LinearLayout m69923z5(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return linearLayout;
    }
}
