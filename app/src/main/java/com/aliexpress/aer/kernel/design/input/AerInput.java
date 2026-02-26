package com.aliexpress.aer.kernel.design.input;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17778b;
import p365kj.AbstractC17781e;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;
import p365kj.AbstractC17786j;

@Metadata(m57990d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001AB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R#\u0010\u001e\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010!\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010%R\u001d\u0010+\u001a\u0004\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010*R\u001d\u0010.\u001a\u0004\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010*R\u0016\u00101\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R(\u0010=\u001a\u0004\u0018\u0001022\b\u00108\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010@\u001a\u0004\u0018\u0001022\b\u00108\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<¨\u0006B"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/AerInput;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "k", "()V", "j", "Lcom/aliexpress/aer/kernel/design/input/AerInput$Size;", "size", "l", "(Landroid/content/Context;Lcom/aliexpress/aer/kernel/design/input/AerInput$Size;)V", "Landroid/widget/EditText;", "a", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "setEditText", "(Landroid/widget/EditText;)V", "editText", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle", "c", "getTvCaption", "tvCaption", "", "d", "getErrorColor", "()I", "errorColor", "Landroid/graphics/drawable/Drawable;", "e", "getErrorBg", "()Landroid/graphics/drawable/Drawable;", "errorBg", "f", "getErrorLargeBg", "errorLargeBg", "g", "Landroid/graphics/drawable/Drawable;", "normalBg", "", "h", "Ljava/lang/CharSequence;", "currentCaptionText", "i", "Lcom/aliexpress/aer/kernel/design/input/AerInput$Size;", "value", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", ShareConstants.SHARE_TITLE, "getCaption", "setCaption", "caption", "Size", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AerInput extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public android.widget.EditText editText;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy tvTitle;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy tvCaption;

    /* renamed from: d, reason: from kotlin metadata */
    public final Lazy errorColor;

    /* renamed from: e, reason: from kotlin metadata */
    public final Lazy errorBg;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy errorLargeBg;

    /* renamed from: g, reason: from kotlin metadata */
    public Drawable normalBg;

    /* renamed from: h, reason: from kotlin metadata */
    public CharSequence currentCaptionText;

    /* renamed from: i, reason: from kotlin metadata */
    public Size size;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/AerInput$Size;", "", "<init>", "(Ljava/lang/String;I)V", "MEDIUM", "LARGE", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Size {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Size[] $VALUES;
        public static final Size MEDIUM = new Size("MEDIUM", 0);
        public static final Size LARGE = new Size("LARGE", 1);

        private static final /* synthetic */ Size[] $values() {
            return new Size[]{MEDIUM, LARGE};
        }

        static {
            Size[] sizeArr$values = $values();
            $VALUES = sizeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sizeArr$values);
        }

        private Size(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Size> getEntries() {
            return $ENTRIES;
        }

        public static Size valueOf(String str) {
            return (Size) Enum.valueOf(Size.class, str);
        }

        public static Size[] values() {
            return (Size[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.input.AerInput$a */
    public /* synthetic */ class C5604a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19195a;

        static {
            int[] iArr = new int[Size.values().length];
            try {
                iArr[Size.MEDIUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Size.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19195a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerInput(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.tvTitle = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.kernel.design.input.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInput.m22564o(this.f19231a);
            }
        });
        this.tvCaption = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.kernel.design.input.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInput.m22563n(this.f19232a);
            }
        });
        this.errorColor = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.kernel.design.input.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AerInput.m22560h(this.f19233a));
            }
        });
        this.errorBg = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.kernel.design.input.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInput.m22559g(this.f19234a);
            }
        });
        this.errorLargeBg = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.kernel.design.input.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInput.m22561i(this.f19235a);
            }
        });
        this.size = Size.MEDIUM;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, AbstractC17786j.f53078q, 0, 0);
        try {
            m22567l(context, Size.values()[typedArrayObtainStyledAttributes.getInteger(AbstractC17786j.f53086u, 0)]);
            String string = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53090w);
            String str = "";
            string = string == null ? "" : string;
            String string2 = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53080r);
            if (string2 != null) {
                str = string2;
            }
            String string3 = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53088v);
            String string4 = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53084t);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC17786j.f53082s);
            setTitle(string);
            setCaption(str);
            getEditText().setText(string3);
            getEditText().setHint(string4);
            getEditText().setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: g */
    public static final Drawable m22559g(AerInput aerInput) {
        return aerInput.getContext().getDrawable(AbstractC17781e.f52832h);
    }

    private final Drawable getErrorBg() {
        return (Drawable) this.errorBg.getValue();
    }

    private final int getErrorColor() {
        return ((Number) this.errorColor.getValue()).intValue();
    }

    private final Drawable getErrorLargeBg() {
        return (Drawable) this.errorLargeBg.getValue();
    }

    private final TextView getTvCaption() {
        return (TextView) this.tvCaption.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.tvTitle.getValue();
    }

    /* renamed from: h */
    public static final int m22560h(AerInput aerInput) {
        Resources.Theme theme = aerInput.getContext().getTheme();
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(AbstractC17778b.f52784f, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: i */
    public static final Drawable m22561i(AerInput aerInput) {
        return aerInput.getContext().getDrawable(AbstractC17781e.f52833i);
    }

    /* renamed from: m */
    public static final void m22562m(AerInput aerInput, View view) {
        aerInput.performClick();
    }

    /* renamed from: n */
    public static final TextView m22563n(AerInput aerInput) {
        return (TextView) aerInput.findViewById(AbstractC17782f.f52915m);
    }

    /* renamed from: o */
    public static final TextView m22564o(AerInput aerInput) {
        return (TextView) aerInput.findViewById(AbstractC17782f.f52866H0);
    }

    @Nullable
    public final CharSequence getCaption() {
        return getTvCaption().getText();
    }

    @NotNull
    public final android.widget.EditText getEditText() {
        android.widget.EditText editText = this.editText;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editText");
        return null;
    }

    @Nullable
    public final CharSequence getTitle() {
        return getTvTitle().getText();
    }

    /* renamed from: j */
    public final void m22565j() {
        getTvCaption().setVisibility(8);
    }

    /* renamed from: k */
    public final void m22566k() {
        getTvTitle().setVisibility(8);
    }

    /* renamed from: l */
    public final void m22567l(Context context, Size size) {
        int i11;
        this.size = size;
        setOrientation(1);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.inflate(AbstractC17783g.f52968u, (ViewGroup) this, true);
        int i12 = C5604a.f19195a[size.ordinal()];
        if (i12 == 1) {
            i11 = AbstractC17783g.f52967t;
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = AbstractC17783g.f52966s;
        }
        View viewInflate = layoutInflaterFrom.inflate(i11, (ViewGroup) this, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.EditText");
        android.widget.EditText editText = (android.widget.EditText) viewInflate;
        editText.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.kernel.design.input.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerInput.m22562m(this.f19236a, view);
            }
        });
        setEditText(editText);
        addView(getEditText(), 1);
        this.normalBg = getEditText().getBackground();
        this.currentCaptionText = getCaption();
    }

    public final void setCaption(@Nullable CharSequence charSequence) {
        this.currentCaptionText = charSequence;
        getTvCaption().setText(charSequence);
    }

    public final void setEditText(@NotNull android.widget.EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.editText = editText;
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        getTvTitle().setText(charSequence);
    }
}
