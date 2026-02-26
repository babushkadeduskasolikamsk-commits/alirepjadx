package com.aliexpress.aer.login.p077ui.tools.p079ui.widget;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import cl.AbstractC3714h;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.AgreementTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/widget/AgreementTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "", "listener", "setOnUserAgreementClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setOnDetailClickListener", "", "userAgreementText", "detailInformationText", "mainText", "Landroid/text/Spannable;", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/text/Spannable;", "h", "Lkotlin/jvm/functions/Function0;", "onUserAgreementClickListener", "i", "onUserAgreementClickListenerInternal", "j", "onDetailClickListener", "k", "onDetailClickListenerInternal", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AgreementTextView extends AppCompatTextView {

    /* renamed from: h, reason: from kotlin metadata */
    public Function0 onUserAgreementClickListener;

    /* renamed from: i, reason: from kotlin metadata */
    public Function0 onUserAgreementClickListenerInternal;

    /* renamed from: j, reason: from kotlin metadata */
    public Function0 onDetailClickListener;

    /* renamed from: k, reason: from kotlin metadata */
    public Function0 onDetailClickListenerInternal;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AgreementTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: t */
    public static final Unit m26732t(AgreementTextView agreementTextView) {
        Function0 function0 = agreementTextView.onDetailClickListener;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: u */
    public static final Unit m26733u(AgreementTextView agreementTextView) {
        Function0 function0 = agreementTextView.onUserAgreementClickListener;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: s */
    public final Spannable m26734s(String userAgreementText, String detailInformationText, String mainText) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mainText);
        AbstractC3714h.m16037f(userAgreementText, this.onUserAgreementClickListenerInternal, mainText, spannableStringBuilder);
        AbstractC3714h.m16037f(detailInformationText, this.onDetailClickListenerInternal, mainText, spannableStringBuilder);
        return spannableStringBuilder;
    }

    public final void setOnDetailClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDetailClickListener = listener;
    }

    public final void setOnUserAgreementClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onUserAgreementClickListener = listener;
    }

    public /* synthetic */ AgreementTextView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AgreementTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.onUserAgreementClickListenerInternal = new Function0() { // from class: hl.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AgreementTextView.m26733u(this.f44856a);
            }
        };
        this.onDetailClickListenerInternal = new Function0() { // from class: hl.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AgreementTextView.m26732t(this.f44857a);
            }
        };
        String string = context.getString(AbstractC21890g.f65177b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(AbstractC21890g.f65179d);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(AbstractC21890g.f65178c, context.getString(AbstractC21890g.f65177b), context.getString(AbstractC21890g.f65179d));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        setText(m26734s(string, string2, string3));
        setMovementMethod(LinkMovementMethod.getInstance());
    }
}
