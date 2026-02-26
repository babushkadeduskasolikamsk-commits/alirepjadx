package com.aliexpress.aer.kernel.design.errorviews;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17781e;
import p365kj.AbstractC17784h;
import p365kj.AbstractC17786j;
import p557rj.C20827c;
import p649uj.AbstractC22255g;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0016\u001a\u00020\f2\b\b\u0001\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010!\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00062\b\b\u0001\u0010 \u001a\u00020\u00062\b\b\u0001\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010,\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b+\u0010)¨\u0006-"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/errorviews/ErrorScreenView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", ShareConstants.SHARE_TITLE, "", "setErrorTitle", "(Ljava/lang/String;)V", "titleRes", "(I)V", "subtitle", "setErrorSubtitle", "subtitleRes", "Landroid/graphics/drawable/Drawable;", "drawable", "setErrorIcon", "(Landroid/graphics/drawable/Drawable;)V", "drawableRes", "Lcom/aliexpress/aer/kernel/design/errorviews/a;", "type", "setErrorType", "(Lcom/aliexpress/aer/kernel/design/errorviews/a;)V", "customDrawable", "A", "(Lcom/aliexpress/aer/kernel/design/errorviews/a;Ljava/lang/Integer;)V", "buttonTitle", "B", "(IIII)V", "Lrj/c;", "x", "Lrj/c;", "binding", "Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "getPrimaryActionButton", "()Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "primaryActionButton", "getSecondaryActionButton", "secondaryActionButton", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ErrorScreenView extends ConstraintLayout {

    /* renamed from: x, reason: from kotlin metadata */
    public final C20827c binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ErrorScreenView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: A */
    public final void m22487A(AbstractC5593a type, Integer customDrawable) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, AbstractC5593a.c.f19125b)) {
            m22488B(AbstractC17784h.f52979f, AbstractC17784h.f52978e, AbstractC17784h.f52977d, customDrawable != null ? customDrawable.intValue() : AbstractC17781e.f52847w);
            return;
        }
        if (Intrinsics.areEqual(type, AbstractC5593a.h.f19130b)) {
            m22488B(AbstractC17784h.f52982i, AbstractC17784h.f52981h, AbstractC17784h.f52980g, customDrawable != null ? customDrawable.intValue() : AbstractC17781e.f52847w);
            return;
        }
        if (Intrinsics.areEqual(type, AbstractC5593a.d.f19126b)) {
            m22488B(AbstractC17784h.f52988o, AbstractC17784h.f52987n, AbstractC17784h.f52986m, customDrawable != null ? customDrawable.intValue() : AbstractC17781e.f52847w);
            return;
        }
        if (Intrinsics.areEqual(type, AbstractC5593a.b.f19124b)) {
            m22488B(AbstractC17784h.f52976c, AbstractC17784h.f52975b, AbstractC17784h.f52974a, customDrawable != null ? customDrawable.intValue() : AbstractC17781e.f52848x);
            return;
        }
        if (Intrinsics.areEqual(type, AbstractC5593a.e.f19127b)) {
            m22488B(AbstractC17784h.f52991r, AbstractC17784h.f52990q, AbstractC17784h.f52989p, customDrawable != null ? customDrawable.intValue() : AbstractC17781e.f52847w);
            return;
        }
        if (Intrinsics.areEqual(type, AbstractC5593a.i.f19131b)) {
            m22488B(AbstractC17784h.f52985l, AbstractC17784h.f52984k, AbstractC17784h.f52983j, customDrawable != null ? customDrawable.intValue() : AbstractC17781e.f52847w);
        } else if (Intrinsics.areEqual(type, AbstractC5593a.g.f19129b)) {
            m22488B(AbstractC17784h.f52997x, AbstractC17784h.f52996w, AbstractC17784h.f52995v, customDrawable != null ? customDrawable.intValue() : AbstractC17781e.f52847w);
        } else {
            if (!Intrinsics.areEqual(type, AbstractC5593a.f.f19128b)) {
                throw new NoWhenBranchMatchedException();
            }
            m22488B(AbstractC17784h.f52994u, AbstractC17784h.f52993t, AbstractC17784h.f52992s, customDrawable != null ? customDrawable.intValue() : AbstractC17781e.f52847w);
        }
    }

    /* renamed from: B */
    public final void m22488B(int title, int subtitle, int buttonTitle, int drawableRes) {
        setErrorTitle(title);
        setErrorSubtitle(subtitle);
        getPrimaryActionButton().setText(buttonTitle);
        setErrorIcon(drawableRes);
    }

    @NotNull
    public final AerButton getPrimaryActionButton() {
        AerButton errorPrimaryActionButton = this.binding.f61614c;
        Intrinsics.checkNotNullExpressionValue(errorPrimaryActionButton, "errorPrimaryActionButton");
        return errorPrimaryActionButton;
    }

    @NotNull
    public final AerButton getSecondaryActionButton() {
        AerButton errorSecondaryActionButton = this.binding.f61615d;
        Intrinsics.checkNotNullExpressionValue(errorSecondaryActionButton, "errorSecondaryActionButton");
        return errorSecondaryActionButton;
    }

    public final void setErrorIcon(@Nullable Drawable drawable) {
        this.binding.f61613b.setImageDrawable(drawable);
    }

    public final void setErrorSubtitle(@Nullable String subtitle) {
        this.binding.f61616e.setText(subtitle);
    }

    public final void setErrorTitle(@Nullable String title) {
        this.binding.f61617f.setText(title);
    }

    public final void setErrorType(@NotNull AbstractC5593a type) {
        Intrinsics.checkNotNullParameter(type, "type");
        m22487A(type, null);
    }

    public /* synthetic */ ErrorScreenView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    public final void setErrorIcon(@DrawableRes int drawableRes) {
        setErrorIcon(ContextCompat.m6903g(getContext(), drawableRes));
    }

    public final void setErrorSubtitle(@StringRes int subtitleRes) {
        setErrorSubtitle(getContext().getString(subtitleRes));
    }

    public final void setErrorTitle(@StringRes int titleRes) {
        setErrorTitle(getContext().getString(titleRes));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ErrorScreenView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C20827c c20827cM66691b = C20827c.m66691b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20827cM66691b, "inflate(...)");
        this.binding = c20827cM66691b;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17786j.f53049b0, i11, 0);
        AbstractC5593a abstractC5593a = (AbstractC5593a) ArraysKt.getOrNull(AbstractC5593a.f19123a.m22489a(), typedArrayObtainStyledAttributes.getInteger(AbstractC17786j.f53057f0, -1));
        if (abstractC5593a != null) {
            setErrorType(abstractC5593a);
        } else {
            String string = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53055e0);
            String string2 = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53053d0);
            String string3 = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53059g0);
            String string4 = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53061h0);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC17786j.f53051c0);
            c20827cM66691b.f61617f.setText(string);
            c20827cM66691b.f61616e.setText(string2);
            c20827cM66691b.f61613b.setImageDrawable(drawable);
            c20827cM66691b.f61614c.setText(string3);
            if (string4 != null && string4.length() != 0) {
                AerButton aerButton = c20827cM66691b.f61615d;
                aerButton.setText(string4);
                Intrinsics.checkNotNull(aerButton);
                AbstractC22255g.m70904d(aerButton);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
