package com.aliexpress.aer.kernel.design.input;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.C1496a;
import androidx.transition.AbstractC2835e;
import androidx.transition.C2836f;
import androidx.transition.Transition;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p239g4.C14718b;
import p239g4.C14727k;
import p365kj.AbstractC17781e;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17786j;
import p557rj.C20840p;
import p557rj.C20841q;
import p557rj.C20842r;
import p649uj.AbstractC22253e;

@Metadata(m57990d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0006]Y\u0087\u0001\u0088\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\r2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0017\u0010%\u001a\u00020\r2\b\b\u0001\u0010$\u001a\u00020\t¢\u0006\u0004\b%\u0010'J\u0017\u0010)\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010#¢\u0006\u0004\b)\u0010&J\u0017\u0010)\u001a\u00020\r2\b\b\u0001\u0010(\u001a\u00020\t¢\u0006\u0004\b)\u0010'J\u0019\u0010+\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b+\u0010&J\u0017\u0010+\u001a\u00020\r2\b\b\u0001\u0010*\u001a\u00020\t¢\u0006\u0004\b+\u0010'J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u00010#¢\u0006\u0004\b3\u0010&J\u0017\u00103\u001a\u00020\r2\b\b\u0001\u00102\u001a\u00020\t¢\u0006\u0004\b3\u0010'J\r\u00104\u001a\u00020\r¢\u0006\u0004\b4\u0010\u0011J\u0017\u00106\u001a\u00020\r2\u0006\u00105\u001a\u00020\u0012H\u0016¢\u0006\u0004\b6\u0010\u0015J\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u0012H\u0016¢\u0006\u0004\b8\u0010\u0015J\u0017\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u00020\u0012H\u0016¢\u0006\u0004\b:\u0010\u0015J\u0015\u0010<\u001a\u00020\r2\u0006\u0010;\u001a\u00020\t¢\u0006\u0004\b<\u0010'J\u001d\u0010?\u001a\u00020\r2\u0006\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\t¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bC\u0010DJ\u0017\u0010C\u001a\u00020\r2\b\b\u0001\u0010E\u001a\u00020\t¢\u0006\u0004\bC\u0010'J\u0015\u0010C\u001a\u00020\r2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bC\u0010HJ#\u0010L\u001a\u00020\r2\u0014\u0010K\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\r\u0018\u00010I¢\u0006\u0004\bL\u0010MJO\u0010U\u001a\u00020\r2\u0006\u0010N\u001a\u00020\t28\u0010K\u001a4\u0012\u0013\u0012\u00110P¢\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(S\u0012\u0015\u0012\u0013\u0018\u00010T¢\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00120O¢\u0006\u0004\bU\u0010VJ'\u0010W\u001a\u00020\u00122\u0006\u0010S\u001a\u00020P2\u0006\u0010N\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010T¢\u0006\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010_\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u00060iR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR*\u0010p\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010^\u001a\u0004\bn\u0010`\"\u0004\bo\u0010\u0015R\u0014\u0010r\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010qR\u0014\u0010s\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010qR\u0014\u0010t\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010qR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010z\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010wR\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u0017\u0010\u0081\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010^RU\u0010\u0084\u0001\u001aA\u0012\u0004\u0012\u00020\t\u00126\u00124\u0012\u0013\u0012\u00110P¢\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(S\u0012\u0015\u0012\u0013\u0018\u00010T¢\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00120O0\u0082\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010\u0083\u0001R\u0018\u0010\u0086\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010q¨\u0006\u0089\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/SlidingHintAerInput;", "Landroid/widget/LinearLayout;", "Lcom/aliexpress/aer/kernel/design/input/k;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "", "h", "(Landroid/util/AttributeSet;II)V", "i", "()V", "", "animate", "s", "(Z)V", "r", "Lcom/aliexpress/aer/kernel/design/input/SlidingHintAerInput$HintState;", "getHintState", "()Lcom/aliexpress/aer/kernel/design/input/SlidingHintAerInput$HintState;", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "", "caption", "setCaption", "(Ljava/lang/CharSequence;)V", "(I)V", "hint", "setHint", "text", "setText", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "message", "setError", "g", "enabled", "setEnabled", "clickable", "setClickable", "focusable", "setFocusable", "inputType", "setInputType", "width", "height", "q", "(II)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setRightDrawable", "(Landroid/graphics/drawable/Drawable;)V", "drawableRes", "", "imageUrl", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Landroid/view/View;", "listener", "setRightDrawableClickListener", "(Lkotlin/jvm/functions/Function1;)V", "action", "Lkotlin/Function2;", "Landroid/widget/TextView;", "Lkotlin/ParameterName;", "name", "view", "Landroid/view/KeyEvent;", "o", "(ILkotlin/jvm/functions/Function2;)V", "n", "(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z", "a", "Lcom/aliexpress/aer/kernel/design/input/SlidingHintAerInput$HintState;", "currentState", "value", "b", "Z", "isError", "()Z", "Lrj/r;", "c", "Lrj/r;", "inputViewBinding", "Lrj/p;", "d", "Lrj/p;", "inputEditViewCloseBinding", "Lcom/aliexpress/aer/kernel/design/input/SlidingHintAerInput$a;", "e", "Lcom/aliexpress/aer/kernel/design/input/SlidingHintAerInput$a;", "passwordModifier", "f", "getPasswordToggleEnabled", "setPasswordToggleEnabled", "passwordToggleEnabled", "I", "errorBackground", "focusedBackground", "unfocusedBackground", "Landroidx/constraintlayout/widget/a;", "j", "Landroidx/constraintlayout/widget/a;", "constraintSetClose", "k", "constraintSetOpen", "", "l", "F", "hintTextSizeClose", "m", "hintTextSizeOpen", "ignoreRestoredState", "", "Ljava/util/Map;", "onEditorActionListeners", "p", "unchangeablePrefixLength", "PasswordToggleState", "HintState", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SlidingHintAerInput extends LinearLayout implements InterfaceC5621k {

    /* renamed from: a, reason: from kotlin metadata */
    public HintState currentState;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isError;

    /* renamed from: c, reason: from kotlin metadata */
    public C20842r inputViewBinding;

    /* renamed from: d, reason: from kotlin metadata */
    public C20840p inputEditViewCloseBinding;

    /* renamed from: e, reason: from kotlin metadata */
    public final C5608a passwordModifier;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean passwordToggleEnabled;

    /* renamed from: g, reason: from kotlin metadata */
    public final int errorBackground;

    /* renamed from: h, reason: from kotlin metadata */
    public final int focusedBackground;

    /* renamed from: i, reason: from kotlin metadata */
    public final int unfocusedBackground;

    /* renamed from: j, reason: from kotlin metadata */
    public final C1496a constraintSetClose;

    /* renamed from: k, reason: from kotlin metadata */
    public final C1496a constraintSetOpen;

    /* renamed from: l, reason: from kotlin metadata */
    public float hintTextSizeClose;

    /* renamed from: m, reason: from kotlin metadata */
    public float hintTextSizeOpen;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean ignoreRestoredState;

    /* renamed from: o, reason: from kotlin metadata */
    public final Map onEditorActionListeners;

    /* renamed from: p, reason: from kotlin metadata */
    public int unchangeablePrefixLength;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/SlidingHintAerInput$HintState;", "", "<init>", "(Ljava/lang/String;I)V", "OPEN", "CLOSE", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class HintState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ HintState[] $VALUES;
        public static final HintState OPEN = new HintState("OPEN", 0);
        public static final HintState CLOSE = new HintState("CLOSE", 1);

        private static final /* synthetic */ HintState[] $values() {
            return new HintState[]{OPEN, CLOSE};
        }

        static {
            HintState[] hintStateArr$values = $values();
            $VALUES = hintStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(hintStateArr$values);
        }

        private HintState(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<HintState> getEntries() {
            return $ENTRIES;
        }

        public static HintState valueOf(String str) {
            return (HintState) Enum.valueOf(HintState.class, str);
        }

        public static HintState[] values() {
            return (HintState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/SlidingHintAerInput$PasswordToggleState;", "", "drawable", "", "transformationMethod", "Landroid/text/method/TransformationMethod;", "<init>", "(Ljava/lang/String;IILandroid/text/method/TransformationMethod;)V", "getDrawable", "()I", "getTransformationMethod", "()Landroid/text/method/TransformationMethod;", "SHOW", "HIDE", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class PasswordToggleState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PasswordToggleState[] $VALUES;
        private final int drawable;

        @Nullable
        private final TransformationMethod transformationMethod;
        public static final PasswordToggleState SHOW = new PasswordToggleState("SHOW", 0, AbstractC17781e.f52846v, null);
        public static final PasswordToggleState HIDE = new PasswordToggleState("HIDE", 1, AbstractC17781e.f52845u, new PasswordTransformationMethod());

        private static final /* synthetic */ PasswordToggleState[] $values() {
            return new PasswordToggleState[]{SHOW, HIDE};
        }

        static {
            PasswordToggleState[] passwordToggleStateArr$values = $values();
            $VALUES = passwordToggleStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(passwordToggleStateArr$values);
        }

        private PasswordToggleState(@DrawableRes String str, int i11, int i12, TransformationMethod transformationMethod) {
            this.drawable = i12;
            this.transformationMethod = transformationMethod;
        }

        @NotNull
        public static EnumEntries<PasswordToggleState> getEntries() {
            return $ENTRIES;
        }

        public static PasswordToggleState valueOf(String str) {
            return (PasswordToggleState) Enum.valueOf(PasswordToggleState.class, str);
        }

        public static PasswordToggleState[] values() {
            return (PasswordToggleState[]) $VALUES.clone();
        }

        public final int getDrawable() {
            return this.drawable;
        }

        @Nullable
        public final TransformationMethod getTransformationMethod() {
            return this.transformationMethod;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.input.SlidingHintAerInput$a */
    public final class C5608a {

        /* renamed from: a */
        public PasswordToggleState f19226a = PasswordToggleState.HIDE;

        public C5608a() {
        }

        /* renamed from: c */
        public static final Unit m22615c(C5608a c5608a, View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            for (PasswordToggleState passwordToggleState : PasswordToggleState.values()) {
                if (passwordToggleState != c5608a.f19226a) {
                    c5608a.m22620g(passwordToggleState);
                    return Unit.INSTANCE;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        /* renamed from: b */
        public final void m22616b() {
            SlidingHintAerInput.this.m22611q(AbstractC22253e.m70898d(28), AbstractC22253e.m70898d(28));
            SlidingHintAerInput.this.setRightDrawableClickListener(new Function1() { // from class: com.aliexpress.aer.kernel.design.input.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SlidingHintAerInput.C5608a.m22615c(this.f19245a, (View) obj);
                }
            });
            SlidingHintAerInput.this.setInputType(524432);
            m22620g(PasswordToggleState.HIDE);
        }

        /* renamed from: d */
        public final void m22617d(PasswordToggleState passwordToggleState) {
            SlidingHintAerInput.this.setRightDrawable(passwordToggleState.getDrawable());
            m22618e(passwordToggleState.getTransformationMethod());
        }

        /* renamed from: e */
        public final void m22618e(TransformationMethod transformationMethod) {
            C20840p c20840p = SlidingHintAerInput.this.inputEditViewCloseBinding;
            C20840p c20840p2 = null;
            if (c20840p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p = null;
            }
            int selectionEnd = c20840p.f61687c.getSelectionEnd();
            C20840p c20840p3 = SlidingHintAerInput.this.inputEditViewCloseBinding;
            if (c20840p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p3 = null;
            }
            c20840p3.f61687c.setTransformationMethod(transformationMethod);
            C20840p c20840p4 = SlidingHintAerInput.this.inputEditViewCloseBinding;
            if (c20840p4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            } else {
                c20840p2 = c20840p4;
            }
            c20840p2.f61687c.setSelection(selectionEnd);
        }

        /* renamed from: f */
        public final void m22619f() {
            SlidingHintAerInput.this.m22611q(-2, -2);
            SlidingHintAerInput.this.setRightDrawableClickListener(null);
            SlidingHintAerInput.this.setRightDrawable((Drawable) null);
            m22618e(null);
            SlidingHintAerInput.this.setInputType(1);
        }

        /* renamed from: g */
        public final void m22620g(PasswordToggleState passwordToggleState) {
            this.f19226a = passwordToggleState;
            m22617d(passwordToggleState);
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.input.SlidingHintAerInput$b */
    public static final class C5609b extends Transition {

        /* renamed from: J */
        public final TextView f19228J;

        /* renamed from: K */
        public final float f19229K;

        public C5609b(TextView textView, float f11) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            this.f19228J = textView;
            this.f19229K = f11;
        }

        /* renamed from: j0 */
        public static final void m22622j0(TextView textView, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            textView.setTextSize(0, ((Float) animatedValue).floatValue());
        }

        @Override // androidx.transition.Transition
        /* renamed from: h */
        public void mo13309h(C14727k transitionValues) {
            Intrinsics.checkNotNullParameter(transitionValues, "transitionValues");
        }

        /* renamed from: i0 */
        public final ValueAnimator m22623i0(final TextView textView, float f11, long j11) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(textView.getTextSize(), f11);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            valueAnimatorOfFloat.setDuration(j11);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.aer.kernel.design.input.r
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SlidingHintAerInput.C5609b.m22622j0(textView, valueAnimator);
                }
            });
            return valueAnimatorOfFloat;
        }

        @Override // androidx.transition.Transition
        /* renamed from: m */
        public void mo13312m(C14727k transitionValues) {
            Intrinsics.checkNotNullParameter(transitionValues, "transitionValues");
        }

        @Override // androidx.transition.Transition
        /* renamed from: q */
        public Animator mo13316q(ViewGroup sceneRoot, C14727k c14727k, C14727k c14727k2) {
            Intrinsics.checkNotNullParameter(sceneRoot, "sceneRoot");
            return m22623i0(this.f19228J, this.f19229K, 300L);
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.input.SlidingHintAerInput$c */
    public /* synthetic */ class C5610c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19230a;

        static {
            int[] iArr = new int[HintState.values().length];
            try {
                iArr[HintState.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HintState.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19230a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingHintAerInput(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.currentState = HintState.CLOSE;
        this.passwordModifier = new C5608a();
        this.errorBackground = AbstractC17781e.f52834j;
        this.focusedBackground = AbstractC17781e.f52836l;
        this.unfocusedBackground = AbstractC17781e.f52837m;
        this.constraintSetClose = new C1496a();
        this.constraintSetOpen = new C1496a();
        this.onEditorActionListeners = new LinkedHashMap();
        m22601i();
        m22600h(attrs, 0, 0);
    }

    private final HintState getHintState() {
        Editable text;
        C20840p c20840p = this.inputEditViewCloseBinding;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        CharSequence text2 = c20840p.f61688d.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        return (StringsKt.isBlank(text2) || (((text = c20840p.f61687c.getText()) == null || text.length() == 0) && !c20840p.f61687c.hasFocus())) ? HintState.CLOSE : HintState.OPEN;
    }

    /* renamed from: h */
    private final void m22600h(AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, AbstractC17786j.f53087u0, defStyleAttr, defStyleRes);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            setCaption(typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53093x0));
            setHint(typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53095y0));
            setText(typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53021C0));
            setEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC17786j.f53089v0, true));
            setInputType(typedArrayObtainStyledAttributes.getInteger(AbstractC17786j.f53091w0, 1));
            this.ignoreRestoredState = typedArrayObtainStyledAttributes.getBoolean(AbstractC17786j.f53097z0, false);
            setRightDrawable(typedArrayObtainStyledAttributes.getDrawable(AbstractC17786j.f53019B0));
            setPasswordToggleEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC17786j.f53017A0, false));
        } catch (Throwable th2) {
            try {
                Log.e("SlidingHintAerInput", "Error appears on parse attrs", th2);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* renamed from: i */
    private final void m22601i() {
        setOrientation(1);
        super.setClickable(true);
        C20842r c20842rM66726b = C20842r.m66726b(LayoutInflater.from(getContext()), this);
        this.inputViewBinding = c20842rM66726b;
        if (c20842rM66726b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputViewBinding");
            c20842rM66726b = null;
        }
        this.inputEditViewCloseBinding = c20842rM66726b.f61697c;
        C20841q c20841qM66723c = C20841q.m66723c(LayoutInflater.from(getContext()), null, false);
        Intrinsics.checkNotNullExpressionValue(c20841qM66723c, "inflate(...)");
        C20842r c20842r = this.inputViewBinding;
        if (c20842r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputViewBinding");
            c20842r = null;
        }
        C20840p c20840p = c20842r.f61697c;
        this.constraintSetClose.m6445j(c20840p.f61686b);
        this.hintTextSizeClose = c20840p.f61688d.getTextSize();
        c20840p.f61687c.m22570f(new Function2() { // from class: com.aliexpress.aer.kernel.design.input.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SlidingHintAerInput.m22602j(this.f19241a, (View) obj, ((Boolean) obj2).booleanValue());
            }
        });
        c20840p.f61687c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.aliexpress.aer.kernel.design.input.n
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return SlidingHintAerInput.m22603k(this.f19242a, textView, i11, keyEvent);
            }
        });
        c20840p.f61687c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.kernel.design.input.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SlidingHintAerInput.m22604l(this.f19243a, view);
            }
        });
        c20840p.f61687c.setOnAutoFill(new Function0() { // from class: com.aliexpress.aer.kernel.design.input.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SlidingHintAerInput.m22605m(this.f19244a);
            }
        });
        c20840p.f61687c.setTypeface(Typeface.DEFAULT);
        this.constraintSetOpen.m6445j(c20841qM66723c.getRoot());
        this.hintTextSizeOpen = c20841qM66723c.f61693d.getTextSize();
        m22607t(this, false, 1, null);
    }

    /* renamed from: j */
    public static final Unit m22602j(SlidingHintAerInput slidingHintAerInput, View view, boolean z11) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        slidingHintAerInput.m22613s(true);
        slidingHintAerInput.m22612r();
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public static final boolean m22603k(SlidingHintAerInput slidingHintAerInput, TextView textView, int i11, KeyEvent keyEvent) {
        Intrinsics.checkNotNull(textView);
        return slidingHintAerInput.m22609n(textView, i11, keyEvent);
    }

    /* renamed from: l */
    public static final void m22604l(SlidingHintAerInput slidingHintAerInput, View view) {
        slidingHintAerInput.performClick();
    }

    /* renamed from: m */
    public static final Unit m22605m(SlidingHintAerInput slidingHintAerInput) {
        slidingHintAerInput.m22613s(false);
        return Unit.INSTANCE;
    }

    /* renamed from: p */
    public static final void m22606p(Function1 function1, View view) {
        if (function1 != null) {
            Intrinsics.checkNotNull(view);
            function1.invoke(view);
        }
    }

    /* renamed from: t */
    public static /* synthetic */ void m22607t(SlidingHintAerInput slidingHintAerInput, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        slidingHintAerInput.m22613s(z11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray container) {
        if (!this.ignoreRestoredState) {
            super.dispatchRestoreInstanceState(container);
        }
        m22613s(false);
    }

    /* renamed from: g */
    public final void m22608g() {
        if (this.isError) {
            this.isError = false;
            C20842r c20842r = this.inputViewBinding;
            C20842r c20842r2 = null;
            if (c20842r == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputViewBinding");
                c20842r = null;
            }
            c20842r.f61698d.setVisibility(8);
            C20842r c20842r3 = this.inputViewBinding;
            if (c20842r3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputViewBinding");
            } else {
                c20842r2 = c20842r3;
            }
            setCaption(c20842r2.f61696b.getText());
            m22612r();
        }
    }

    @Override // com.aliexpress.aer.kernel.design.input.InterfaceC5621k
    @NotNull
    public android.widget.EditText getEditText() {
        C20840p c20840p = this.inputEditViewCloseBinding;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        EditText editText = c20840p.f61687c;
        Intrinsics.checkNotNullExpressionValue(editText, "editText");
        return editText;
    }

    public final boolean getPasswordToggleEnabled() {
        return this.passwordToggleEnabled;
    }

    @Override // com.aliexpress.aer.kernel.design.input.InterfaceC5621k
    @NotNull
    public Editable getText() {
        C20840p c20840p = this.inputEditViewCloseBinding;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        Editable text = c20840p.f61687c.getText();
        Intrinsics.checkNotNull(text);
        return text;
    }

    /* renamed from: n */
    public final boolean m22609n(TextView view, int action, KeyEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Function2 function2 = (Function2) this.onEditorActionListeners.get(Integer.valueOf(action));
        if (function2 != null) {
            return ((Boolean) function2.invoke(view, event)).booleanValue();
        }
        return false;
    }

    /* renamed from: o */
    public final void m22610o(int action, Function2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onEditorActionListeners.put(Integer.valueOf(action), listener);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event != null && event.getAction() == 1) {
            C20840p c20840p = this.inputEditViewCloseBinding;
            C20840p c20840p2 = null;
            if (c20840p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p = null;
            }
            c20840p.f61687c.requestFocus();
            C20840p c20840p3 = this.inputEditViewCloseBinding;
            if (c20840p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p3 = null;
            }
            EditText editText = c20840p3.f61687c;
            C20840p c20840p4 = this.inputEditViewCloseBinding;
            if (c20840p4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            } else {
                c20840p2 = c20840p4;
            }
            Editable text = c20840p2.f61687c.getText();
            editText.setSelection(text != null ? text.length() : 0);
        }
        return super.onTouchEvent(event);
    }

    /* renamed from: q */
    public final void m22611q(int width, int height) {
        C20840p c20840p = this.inputEditViewCloseBinding;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        ViewGroup.LayoutParams layoutParams = c20840p.f61689e.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.constraintSetClose.m6452q(AbstractC17782f.f52932u0, width);
        this.constraintSetClose.m6450o(AbstractC17782f.f52932u0, height);
        this.constraintSetOpen.m6452q(AbstractC17782f.f52932u0, width);
        this.constraintSetOpen.m6450o(AbstractC17782f.f52932u0, height);
    }

    /* renamed from: r */
    public final void m22612r() {
        int i11;
        C20840p c20840p = null;
        if (this.isError) {
            i11 = this.errorBackground;
        } else {
            C20840p c20840p2 = this.inputEditViewCloseBinding;
            if (c20840p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p2 = null;
            }
            i11 = c20840p2.f61687c.hasFocus() ? this.focusedBackground : this.unfocusedBackground;
        }
        C20840p c20840p3 = this.inputEditViewCloseBinding;
        if (c20840p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p = c20840p3;
        }
        c20840p.f61686b.setBackgroundResource(i11);
    }

    /* renamed from: s */
    public final void m22613s(boolean animate) {
        C1496a c1496a;
        float f11;
        HintState hintState = getHintState();
        if (hintState == this.currentState) {
            return;
        }
        this.currentState = hintState;
        int i11 = C5610c.f19230a[hintState.ordinal()];
        if (i11 == 1) {
            c1496a = this.constraintSetOpen;
            f11 = this.hintTextSizeOpen;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            c1496a = this.constraintSetClose;
            f11 = this.hintTextSizeClose;
        }
        C20840p c20840p = null;
        if (animate) {
            C2836f c2836f = new C2836f();
            c2836f.m13377r0(0);
            C2836f c2836fM13369j0 = c2836f.m13369j0(new C14718b());
            C20840p c20840p2 = this.inputEditViewCloseBinding;
            if (c20840p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p2 = null;
            }
            TextView hintText = c20840p2.f61688d;
            Intrinsics.checkNotNullExpressionValue(hintText, "hintText");
            c2836fM13369j0.m13369j0(new C5609b(hintText, f11));
            C20840p c20840p3 = this.inputEditViewCloseBinding;
            if (c20840p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p3 = null;
            }
            AbstractC2835e.m13362b(c20840p3.f61686b, c2836f);
        } else {
            C20840p c20840p4 = this.inputEditViewCloseBinding;
            if (c20840p4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p4 = null;
            }
            c20840p4.f61688d.setTextSize(0, f11);
        }
        int iM6461z = c1496a.m6461z(AbstractC17782f.f52932u0);
        C20840p c20840p5 = this.inputEditViewCloseBinding;
        if (c20840p5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p5 = null;
        }
        if (iM6461z != c20840p5.f61689e.getVisibility()) {
            int i12 = AbstractC17782f.f52932u0;
            C20840p c20840p6 = this.inputEditViewCloseBinding;
            if (c20840p6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
                c20840p6 = null;
            }
            c1496a.m6436K(i12, c20840p6.f61689e.getVisibility());
        }
        C20840p c20840p7 = this.inputEditViewCloseBinding;
        if (c20840p7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p = c20840p7;
        }
        c1496a.m6439d(c20840p.f61686b);
    }

    public final void setCaption(@Nullable CharSequence caption) {
        C20842r c20842r = this.inputViewBinding;
        C20842r c20842r2 = null;
        if (c20842r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputViewBinding");
            c20842r = null;
        }
        c20842r.f61696b.setText(caption);
        C20842r c20842r3 = this.inputViewBinding;
        if (c20842r3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputViewBinding");
        } else {
            c20842r2 = c20842r3;
        }
        c20842r2.f61696b.setVisibility((this.isError || caption == null || !(StringsKt.isBlank(caption) ^ true)) ? 8 : 0);
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        super.setClickable(clickable);
        C20840p c20840p = this.inputEditViewCloseBinding;
        C20840p c20840p2 = null;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61686b.setClickable(clickable);
        C20840p c20840p3 = this.inputEditViewCloseBinding;
        if (c20840p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p3 = null;
        }
        c20840p3.f61687c.setClickable(clickable);
        C20840p c20840p4 = this.inputEditViewCloseBinding;
        if (c20840p4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p2 = c20840p4;
        }
        c20840p2.f61689e.setClickable(clickable);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        C20840p c20840p = this.inputEditViewCloseBinding;
        C20840p c20840p2 = null;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61686b.setEnabled(enabled);
        C20840p c20840p3 = this.inputEditViewCloseBinding;
        if (c20840p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p3 = null;
        }
        c20840p3.f61687c.setEnabled(enabled);
        C20840p c20840p4 = this.inputEditViewCloseBinding;
        if (c20840p4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p2 = c20840p4;
        }
        c20840p2.f61689e.setEnabled(enabled);
    }

    public final void setError(@Nullable CharSequence message) {
        C20842r c20842r = this.inputViewBinding;
        if (c20842r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputViewBinding");
            c20842r = null;
        }
        this.isError = true;
        c20842r.f61698d.setText(message);
        if (message != null && (!StringsKt.isBlank(message))) {
            c20842r.f61698d.setVisibility(0);
        }
        c20842r.f61696b.setVisibility(8);
        m22612r();
    }

    @Override // android.view.View
    public void setFocusable(boolean focusable) {
        super.setFocusable(focusable);
        C20840p c20840p = this.inputEditViewCloseBinding;
        C20840p c20840p2 = null;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61686b.setFocusable(focusable);
        C20840p c20840p3 = this.inputEditViewCloseBinding;
        if (c20840p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p3 = null;
        }
        c20840p3.f61687c.setFocusable(focusable);
        C20840p c20840p4 = this.inputEditViewCloseBinding;
        if (c20840p4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p2 = c20840p4;
        }
        c20840p2.f61689e.setFocusable(focusable);
    }

    public final void setHint(@Nullable CharSequence hint) {
        C20840p c20840p = this.inputEditViewCloseBinding;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61688d.setText(hint);
        m22607t(this, false, 1, null);
    }

    public final void setInputType(int inputType) {
        C20840p c20840p = this.inputEditViewCloseBinding;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61687c.setInputType(inputType);
    }

    public final void setPasswordToggleEnabled(boolean z11) {
        if (z11 == this.passwordToggleEnabled) {
            return;
        }
        this.passwordToggleEnabled = z11;
        if (z11) {
            this.passwordModifier.m22616b();
        } else {
            this.passwordModifier.m22619f();
        }
    }

    public final void setRightDrawable(@Nullable Drawable drawable) {
        C20840p c20840p = this.inputEditViewCloseBinding;
        C20840p c20840p2 = null;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61689e.setVisibility(drawable != null ? 0 : 8);
        C20840p c20840p3 = this.inputEditViewCloseBinding;
        if (c20840p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p2 = c20840p3;
        }
        c20840p2.f61689e.setImageDrawable(drawable);
    }

    public final void setRightDrawableClickListener(@Nullable final Function1<? super View, Unit> listener) {
        C20840p c20840p = this.inputEditViewCloseBinding;
        C20840p c20840p2 = null;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61689e.setClickable(listener != null);
        C20840p c20840p3 = this.inputEditViewCloseBinding;
        if (c20840p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p3 = null;
        }
        c20840p3.f61689e.setFocusable(listener != null);
        C20840p c20840p4 = this.inputEditViewCloseBinding;
        if (c20840p4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p2 = c20840p4;
        }
        c20840p2.f61689e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.kernel.design.input.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SlidingHintAerInput.m22606p(listener, view);
            }
        });
    }

    @Override // com.aliexpress.aer.kernel.design.input.InterfaceC5621k
    public void setText(@Nullable CharSequence text) {
        C20840p c20840p = this.inputEditViewCloseBinding;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61687c.setText(text);
        this.unchangeablePrefixLength = text != null ? text.length() : 0;
        m22607t(this, false, 1, null);
    }

    public final void setCaption(@StringRes int caption) {
        setCaption(getContext().getString(caption));
    }

    public final void setHint(@StringRes int hint) {
        setHint(getContext().getString(hint));
    }

    public final void setRightDrawable(@DrawableRes int drawableRes) {
        C20840p c20840p = this.inputEditViewCloseBinding;
        C20840p c20840p2 = null;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61689e.setVisibility(drawableRes != 0 ? 0 : 8);
        C20840p c20840p3 = this.inputEditViewCloseBinding;
        if (c20840p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p2 = c20840p3;
        }
        c20840p2.f61689e.setImageResource(drawableRes);
    }

    public final void setText(@StringRes int text) {
        setText(getContext().getString(text));
    }

    public final void setRightDrawable(@NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        C20840p c20840p = this.inputEditViewCloseBinding;
        C20840p c20840p2 = null;
        if (c20840p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
            c20840p = null;
        }
        c20840p.f61689e.setVisibility(0);
        C20840p c20840p3 = this.inputEditViewCloseBinding;
        if (c20840p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditViewCloseBinding");
        } else {
            c20840p2 = c20840p3;
        }
        c20840p2.f61689e.m17335j(imageUrl);
    }

    public final void setError(@StringRes int message) {
        setError(getContext().getString(message));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingHintAerInput(@NotNull Context context, @NotNull AttributeSet attrs, int i11) {
        super(context, attrs, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.currentState = HintState.CLOSE;
        this.passwordModifier = new C5608a();
        this.errorBackground = AbstractC17781e.f52834j;
        this.focusedBackground = AbstractC17781e.f52836l;
        this.unfocusedBackground = AbstractC17781e.f52837m;
        this.constraintSetClose = new C1496a();
        this.constraintSetOpen = new C1496a();
        this.onEditorActionListeners = new LinkedHashMap();
        m22601i();
        m22600h(attrs, i11, 0);
    }
}
