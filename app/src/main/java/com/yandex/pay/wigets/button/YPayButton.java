package com.yandex.pay.wigets.button;

import a90.C0155a;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC1710x;
import com.yandex.pay.wigets.button.YPayButton;
import com.yandex.pay.wigets.button.YPayButtonState;
import com.yandex.pay.wigets.button.properties.YPayButtonColorScheme;
import com.yandex.pay.wigets.button.properties.YPayButtonLocale;
import d90.AbstractC13992a;
import e90.C14196c;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z80.AbstractC23369b;
import z80.AbstractC23374g;

@Metadata(m57990d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u000f2\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fJ/\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020 2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010\u000f\u001a\u00020#2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010$J\u0019\u0010&\u001a\u00020%2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\fR\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0017\u0010<\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R*\u0010D\u001a\u00020 2\u0006\u0010=\u001a\u00020 8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010K\u001a\u00020#2\u0006\u0010=\u001a\u00020#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010Q\u001a\u00020%2\u0006\u0010=\u001a\u00020%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010X\u001a\u00020R2\u0006\u0010=\u001a\u00020R8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006Y"}, m57991d2 = {"Lcom/yandex/pay/wigets/button/YPayButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Le90/c;", "personalization", "j", "(Le90/c;)V", "Lcom/yandex/pay/wigets/button/YPayButtonState$ContentState;", "contentState", "f", "(Lcom/yandex/pay/wigets/button/YPayButtonState$ContentState;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Lcom/yandex/pay/wigets/button/properties/YPayButtonColorScheme;", "g", "(Landroid/util/AttributeSet;)Lcom/yandex/pay/wigets/button/properties/YPayButtonColorScheme;", "", "(Landroid/util/AttributeSet;)F", "", "i", "(Landroid/util/AttributeSet;)Z", "m", "La90/a;", "a", "La90/a;", "getBinding", "()La90/a;", "binding", "Lcom/yandex/pay/wigets/button/a;", "b", "Lcom/yandex/pay/wigets/button/a;", "getConfigurator", "()Lcom/yandex/pay/wigets/button/a;", "setConfigurator", "(Lcom/yandex/pay/wigets/button/a;)V", "configurator", "Lkotlinx/coroutines/n0;", "c", "Lkotlinx/coroutines/n0;", "getButtonScope", "()Lkotlinx/coroutines/n0;", "buttonScope", "value", "d", "Lcom/yandex/pay/wigets/button/properties/YPayButtonColorScheme;", "getButtonColorScheme", "()Lcom/yandex/pay/wigets/button/properties/YPayButtonColorScheme;", "setButtonColorScheme", "(Lcom/yandex/pay/wigets/button/properties/YPayButtonColorScheme;)V", "buttonColorScheme", "e", "F", "getCornerRadius", "()F", "setCornerRadius", "(F)V", "cornerRadius", "Z", "getHasOutlineBorder", "()Z", "setHasOutlineBorder", "(Z)V", "hasOutlineBorder", "Lcom/yandex/pay/wigets/button/properties/YPayButtonLocale;", "Lcom/yandex/pay/wigets/button/properties/YPayButtonLocale;", "getLocale", "()Lcom/yandex/pay/wigets/button/properties/YPayButtonLocale;", "setLocale", "(Lcom/yandex/pay/wigets/button/properties/YPayButtonLocale;)V", CommonUrlParts.LOCALE, "widget-button_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nYPayButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YPayButton.kt\ncom/yandex/pay/wigets/button/YPayButton\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,182:1\n81#2:183\n*S KotlinDebug\n*F\n+ 1 YPayButton.kt\ncom/yandex/pay/wigets/button/YPayButton\n*L\n86#1:183\n*E\n"})
/* loaded from: classes4.dex */
public class YPayButton extends FrameLayout {

    /* renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f41090i = AbstractC13992a.m49550c(100);

    /* renamed from: j */
    public static final int f41091j;

    /* renamed from: k */
    public static final int f41092k;

    /* renamed from: l */
    public static final int f41093l;

    /* renamed from: m */
    public static final int f41094m;

    /* renamed from: n */
    public static final String f41095n;

    /* renamed from: o */
    public static final String f41096o;

    /* renamed from: a, reason: from kotlin metadata */
    public final C0155a binding;

    /* renamed from: b, reason: from kotlin metadata */
    public C13790a configurator;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC18448n0 buttonScope;

    /* renamed from: d, reason: from kotlin metadata */
    public YPayButtonColorScheme buttonColorScheme;

    /* renamed from: e, reason: from kotlin metadata */
    public float cornerRadius;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean hasOutlineBorder;

    /* renamed from: g, reason: from kotlin metadata */
    public YPayButtonLocale locale;

    /* renamed from: com.yandex.pay.wigets.button.YPayButton$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m49016a() {
            return YPayButton.f41092k;
        }

        /* renamed from: b */
        public final int m49017b() {
            return YPayButton.f41093l;
        }

        public Companion() {
        }
    }

    /* renamed from: com.yandex.pay.wigets.button.YPayButton$b */
    public static final class RunnableC13787b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f41104a;

        /* renamed from: b */
        public final /* synthetic */ YPayButton f41105b;

        public RunnableC13787b(View view, YPayButton yPayButton) {
            this.f41104a = view;
            this.f41105b = yPayButton;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f41105b.m49015m();
        }
    }

    static {
        int iM49550c = AbstractC13992a.m49550c(45);
        f41091j = iM49550c;
        f41092k = AbstractC13992a.m49550c(220);
        f41093l = AbstractC13992a.m49550c(160);
        int iM49550c2 = AbstractC13992a.m49550c(100);
        f41094m = iM49550c2;
        f41095n = "YPayButton has incorrect height. Min height must be " + MathKt.roundToInt(AbstractC13992a.m49549b(Integer.valueOf(iM49550c))) + " dp";
        f41096o = "YPayButton has incorrect width. Min width must be " + MathKt.roundToInt(AbstractC13992a.m49549b(Integer.valueOf(iM49550c2))) + " dp";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public YPayButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: k */
    public static final void m49008k() {
        Log.e("YandexPayButton", f41095n);
    }

    /* renamed from: l */
    public static final void m49009l() {
        Log.e("YandexPayButton", f41096o);
    }

    /* renamed from: f */
    public final void m49010f(YPayButtonState.ContentState contentState) {
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        this.configurator.m49043n(contentState);
    }

    /* renamed from: g */
    public final YPayButtonColorScheme m49011g(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC23374g.f69634a, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int i11 = typedArrayObtainStyledAttributes.getInt(AbstractC23374g.f69635b, 0);
            typedArrayObtainStyledAttributes.recycle();
            YPayButtonColorScheme yPayButtonColorScheme = (YPayButtonColorScheme) CollectionsKt.getOrNull(YPayButtonColorScheme.getEntries(), i11);
            if (yPayButtonColorScheme != null) {
                return yPayButtonColorScheme;
            }
            throw new IllegalStateException("Unsupported color scheme: " + i11);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @NotNull
    public final C0155a getBinding() {
        return this.binding;
    }

    @NotNull
    public YPayButtonColorScheme getButtonColorScheme() {
        return this.buttonColorScheme;
    }

    @NotNull
    public final InterfaceC18448n0 getButtonScope() {
        return this.buttonScope;
    }

    @NotNull
    public final C13790a getConfigurator() {
        return this.configurator;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final boolean getHasOutlineBorder() {
        return this.hasOutlineBorder;
    }

    @NotNull
    public final YPayButtonLocale getLocale() {
        return this.locale;
    }

    /* renamed from: h */
    public final float m49012h(AttributeSet attrs) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC23374g.f69634a, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            return typedArrayObtainStyledAttributes.getDimension(AbstractC23374g.f69636c, getResources().getDimension(AbstractC23369b.f69590a));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: i */
    public final boolean m49013i(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC23374g.f69634a, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            return typedArrayObtainStyledAttributes.getBoolean(AbstractC23374g.f69637d, true);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: j */
    public final void m49014j(C14196c personalization) {
        Intrinsics.checkNotNullParameter(personalization, "personalization");
        this.configurator.m49048s(personalization);
    }

    /* renamed from: m */
    public final void m49015m() {
        this.configurator.m49045p(new YPayButtonState.C13789b(getButtonColorScheme(), this.cornerRadius, this.hasOutlineBorder, this.locale));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m49015m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AbstractC18452o0.m59184e(this.buttonScope, null, 1, null);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMakeMeasureSpec;
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        int i11 = f41090i;
        if (size > i11) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, View.MeasureSpec.getMode(heightMeasureSpec));
        } else {
            int i12 = f41091j;
            if (size < i12) {
                post(new Runnable() { // from class: b90.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        YPayButton.m49008k();
                    }
                });
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, View.MeasureSpec.getMode(heightMeasureSpec));
            } else {
                iMakeMeasureSpec = heightMeasureSpec;
            }
        }
        int size2 = View.MeasureSpec.getSize(widthMeasureSpec);
        int i13 = f41094m;
        if (size2 < i13) {
            post(new Runnable() { // from class: b90.c
                @Override // java.lang.Runnable
                public final void run() {
                    YPayButton.m49009l();
                }
            });
            widthMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, View.MeasureSpec.getMode(heightMeasureSpec));
        }
        super.onMeasure(widthMeasureSpec, iMakeMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        ViewTreeObserverOnPreDrawListenerC1710x.m7729a(this, new RunnableC13787b(this, this));
    }

    public void setButtonColorScheme(@NotNull YPayButtonColorScheme value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.buttonColorScheme != value) {
            this.buttonColorScheme = value;
            m49015m();
        }
    }

    public final void setConfigurator(@NotNull C13790a c13790a) {
        Intrinsics.checkNotNullParameter(c13790a, "<set-?>");
        this.configurator = c13790a;
    }

    public final void setCornerRadius(float f11) {
        if (this.cornerRadius == f11) {
            return;
        }
        this.cornerRadius = f11;
        m49015m();
    }

    public final void setHasOutlineBorder(boolean z11) {
        if (this.hasOutlineBorder != z11) {
            this.hasOutlineBorder = z11;
            m49015m();
        }
    }

    public final void setLocale(@NotNull YPayButtonLocale value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.locale != value) {
            this.locale = value;
            m49015m();
        }
    }

    public /* synthetic */ YPayButton(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public YPayButton(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C0155a c0155aM491b = C0155a.m491b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c0155aM491b, "inflate(...)");
        this.binding = c0155aM491b;
        this.configurator = new C13790a(c0155aM491b);
        this.buttonScope = AbstractC18452o0.m59180a(AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59438c().mo57683w0()));
        this.buttonColorScheme = m49011g(attributeSet);
        this.cornerRadius = m49012h(attributeSet);
        this.hasOutlineBorder = m49013i(attributeSet);
        this.locale = YPayButtonLocale.SYSTEM;
    }
}
