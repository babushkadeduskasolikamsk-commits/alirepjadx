package com.aliexpress.aer.kernel.design.searchbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.searchbar.AerSearchBar;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17781e;
import p557rj.C20839o;
import p649uj.AbstractC22255g;
import p747xj.AbstractViewOnTouchListenerC23009a;
import p783yj.C23233f;

@Metadata(m57990d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001-\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0016\u0010\u0011J\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0018J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0018J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0018J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0018J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0018J0\u0010\u001f\u001a\u00020\n2!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n0\u0019¢\u0006\u0004\b\u001f\u0010 J0\u0010!\u001a\u00020\n2!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n0\u0019¢\u0006\u0004\b!\u0010 J0\u0010\"\u001a\u00020\n2!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n0\u0019¢\u0006\u0004\b\"\u0010 J\u0015\u0010$\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0018J\u0015\u0010(\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u0018J\u0015\u0010)\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u0018R/\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R3\u00107\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010+R0\u0010<\u001a\u0002082\u0006\u00109\u001a\u0002088\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0004\b:\u0010;\u0012\u0004\b@\u0010\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0011\u0010H\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/searchbar/AerSearchBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "H", "()V", "K", "Landroid/graphics/drawable/Drawable;", "drawable", "setLeftIcon", "(Landroid/graphics/drawable/Drawable;)V", "setRightIcon", "icon", "setContextActionIcon", "setClearIcon", "setSearchIcon", "iconRes", "(I)V", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", MtopJSBridge.MtopJSParam.f38572V, "listener", "setLeftIconClickListener", "(Lkotlin/jvm/functions/Function1;)V", "setRightIconClickListener", "setContextActionClickListener", "Lxj/a;", "setOnTextInputTouchListener", "(Lxj/a;)V", "visibility", "setLeftIconVisibility", "setRightIconVisibility", "setContextActionImageVisibility", "x", "Lkotlin/jvm/functions/Function1;", "clearListener", "yj/f", "y", "Lyj/f;", "searchInputTextWatcher", "z", "Landroid/graphics/drawable/Drawable;", "contextActionIcon", "A", "clearIcon", "B", "contextActionListener", "", "value", "C", "Z", "isDisplayClearButton", "()Z", "setDisplayClearButton", "(Z)V", "isDisplayClearButton$annotations", "Lrj/o;", "D", "Lrj/o;", "binding", "Landroid/widget/EditText;", "getSearchEditText", "()Landroid/widget/EditText;", "searchEditText", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerSearchBar.kt\ncom/aliexpress/aer/kernel/design/searchbar/AerSearchBar\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,185:1\n329#2,4:186\n*S KotlinDebug\n*F\n+ 1 AerSearchBar.kt\ncom/aliexpress/aer/kernel/design/searchbar/AerSearchBar\n*L\n165#1:186,4\n*E\n"})
/* loaded from: classes4.dex */
public final class AerSearchBar extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public Drawable clearIcon;

    /* renamed from: B, reason: from kotlin metadata */
    public Function1 contextActionListener;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isDisplayClearButton;

    /* renamed from: D, reason: from kotlin metadata */
    public final C20839o binding;

    /* renamed from: x, reason: from kotlin metadata */
    public final Function1 clearListener;

    /* renamed from: y, reason: from kotlin metadata */
    public final C23233f searchInputTextWatcher;

    /* renamed from: z, reason: from kotlin metadata */
    public Drawable contextActionIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerSearchBar(@NotNull Context context, @NotNull AttributeSet attrs, int i11) {
        super(context, attrs, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.clearListener = new Function1() { // from class: yj.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerSearchBar.m22630G(this.f69208a, (View) obj);
            }
        };
        this.searchInputTextWatcher = new C23233f(this);
        this.isDisplayClearButton = true;
        C20839o c20839oM66719b = C20839o.m66719b(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(c20839oM66719b, "inflate(...)");
        this.binding = c20839oM66719b;
        m22631H();
    }

    /* renamed from: G */
    public static final Unit m22630G(AerSearchBar aerSearchBar, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aerSearchBar.binding.f61684i.setText((CharSequence) null);
        return Unit.INSTANCE;
    }

    /* renamed from: H */
    private final void m22631H() {
        this.contextActionIcon = this.binding.f61677b.getDrawable();
        this.clearIcon = getContext().getDrawable(AbstractC17781e.f52826b);
        this.binding.f61684i.addTextChangedListener(this.searchInputTextWatcher);
        m22636K();
    }

    /* renamed from: I */
    public static final void m22632I(Function1 function1, View view) {
        function1.invoke(view);
    }

    /* renamed from: J */
    public static final void m22633J(Function1 function1, View view) {
        function1.invoke(view);
    }

    /* renamed from: L */
    public static final void m22634L(Function1 function1, View view) {
        function1.invoke(view);
    }

    /* renamed from: M */
    public static final void m22635M(Function1 function1, View view) {
        function1.invoke(view);
    }

    /* renamed from: K */
    public final void m22636K() {
        Editable text = this.binding.f61684i.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() <= 0 || !this.isDisplayClearButton) {
            this.binding.f61677b.setImageDrawable(this.contextActionIcon);
            ImageView imageView = this.binding.f61677b;
            final Function1 function1 = this.contextActionListener;
            imageView.setOnClickListener(function1 != null ? new View.OnClickListener() { // from class: yj.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AerSearchBar.m22635M(function1, view);
                }
            } : null);
            return;
        }
        this.binding.f61677b.setImageDrawable(this.clearIcon);
        ImageView imageView2 = this.binding.f61677b;
        final Function1 function12 = this.clearListener;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: yj.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerSearchBar.m22634L(function12, view);
            }
        });
    }

    @NotNull
    public final EditText getSearchEditText() {
        EditText searchInput = this.binding.f61684i;
        Intrinsics.checkNotNullExpressionValue(searchInput, "searchInput");
        return searchInput;
    }

    public final void setClearIcon(@Nullable Drawable icon) {
        this.clearIcon = icon;
        m22636K();
    }

    public final void setContextActionClickListener(@NotNull Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.contextActionListener = listener;
        m22636K();
    }

    public final void setContextActionIcon(@Nullable Drawable icon) {
        this.contextActionIcon = icon;
        m22636K();
    }

    public final void setContextActionImageVisibility(int visibility) {
        this.binding.f61677b.setVisibility(visibility);
    }

    public final void setDisplayClearButton(boolean z11) {
        this.isDisplayClearButton = z11;
        m22636K();
    }

    public final void setLeftIcon(@Nullable Drawable drawable) {
        this.binding.f61680e.setImageDrawable(drawable);
    }

    public final void setLeftIconClickListener(@NotNull final Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.f61680e.setOnClickListener(new View.OnClickListener() { // from class: yj.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerSearchBar.m22632I(listener, view);
            }
        });
    }

    public final void setLeftIconVisibility(int visibility) {
        this.binding.f61680e.setVisibility(visibility);
        if (visibility == 8) {
            TextView leftCounterText = this.binding.f61679d;
            Intrinsics.checkNotNullExpressionValue(leftCounterText, "leftCounterText");
            AbstractC22255g.m70901a(leftCounterText);
        }
    }

    public final void setOnTextInputTouchListener(@NotNull AbstractViewOnTouchListenerC23009a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getSearchEditText().setOnTouchListener(listener);
    }

    public final void setRightIcon(@Nullable Drawable drawable) {
        this.binding.f61682g.setImageDrawable(drawable);
    }

    public final void setRightIconClickListener(@NotNull final Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.f61682g.setOnClickListener(new View.OnClickListener() { // from class: yj.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerSearchBar.m22633J(listener, view);
            }
        });
    }

    public final void setRightIconVisibility(int visibility) {
        this.binding.f61682g.setVisibility(visibility);
        if (visibility == 8) {
            TextView rightCounterText = this.binding.f61681f;
            Intrinsics.checkNotNullExpressionValue(rightCounterText, "rightCounterText");
            AbstractC22255g.m70901a(rightCounterText);
        }
    }

    public final void setSearchIcon(@Nullable Drawable drawable) {
        this.binding.f61683h.setImageDrawable(drawable);
    }

    public final void setLeftIcon(int iconRes) {
        this.binding.f61680e.setImageResource(iconRes);
        ImageView leftImage = this.binding.f61680e;
        Intrinsics.checkNotNullExpressionValue(leftImage, "leftImage");
        AbstractC22255g.m70904d(leftImage);
    }

    public final void setRightIcon(int iconRes) {
        this.binding.f61682g.setImageResource(iconRes);
        ImageView rightImage = this.binding.f61682g;
        Intrinsics.checkNotNullExpressionValue(rightImage, "rightImage");
        AbstractC22255g.m70904d(rightImage);
    }

    public final void setSearchIcon(int iconRes) {
        this.binding.f61683h.setImageResource(iconRes);
    }

    public final void setClearIcon(int iconRes) {
        this.clearIcon = getContext().getDrawable(iconRes);
        m22636K();
    }

    public final void setContextActionIcon(int iconRes) {
        this.contextActionIcon = getContext().getDrawable(iconRes);
        m22636K();
    }
}
