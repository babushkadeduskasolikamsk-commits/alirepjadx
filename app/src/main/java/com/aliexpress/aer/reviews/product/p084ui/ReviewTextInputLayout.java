package com.aliexpress.aer.reviews.product.p084ui;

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
import androidx.core.content.ContextCompat;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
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
import p651um.AbstractC22263a;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;
import p651um.AbstractC22268f;

@Metadata(m57990d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\n2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0#H\u0007¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020\n2\u0006\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\u001fJ\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010\u001fR#\u00103\u001a\n .*\u0004\u0018\u00010-0-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R#\u00108\u001a\n .*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R#\u0010=\u001a\n .*\u0004\u0018\u000109098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010<R#\u0010B\u001a\n .*\u0004\u0018\u00010>0>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b@\u0010AR#\u0010G\u001a\n .*\u0004\u0018\u00010C0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00100\u001a\u0004\bE\u0010FR\u001b\u0010K\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u00100\u001a\u0004\bI\u0010JR\u001b\u0010N\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u00100\u001a\u0004\bM\u0010JR\u0016\u0010Q\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006R"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/ReviewTextInputLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isError", "", "B", "(Z)V", "", "textLength", "hasFocus", "z", "(IZ)V", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Comment;", "comment", "m", "(Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Comment;)V", "Lcom/aliexpress/aer/reviews/product/ui/c;", "commentListener", "setTextChangedListener", "(Lcom/aliexpress/aer/reviews/product/ui/c;)V", "", "hint", "setHint", "(Ljava/lang/String;)V", MtopJSBridge.MtopJSParam.f38572V, "()V", "height", "setMinHeight", "(I)V", "Lkotlin/Function0;", "onTouch", "setTextAreaOnTouchListener", "(Lkotlin/jvm/functions/Function0;)V", "maxLength", MonitorContants.IpcErrorMessage, "x", "(ILjava/lang/String;)V", "r", "s", "Lcom/google/android/material/textfield/TextInputLayout;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getCommentArea", "()Lcom/google/android/material/textfield/TextInputLayout;", "commentArea", "Landroidx/appcompat/widget/AppCompatTextView;", "b", "getCommentError", "()Landroidx/appcompat/widget/AppCompatTextView;", "commentError", "Landroid/widget/EditText;", "c", "getCommentEditText", "()Landroid/widget/EditText;", "commentEditText", "Landroid/widget/FrameLayout;", "d", "getContainer", "()Landroid/widget/FrameLayout;", "container", "Landroidx/appcompat/widget/AppCompatImageView;", "e", "getErrorIcon", "()Landroidx/appcompat/widget/AppCompatImageView;", "errorIcon", "f", "getErrorStrokeColor", "()I", "errorStrokeColor", "g", "getBaseStrokeColor", "baseStrokeColor", "h", "Ljava/lang/String;", "errorMessageText", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nReviewTextInputLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewTextInputLayout.kt\ncom/aliexpress/aer/reviews/product/ui/ReviewTextInputLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,161:1\n162#2,8:162\n*S KotlinDebug\n*F\n+ 1 ReviewTextInputLayout.kt\ncom/aliexpress/aer/reviews/product/ui/ReviewTextInputLayout\n*L\n152#1:162,8\n*E\n"})
/* loaded from: classes4.dex */
public final class ReviewTextInputLayout extends LinearLayout {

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

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewTextInputLayout$a */
    public static final class C7290a extends AbstractC20471a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC7297c f22831a;

        public C7290a(InterfaceC7297c interfaceC7297c) {
            this.f22831a = interfaceC7297c;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            InterfaceC7297c interfaceC7297c = this.f22831a;
            if (interfaceC7297c != null) {
                interfaceC7297c.mo27422x(editable != null ? editable.toString() : null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewTextInputLayout(@NotNull final Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.commentArea = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.y0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewTextInputLayout.m27815n(this.f22895a);
            }
        });
        this.commentError = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.z0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewTextInputLayout.m27817p(this.f22897a);
            }
        });
        this.commentEditText = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.a1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewTextInputLayout.m27816o(this.f22833a);
            }
        });
        this.container = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.b1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewTextInputLayout.m27818q(this.f22836a);
            }
        });
        this.errorIcon = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.c1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewTextInputLayout.m27819t(this.f22838a);
            }
        });
        this.errorStrokeColor = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.d1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ReviewTextInputLayout.m27820u(context));
            }
        });
        this.baseStrokeColor = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.e1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ReviewTextInputLayout.m27814l(context));
            }
        });
        String string = getResources().getString(AbstractC22268f.f66100a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.errorMessageText = string;
        View.inflate(context, AbstractC22267e.f66099n, this);
        getContainer().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewTextInputLayout.m27813k(this.f22845a, view);
            }
        });
    }

    /* renamed from: A */
    public static /* synthetic */ void m27801A(ReviewTextInputLayout reviewTextInputLayout, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = true;
        }
        reviewTextInputLayout.m27829z(i11, z11);
    }

    /* renamed from: C */
    public static /* synthetic */ void m27802C(ReviewTextInputLayout reviewTextInputLayout, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        reviewTextInputLayout.m27823B(z11);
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
    public static final void m27813k(ReviewTextInputLayout reviewTextInputLayout, View view) {
        reviewTextInputLayout.getCommentEditText().requestFocus();
        EditText commentEditText = reviewTextInputLayout.getCommentEditText();
        Intrinsics.checkNotNullExpressionValue(commentEditText, "<get-commentEditText>(...)");
        AbstractC15400b.m53466b(commentEditText);
    }

    /* renamed from: l */
    public static final int m27814l(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC17778b.f52780b, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: n */
    public static final TextInputLayout m27815n(ReviewTextInputLayout reviewTextInputLayout) {
        return (TextInputLayout) reviewTextInputLayout.findViewById(AbstractC22266d.f66064i);
    }

    /* renamed from: o */
    public static final EditText m27816o(ReviewTextInputLayout reviewTextInputLayout) {
        return (EditText) reviewTextInputLayout.findViewById(AbstractC22266d.f66066j);
    }

    /* renamed from: p */
    public static final AppCompatTextView m27817p(ReviewTextInputLayout reviewTextInputLayout) {
        return (AppCompatTextView) reviewTextInputLayout.findViewById(AbstractC22266d.f66068k);
    }

    /* renamed from: q */
    public static final FrameLayout m27818q(ReviewTextInputLayout reviewTextInputLayout) {
        return (FrameLayout) reviewTextInputLayout.findViewById(AbstractC22266d.f66067j0);
    }

    /* renamed from: t */
    public static final AppCompatImageView m27819t(ReviewTextInputLayout reviewTextInputLayout) {
        return (AppCompatImageView) reviewTextInputLayout.findViewById(AbstractC22266d.f66081v);
    }

    /* renamed from: u */
    public static final int m27820u(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC17778b.f52779a, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: w */
    public static final void m27821w(ReviewTextInputLayout reviewTextInputLayout, View view, boolean z11) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        reviewTextInputLayout.m27829z(reviewTextInputLayout.getCommentEditText().length(), z11);
    }

    /* renamed from: y */
    public static final boolean m27822y(Function0 function0, View view, MotionEvent motionEvent) {
        function0.invoke();
        return false;
    }

    /* renamed from: B */
    public final void m27823B(boolean isError) {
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

    /* renamed from: m */
    public final void m27824m(ProductState.Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        String text = comment.getText();
        if (text != null) {
            m27801A(this, text.length(), false, 2, null);
        }
        if (comment.getCommentLimitExceeded()) {
            getCommentError().setText(this.errorMessageText);
            AppCompatTextView commentError = getCommentError();
            Intrinsics.checkNotNullExpressionValue(commentError, "<get-commentError>(...)");
            AbstractC22255g.m70904d(commentError);
            m27823B(true);
            AppCompatImageView errorIcon = getErrorIcon();
            Intrinsics.checkNotNullExpressionValue(errorIcon, "<get-errorIcon>(...)");
            AbstractC22255g.m70904d(errorIcon);
            return;
        }
        getCommentError().setText((CharSequence) null);
        AppCompatTextView commentError2 = getCommentError();
        Intrinsics.checkNotNullExpressionValue(commentError2, "<get-commentError>(...)");
        AbstractC22255g.m70901a(commentError2);
        AppCompatImageView errorIcon2 = getErrorIcon();
        Intrinsics.checkNotNullExpressionValue(errorIcon2, "<get-errorIcon>(...)");
        AbstractC22255g.m70901a(errorIcon2);
        m27802C(this, false, 1, null);
    }

    /* renamed from: r */
    public final void m27825r() {
        getCommentArea().setEnabled(false);
        getCommentEditText().setEnabled(false);
        getCommentArea().setBoxBackgroundColor(getResources().getColor(AbstractC17779c.f52797i));
    }

    /* renamed from: s */
    public final void m27826s() {
        getCommentArea().setEnabled(true);
        getCommentEditText().setEnabled(true);
        getCommentArea().setBoxBackgroundColor(getResources().getColor(AbstractC20857b.f61732g));
    }

    public final void setHint(@NotNull String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        getCommentArea().setHint(hint);
        getCommentEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.aer.reviews.product.ui.g1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                ReviewTextInputLayout.m27821w(this.f22850a, view, z11);
            }
        });
    }

    public final void setMinHeight(int height) {
        getContainer().setMinimumHeight(AbstractC22253e.m70898d(height));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setTextAreaOnTouchListener(@NotNull final Function0<Unit> onTouch) {
        Intrinsics.checkNotNullParameter(onTouch, "onTouch");
        getCommentEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.reviews.product.ui.x0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ReviewTextInputLayout.m27822y(onTouch, view, motionEvent);
            }
        });
    }

    public final void setTextChangedListener(@Nullable InterfaceC7297c commentListener) {
        getCommentEditText().addTextChangedListener(new C7290a(commentListener));
    }

    /* renamed from: v */
    public final void m27827v() {
        getCommentEditText().setHintTextColor(ContextCompat.m6901e(getContext(), AbstractC22263a.f66010a));
    }

    /* renamed from: x */
    public final void m27828x(int maxLength, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        getCommentArea().setCounterMaxLength(maxLength);
        this.errorMessageText = errorMessage;
    }

    /* renamed from: z */
    public final void m27829z(int textLength, boolean hasFocus) {
        TextInputLayout commentArea = getCommentArea();
        Intrinsics.checkNotNullExpressionValue(commentArea, "<get-commentArea>(...)");
        commentArea.setPadding(commentArea.getPaddingLeft(), (hasFocus || textLength > 0) ? AbstractC22253e.m70898d(8) : 0, commentArea.getPaddingRight(), commentArea.getPaddingBottom());
    }
}
