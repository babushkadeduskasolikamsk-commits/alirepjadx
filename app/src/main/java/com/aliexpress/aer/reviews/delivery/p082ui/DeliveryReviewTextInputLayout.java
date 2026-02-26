package com.aliexpress.aer.reviews.delivery.p082ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.aliexpress.aer.reviews.product.p084ui.InterfaceC7297c;
import com.google.android.material.textfield.TextInputLayout;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p299ii.AbstractC15400b;
import p365kj.AbstractC17778b;
import p365kj.AbstractC17779c;
import p517qf.AbstractC20471a;
import p563rq.AbstractC20857b;
import p649uj.AbstractC22253e;
import p649uj.AbstractC22255g;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;
import p651um.AbstractC22268f;

@Metadata(m57990d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u000b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u001e¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u001dJ\r\u0010-\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\u001dR#\u00104\u001a\n /*\u0004\u0018\u00010.0.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R#\u00109\u001a\n /*\u0004\u0018\u000105058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R#\u0010>\u001a\n /*\u0004\u0018\u00010:0:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010=R#\u0010C\u001a\n /*\u0004\u0018\u00010?0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00101\u001a\u0004\bA\u0010BR#\u0010H\u001a\n /*\u0004\u0018\u00010D0D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\bF\u0010GR\u001b\u0010L\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00101\u001a\u0004\bJ\u0010KR\u001b\u0010O\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u00101\u001a\u0004\bN\u0010KR\u0016\u0010R\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006S"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewTextInputLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "s", "Lkotlin/Function0;", "", "limitListener", "B", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function0;)V", "", "isError", "z", "(Z)V", "hasFocus", "", "textLength", "y", "(ZI)V", "Lcom/aliexpress/aer/reviews/product/ui/c;", "commentListener", "setTextChangedListener", "(Lcom/aliexpress/aer/reviews/product/ui/c;)V", "x", "()V", "", "hint", "setHint", "(Ljava/lang/String;)V", "height", "setMinHeight", "(I)V", "onTouch", "setTextAreaOnTouchListener", "(Lkotlin/jvm/functions/Function0;)V", "maxLength", MonitorContants.IpcErrorMessage, MtopJSBridge.MtopJSParam.f38572V, "(ILjava/lang/String;)V", "q", "r", "Lcom/google/android/material/textfield/TextInputLayout;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getCommentArea", "()Lcom/google/android/material/textfield/TextInputLayout;", "commentArea", "Landroidx/appcompat/widget/AppCompatTextView;", "b", "getCommentError", "()Landroidx/appcompat/widget/AppCompatTextView;", "commentError", "Landroid/widget/EditText;", "c", "getCommentEditText", "()Landroid/widget/EditText;", "commentEditText", "Landroid/widget/FrameLayout;", "d", "getContainer", "()Landroid/widget/FrameLayout;", "container", "Landroidx/appcompat/widget/AppCompatImageView;", "e", "getErrorIcon", "()Landroidx/appcompat/widget/AppCompatImageView;", "errorIcon", "f", "getErrorStrokeColor", "()I", "errorStrokeColor", "g", "getBaseStrokeColor", "baseStrokeColor", "h", "Ljava/lang/String;", "errorMessageText", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nDeliveryReviewTextInputLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeliveryReviewTextInputLayout.kt\ncom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewTextInputLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,177:1\n162#2,8:178\n*S KotlinDebug\n*F\n+ 1 DeliveryReviewTextInputLayout.kt\ncom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewTextInputLayout\n*L\n168#1:178,8\n*E\n"})
/* loaded from: classes4.dex */
public final class DeliveryReviewTextInputLayout extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy commentArea;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy commentError;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy commentEditText;

    /* renamed from: d, reason: from kotlin metadata */
    public final Lazy container;

    /* renamed from: e, reason: from kotlin metadata */
    public final Lazy errorIcon;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy errorStrokeColor;

    /* renamed from: g, reason: from kotlin metadata */
    public final Lazy baseStrokeColor;

    /* renamed from: h, reason: from kotlin metadata */
    public String errorMessageText;

    /* renamed from: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewTextInputLayout$a */
    public static final class C7212a extends AbstractC20471a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC7297c f22667a;

        /* renamed from: b */
        public final /* synthetic */ DeliveryReviewTextInputLayout f22668b;

        public C7212a(InterfaceC7297c interfaceC7297c, DeliveryReviewTextInputLayout deliveryReviewTextInputLayout) {
            this.f22667a = interfaceC7297c;
            this.f22668b = deliveryReviewTextInputLayout;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            InterfaceC7297c interfaceC7297c = this.f22667a;
            if (interfaceC7297c != null) {
                interfaceC7297c.mo27422x(editable != null ? editable.toString() : null);
            }
            if (editable != null) {
                DeliveryReviewTextInputLayout.m27529C(this.f22668b, editable, null, 2, null);
            }
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewTextInputLayout$b */
    public static final class C7213b extends AbstractC20471a {
        public C7213b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable == null || editable.length() == 0) {
                return;
            }
            DeliveryReviewTextInputLayout.m27529C(DeliveryReviewTextInputLayout.this, editable, null, 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryReviewTextInputLayout(@NotNull final Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.commentArea = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewTextInputLayout.m27542m(this.f22670a);
            }
        });
        this.commentError = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewTextInputLayout.m27544o(this.f22675a);
            }
        });
        this.commentEditText = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewTextInputLayout.m27543n(this.f22676a);
            }
        });
        this.container = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewTextInputLayout.m27545p(this.f22678a);
            }
        });
        this.errorIcon = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewTextInputLayout.m27546s(this.f22680a);
            }
        });
        this.errorStrokeColor = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DeliveryReviewTextInputLayout.m27547t(context));
            }
        });
        this.baseStrokeColor = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DeliveryReviewTextInputLayout.m27541l(context));
            }
        });
        String string = getResources().getString(AbstractC22268f.f66100a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.errorMessageText = string;
        View.inflate(context, AbstractC22267e.f66099n, this);
        getContainer().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.delivery.ui.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeliveryReviewTextInputLayout.m27540k(this.f22686a, view);
            }
        });
    }

    /* renamed from: A */
    public static /* synthetic */ void m27528A(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        deliveryReviewTextInputLayout.m27556z(z11);
    }

    /* renamed from: C */
    public static /* synthetic */ void m27529C(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout, CharSequence charSequence, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function0 = null;
        }
        deliveryReviewTextInputLayout.m27550B(charSequence, function0);
    }

    private final int getBaseStrokeColor() {
        return ((Number) this.baseStrokeColor.getValue()).intValue();
    }

    private final TextInputLayout getCommentArea() {
        return (TextInputLayout) this.commentArea.getValue();
    }

    private final EditText getCommentEditText() {
        return (EditText) this.commentEditText.getValue();
    }

    private final AppCompatTextView getCommentError() {
        return (AppCompatTextView) this.commentError.getValue();
    }

    private final FrameLayout getContainer() {
        return (FrameLayout) this.container.getValue();
    }

    private final AppCompatImageView getErrorIcon() {
        return (AppCompatImageView) this.errorIcon.getValue();
    }

    private final int getErrorStrokeColor() {
        return ((Number) this.errorStrokeColor.getValue()).intValue();
    }

    /* renamed from: k */
    public static final void m27540k(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout, View view) {
        deliveryReviewTextInputLayout.getCommentEditText().requestFocus();
        EditText commentEditText = deliveryReviewTextInputLayout.getCommentEditText();
        Intrinsics.checkNotNullExpressionValue(commentEditText, "<get-commentEditText>(...)");
        AbstractC15400b.m53466b(commentEditText);
    }

    /* renamed from: l */
    public static final int m27541l(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC17778b.f52780b, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: m */
    public static final TextInputLayout m27542m(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout) {
        return (TextInputLayout) deliveryReviewTextInputLayout.findViewById(AbstractC22266d.f66064i);
    }

    /* renamed from: n */
    public static final EditText m27543n(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout) {
        return (EditText) deliveryReviewTextInputLayout.findViewById(AbstractC22266d.f66066j);
    }

    /* renamed from: o */
    public static final AppCompatTextView m27544o(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout) {
        return (AppCompatTextView) deliveryReviewTextInputLayout.findViewById(AbstractC22266d.f66068k);
    }

    /* renamed from: p */
    public static final FrameLayout m27545p(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout) {
        return (FrameLayout) deliveryReviewTextInputLayout.findViewById(AbstractC22266d.f66067j0);
    }

    /* renamed from: s */
    public static final AppCompatImageView m27546s(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout) {
        return (AppCompatImageView) deliveryReviewTextInputLayout.findViewById(AbstractC22266d.f66081v);
    }

    /* renamed from: t */
    public static final int m27547t(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC17778b.f52779a, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: u */
    public static final void m27548u(DeliveryReviewTextInputLayout deliveryReviewTextInputLayout, View view, boolean z11) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        deliveryReviewTextInputLayout.m27555y(z11, deliveryReviewTextInputLayout.getCommentEditText().length());
    }

    /* renamed from: w */
    public static final boolean m27549w(Function0 function0, View view, MotionEvent motionEvent) {
        function0.invoke();
        return false;
    }

    /* renamed from: B */
    public final void m27550B(CharSequence s11, Function0 limitListener) {
        if (s11.length() <= getCommentArea().getCounterMaxLength()) {
            getCommentError().setText((CharSequence) null);
            AppCompatTextView commentError = getCommentError();
            Intrinsics.checkNotNullExpressionValue(commentError, "<get-commentError>(...)");
            AbstractC22255g.m70901a(commentError);
            AppCompatImageView errorIcon = getErrorIcon();
            Intrinsics.checkNotNullExpressionValue(errorIcon, "<get-errorIcon>(...)");
            AbstractC22255g.m70901a(errorIcon);
            m27528A(this, false, 1, null);
            return;
        }
        getCommentError().setText(this.errorMessageText);
        AppCompatTextView commentError2 = getCommentError();
        Intrinsics.checkNotNullExpressionValue(commentError2, "<get-commentError>(...)");
        AbstractC22255g.m70904d(commentError2);
        m27556z(true);
        AppCompatImageView errorIcon2 = getErrorIcon();
        Intrinsics.checkNotNullExpressionValue(errorIcon2, "<get-errorIcon>(...)");
        AbstractC22255g.m70904d(errorIcon2);
        if (limitListener != null) {
            limitListener.invoke();
        }
    }

    /* renamed from: q */
    public final void m27551q() {
        getCommentArea().setEnabled(false);
        getCommentEditText().setEnabled(false);
        getCommentArea().setBoxBackgroundColor(getResources().getColor(AbstractC17779c.f52797i));
    }

    /* renamed from: r */
    public final void m27552r() {
        getCommentArea().setEnabled(true);
        getCommentEditText().setEnabled(true);
        getCommentArea().setBoxBackgroundColor(getResources().getColor(AbstractC20857b.f61732g));
    }

    public final void setHint(@NotNull String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        getCommentArea().setHint(hint);
        getCommentEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.aer.reviews.delivery.ui.z
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                DeliveryReviewTextInputLayout.m27548u(this.f22703a, view, z11);
            }
        });
    }

    public final void setMinHeight(int height) {
        getContainer().setMinimumHeight(AbstractC22253e.m70898d(height));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setTextAreaOnTouchListener(@NotNull final Function0<Unit> onTouch) {
        Intrinsics.checkNotNullParameter(onTouch, "onTouch");
        getCommentEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.reviews.delivery.ui.i0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return DeliveryReviewTextInputLayout.m27549w(onTouch, view, motionEvent);
            }
        });
    }

    public final void setTextChangedListener(@Nullable InterfaceC7297c commentListener) {
        getCommentEditText().addTextChangedListener(new C7212a(commentListener, this));
    }

    /* renamed from: v */
    public final void m27553v(int maxLength, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        getCommentArea().setCounterMaxLength(maxLength);
        this.errorMessageText = errorMessage;
        Editable text = getCommentEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        m27529C(this, text, null, 2, null);
    }

    /* renamed from: x */
    public final void m27554x() {
        getCommentEditText().addTextChangedListener(new C7213b());
    }

    /* renamed from: y */
    public final void m27555y(boolean hasFocus, int textLength) {
        TextInputLayout commentArea = getCommentArea();
        Intrinsics.checkNotNullExpressionValue(commentArea, "<get-commentArea>(...)");
        commentArea.setPadding(commentArea.getPaddingLeft(), (hasFocus || textLength > 0) ? AbstractC22253e.m70898d(8) : 0, commentArea.getPaddingRight(), commentArea.getPaddingBottom());
    }

    /* renamed from: z */
    public final void m27556z(boolean isError) {
        Drawable background = getContainer().getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.mutate();
            if (isError) {
                gradientDrawable.setStroke(AbstractC22253e.m70898d(1), getErrorStrokeColor());
            } else {
                gradientDrawable.setStroke(AbstractC22253e.m70898d(1), getBaseStrokeColor());
            }
        }
    }
}
