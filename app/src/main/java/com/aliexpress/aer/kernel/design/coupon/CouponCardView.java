package com.aliexpress.aer.kernel.design.coupon;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.AbstractC1576a;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.coupon.CouponCardView;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17779c;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;
import p521qj.C20488a;
import p563rq.AbstractC20857b;
import p649uj.AbstractC22253e;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010 \u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001bR\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R(\u00102\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/coupon/CouponCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "x", "I", "white", "y", "invalidTextColor", "Landroid/view/View;", "z", "Landroid/view/View;", "inactive1", "A", "inactive2", "B", "inactive3", "C", "inactive4", "Landroid/widget/TextView;", "D", "Landroid/widget/TextView;", ShareConstants.SHARE_TITLE, "E", "subtitle", "F", "store", "Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "G", "Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "button", "H", "complete", "Lqj/a;", "Lqj/a;", "couponBackground", "Lkotlin/Function0;", "", "J", "Lkotlin/jvm/functions/Function0;", "getOnActionListener", "()Lkotlin/jvm/functions/Function0;", "setOnActionListener", "(Lkotlin/jvm/functions/Function0;)V", "onActionListener", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nCouponCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CouponCardView.kt\ncom/aliexpress/aer/kernel/design/coupon/CouponCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1#2:219\n*E\n"})
/* loaded from: classes4.dex */
public final class CouponCardView extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public final View inactive2;

    /* renamed from: B, reason: from kotlin metadata */
    public final View inactive3;

    /* renamed from: C, reason: from kotlin metadata */
    public final View inactive4;

    /* renamed from: D, reason: from kotlin metadata */
    public final TextView title;

    /* renamed from: E, reason: from kotlin metadata */
    public final TextView subtitle;

    /* renamed from: F, reason: from kotlin metadata */
    public final TextView store;

    /* renamed from: G, reason: from kotlin metadata */
    public final AerButton button;

    /* renamed from: H, reason: from kotlin metadata */
    public final TextView complete;

    /* renamed from: I, reason: from kotlin metadata */
    public final C20488a couponBackground;

    /* renamed from: J, reason: from kotlin metadata */
    public Function0 onActionListener;

    /* renamed from: x, reason: from kotlin metadata */
    public final int white;

    /* renamed from: y, reason: from kotlin metadata */
    public final int invalidTextColor;

    /* renamed from: z, reason: from kotlin metadata */
    public final View inactive1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CouponCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.white = AbstractC1576a.m7002d(context.getResources(), AbstractC20857b.f61732g, context.getTheme());
        this.invalidTextColor = AbstractC1576a.m7002d(context.getResources(), AbstractC17779c.f52796h, context.getTheme());
        this.onActionListener = new Function0() { // from class: qj.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CouponCardView.m22484D();
            }
        };
        LayoutInflater.from(context).inflate(AbstractC17783g.f52950c, (ViewGroup) this, true);
        View viewFindViewById = findViewById(AbstractC17782f.f52885U);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.inactive1 = viewFindViewById;
        View viewFindViewById2 = findViewById(AbstractC17782f.f52886V);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.inactive2 = viewFindViewById2;
        View viewFindViewById3 = findViewById(AbstractC17782f.f52887W);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.inactive3 = viewFindViewById3;
        View viewFindViewById4 = findViewById(AbstractC17782f.f52888X);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.inactive4 = viewFindViewById4;
        View viewFindViewById5 = findViewById(AbstractC17782f.f52866H0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.title = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(AbstractC17782f.f52860E0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(AbstractC17782f.f52856C0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.store = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(AbstractC17782f.f52909j);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        AerButton aerButton = (AerButton) viewFindViewById8;
        this.button = aerButton;
        View viewFindViewById9 = findViewById(AbstractC17782f.f52925r);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.complete = (TextView) viewFindViewById9;
        aerButton.setOnClickListener(new View.OnClickListener() { // from class: qj.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CouponCardView.m22483C(this.f60249a, view);
            }
        });
        setMinWidth(AbstractC22253e.m70898d(300));
        setMinHeight(AbstractC22253e.m70898d(108));
        C20488a c20488a = new C20488a(context);
        c20488a.setColor(-1);
        this.couponBackground = c20488a;
        setBackground(c20488a);
    }

    /* renamed from: C */
    public static final void m22483C(CouponCardView couponCardView, View view) {
        couponCardView.onActionListener.invoke();
    }

    /* renamed from: D */
    public static final Unit m22484D() {
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function0<Unit> getOnActionListener() {
        return this.onActionListener;
    }

    public final void setOnActionListener(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onActionListener = function0;
    }
}
