package com.aliexpress.aer.kernel.design.input;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.AbstractC1576a;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.taobao.accs.common.Constants;
import com.taobao.orange.model.NameSpaceDO;
import io.appmetrica.analytics.impl.C15856P2;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17779c;
import p365kj.AbstractC17781e;
import p365kj.AbstractC17786j;
import p557rj.C20832h;
import p649uj.AbstractC22253e;

@Metadata(m57990d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0005bcdefB1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u0015*\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010 \u001a\u00020\f2\b\b\u0001\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010\"J\u0019\u0010#\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010#\u001a\u00020\f2\b\b\u0001\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\"J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J7\u00104\u001a\u00020\f2\u0006\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0007H\u0014¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b6\u0010!J\u0017\u00107\u001a\u00020\f2\b\b\u0001\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b7\u0010\"J\r\u00108\u001a\u00020\f¢\u0006\u0004\b8\u0010\u000eJ\u0015\u00109\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b9\u0010!J\u0015\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\"J\u0017\u0010>\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J\u0017\u0010>\u001a\u00020\f2\b\b\u0001\u0010@\u001a\u00020\u0007¢\u0006\u0004\b>\u0010\"J\u0015\u0010C\u001a\u00020\f2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR$\u0010S\u001a\u00020M2\u0006\u0010N\u001a\u00020M8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010Y\u001a\u00020T2\u0006\u0010N\u001a\u00020T8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010]\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u00158\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bZ\u0010[\"\u0004\b\\\u0010\u0018R\u0018\u0010a\u001a\u00060^R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006g"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/FreshInput;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/aliexpress/aer/kernel/design/input/k;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "I", "()V", "H", "(Landroid/util/AttributeSet;II)V", "F", "E", "Q", "P", "Lcom/aliexpress/aer/kernel/design/input/FreshInput$ActionButtonType;", "type", "setupActionButton", "(Lcom/aliexpress/aer/kernel/design/input/FreshInput$ActionButtonType;)V", "O", "(I)Lcom/aliexpress/aer/kernel/design/input/FreshInput$ActionButtonType;", "", "getHint", "()Ljava/lang/CharSequence;", "", "text", "setHint", "(Ljava/lang/String;)V", "(I)V", "setText", "(Ljava/lang/CharSequence;)V", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "", "enabled", "setEnabled", "(Z)V", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "N", "M", "G", "L", "inputType", "setInputType", "Landroid/graphics/drawable/Drawable;", "icon", "setCustomActionButtonIcon", "(Landroid/graphics/drawable/Drawable;)V", Constants.SEND_TYPE_RES, "Landroid/view/View$OnClickListener;", "listener", "setCustomActionButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Lrj/h;", "x", "Lrj/h;", "binding", "Landroidx/constraintlayout/widget/a;", "y", "Landroidx/constraintlayout/widget/a;", "originalConstraintSet", "Lcom/aliexpress/aer/kernel/design/input/FreshInput$BackgroundState;", "value", "z", "Lcom/aliexpress/aer/kernel/design/input/FreshInput$BackgroundState;", "setBackgroundState", "(Lcom/aliexpress/aer/kernel/design/input/FreshInput$BackgroundState;)V", "backgroundState", "Lcom/aliexpress/aer/kernel/design/input/FreshInput$HintState;", "A", "Lcom/aliexpress/aer/kernel/design/input/FreshInput$HintState;", "setHintState", "(Lcom/aliexpress/aer/kernel/design/input/FreshInput$HintState;)V", "hintState", "B", "Lcom/aliexpress/aer/kernel/design/input/FreshInput$ActionButtonType;", "setActionButtonState", "actionButtonState", "Lcom/aliexpress/aer/kernel/design/input/FreshInput$a;", "C", "Lcom/aliexpress/aer/kernel/design/input/FreshInput$a;", "passwordModifier", "HintState", "ActionButtonType", "BackgroundState", "PasswordToggleState", "a", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFreshInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FreshInput.kt\ncom/aliexpress/aer/kernel/design/input/FreshInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 5 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,337:1\n1#2:338\n262#3,2:339\n262#3,2:341\n262#3,2:343\n262#3,2:345\n262#3,2:347\n49#4:349\n65#4,16:350\n93#4,3:366\n59#5,2:369\n*S KotlinDebug\n*F\n+ 1 FreshInput.kt\ncom/aliexpress/aer/kernel/design/input/FreshInput\n*L\n134#1:339,2\n148#1:341,2\n156#1:343,2\n169#1:345,2\n180#1:347,2\n186#1:349\n186#1:350,16\n186#1:366,3\n192#1:369,2\n*E\n"})
/* loaded from: classes4.dex */
public final class FreshInput extends ConstraintLayout implements InterfaceC5621k {

    /* renamed from: A, reason: from kotlin metadata */
    public HintState hintState;

    /* renamed from: B, reason: from kotlin metadata */
    public ActionButtonType actionButtonState;

    /* renamed from: C, reason: from kotlin metadata */
    public final C5605a passwordModifier;

    /* renamed from: x, reason: from kotlin metadata */
    public final C20832h binding;

    /* renamed from: y, reason: from kotlin metadata */
    public final C1496a originalConstraintSet;

    /* renamed from: z, reason: from kotlin metadata */
    public BackgroundState backgroundState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/FreshInput$ActionButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "INVISIBLE", "CLEAR_BUFFER", "PASSWORD", NameSpaceDO.TYPE_CUSTOM, "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ActionButtonType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ActionButtonType[] $VALUES;
        public static final ActionButtonType INVISIBLE = new ActionButtonType("INVISIBLE", 0);
        public static final ActionButtonType CLEAR_BUFFER = new ActionButtonType("CLEAR_BUFFER", 1);
        public static final ActionButtonType PASSWORD = new ActionButtonType("PASSWORD", 2);
        public static final ActionButtonType CUSTOM = new ActionButtonType(NameSpaceDO.TYPE_CUSTOM, 3);

        private static final /* synthetic */ ActionButtonType[] $values() {
            return new ActionButtonType[]{INVISIBLE, CLEAR_BUFFER, PASSWORD, CUSTOM};
        }

        static {
            ActionButtonType[] actionButtonTypeArr$values = $values();
            $VALUES = actionButtonTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(actionButtonTypeArr$values);
        }

        private ActionButtonType(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ActionButtonType> getEntries() {
            return $ENTRIES;
        }

        public static ActionButtonType valueOf(String str) {
            return (ActionButtonType) Enum.valueOf(ActionButtonType.class, str);
        }

        public static ActionButtonType[] values() {
            return (ActionButtonType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/FreshInput$BackgroundState;", "", C15856P2.f46649g, "", "<init>", "(Ljava/lang/String;II)V", "getBackground", "()I", "DEFAULT", "ERROR", "FOCUS", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class BackgroundState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BackgroundState[] $VALUES;
        public static final BackgroundState DEFAULT = new BackgroundState("DEFAULT", 0, AbstractC17781e.f52840p);
        public static final BackgroundState ERROR = new BackgroundState("ERROR", 1, AbstractC17781e.f52841q);
        public static final BackgroundState FOCUS = new BackgroundState("FOCUS", 2, AbstractC17781e.f52842r);
        private final int background;

        private static final /* synthetic */ BackgroundState[] $values() {
            return new BackgroundState[]{DEFAULT, ERROR, FOCUS};
        }

        static {
            BackgroundState[] backgroundStateArr$values = $values();
            $VALUES = backgroundStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(backgroundStateArr$values);
        }

        private BackgroundState(@DrawableRes String str, int i11, int i12) {
            this.background = i12;
        }

        @NotNull
        public static EnumEntries<BackgroundState> getEntries() {
            return $ENTRIES;
        }

        public static BackgroundState valueOf(String str) {
            return (BackgroundState) Enum.valueOf(BackgroundState.class, str);
        }

        public static BackgroundState[] values() {
            return (BackgroundState[]) $VALUES.clone();
        }

        public final int getBackground() {
            return this.background;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/FreshInput$HintState;", "", "<init>", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class HintState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ HintState[] $VALUES;
        public static final HintState EXPANDED = new HintState("EXPANDED", 0);
        public static final HintState COLLAPSED = new HintState("COLLAPSED", 1);

        private static final /* synthetic */ HintState[] $values() {
            return new HintState[]{EXPANDED, COLLAPSED};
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
    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/FreshInput$PasswordToggleState;", "", "drawable", "", "transformationMethod", "Landroid/text/method/TransformationMethod;", "<init>", "(Ljava/lang/String;IILandroid/text/method/TransformationMethod;)V", "getDrawable", "()I", "getTransformationMethod", "()Landroid/text/method/TransformationMethod;", "SHOW", "HIDE", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class PasswordToggleState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PasswordToggleState[] $VALUES;
        private final int drawable;

        @Nullable
        private final TransformationMethod transformationMethod;
        public static final PasswordToggleState SHOW = new PasswordToggleState("SHOW", 0, AbstractC17781e.f52844t, null);
        public static final PasswordToggleState HIDE = new PasswordToggleState("HIDE", 1, AbstractC17781e.f52843s, new PasswordTransformationMethod());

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

    /* renamed from: com.aliexpress.aer.kernel.design.input.FreshInput$a */
    public final class C5605a {

        /* renamed from: a */
        public PasswordToggleState f19205a = PasswordToggleState.HIDE;

        public C5605a() {
        }

        /* renamed from: c */
        public static final void m22589c(C5605a c5605a, View view) {
            for (PasswordToggleState passwordToggleState : PasswordToggleState.getEntries()) {
                if (passwordToggleState != c5605a.f19205a) {
                    c5605a.m22593f(passwordToggleState);
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        /* renamed from: b */
        public final void m22590b() {
            FreshInput.this.binding.f61638b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.kernel.design.input.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FreshInput.C5605a.m22589c(this.f19239a, view);
                }
            });
            FreshInput.this.setInputType(524432);
            m22593f(PasswordToggleState.HIDE);
        }

        /* renamed from: d */
        public final void m22591d(PasswordToggleState passwordToggleState) {
            FreshInput.this.setCustomActionButtonIcon(passwordToggleState.getDrawable());
            m22592e(passwordToggleState.getTransformationMethod());
        }

        /* renamed from: e */
        public final void m22592e(TransformationMethod transformationMethod) {
            int selectionEnd = FreshInput.this.binding.f61640d.getSelectionEnd();
            FreshInput.this.binding.f61640d.setTransformationMethod(transformationMethod);
            FreshInput.this.binding.f61640d.setSelection(selectionEnd);
        }

        /* renamed from: f */
        public final void m22593f(PasswordToggleState passwordToggleState) {
            this.f19205a = passwordToggleState;
            m22591d(passwordToggleState);
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.input.FreshInput$b */
    public /* synthetic */ class C5606b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19207a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f19208b;

        static {
            int[] iArr = new int[HintState.values().length];
            try {
                iArr[HintState.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HintState.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19207a = iArr;
            int[] iArr2 = new int[ActionButtonType.values().length];
            try {
                iArr2[ActionButtonType.INVISIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ActionButtonType.CLEAR_BUFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ActionButtonType.PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ActionButtonType.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f19208b = iArr2;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.input.FreshInput$c */
    public static final class C5607c implements TextWatcher {
        public C5607c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            FreshInput.this.m22586P();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FreshInput(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: I */
    private final void m22575I() {
        setLayoutParams(new ConstraintLayout.C1493b(0, -2));
        TextView captionText = this.binding.f61639c;
        Intrinsics.checkNotNullExpressionValue(captionText, "captionText");
        CharSequence text = this.binding.f61639c.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        captionText.setVisibility(StringsKt.isBlank(text) ? 8 : 0);
        this.binding.f61640d.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.aliexpress.aer.kernel.design.input.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                FreshInput.m22576J(this.f19238a, view, z11);
            }
        });
        AppCompatEditText editText = this.binding.f61640d;
        Intrinsics.checkNotNullExpressionValue(editText, "editText");
        editText.addTextChangedListener(new C5607c());
    }

    /* renamed from: J */
    public static final void m22576J(FreshInput freshInput, View view, boolean z11) {
        freshInput.m22587Q();
        freshInput.setBackgroundState(z11 ? BackgroundState.FOCUS : BackgroundState.DEFAULT);
    }

    /* renamed from: K */
    public static final void m22577K(FreshInput freshInput, View view) {
        freshInput.setText("");
    }

    private final void setActionButtonState(ActionButtonType actionButtonType) {
        if (actionButtonType == this.actionButtonState) {
            return;
        }
        this.actionButtonState = actionButtonType;
        setupActionButton(actionButtonType);
    }

    private final void setBackgroundState(BackgroundState backgroundState) {
        if (backgroundState == this.backgroundState) {
            return;
        }
        this.backgroundState = backgroundState;
        this.binding.f61641e.setBackgroundResource(backgroundState.getBackground());
    }

    private final void setHintState(HintState hintState) {
        if (hintState == this.hintState) {
            return;
        }
        this.hintState = hintState;
        int i11 = C5606b.f19207a[hintState.ordinal()];
        if (i11 == 1) {
            m22579F();
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m22578E();
        }
    }

    private final void setupActionButton(ActionButtonType type) {
        int i11 = C5606b.f19208b[type.ordinal()];
        if (i11 == 1) {
            this.binding.f61638b.setVisibility(8);
            return;
        }
        if (i11 == 2) {
            ImageButton imageButton = this.binding.f61638b;
            m22586P();
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.kernel.design.input.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FreshInput.m22577K(this.f19237a, view);
                }
            });
            imageButton.setImageDrawable(imageButton.getContext().getDrawable(AbstractC17781e.f52821I));
            Intrinsics.checkNotNull(imageButton);
            return;
        }
        if (i11 == 3) {
            this.binding.f61638b.setVisibility(0);
            this.passwordModifier.m22590b();
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.f61638b.setVisibility(0);
        }
    }

    /* renamed from: E */
    public final void m22578E() {
        this.binding.f61642f.setTextSize(15.0f);
        this.originalConstraintSet.m6439d(this.binding.f61641e);
        this.binding.f61641e.setPadding(AbstractC22253e.m70898d(12), AbstractC22253e.m70898d(15), AbstractC22253e.m70898d(12), AbstractC22253e.m70898d(15));
    }

    /* renamed from: F */
    public final void m22579F() {
        this.binding.f61642f.setTextSize(11.0f);
        C1496a c1496a = new C1496a();
        c1496a.m6445j(this.binding.f61641e);
        c1496a.m6443h(this.binding.f61642f.getId(), 4);
        c1496a.m6443h(this.binding.f61640d.getId(), 3);
        c1496a.m6447l(this.binding.f61642f.getId(), 3, 0, 3);
        c1496a.m6447l(this.binding.f61640d.getId(), 3, this.binding.f61642f.getId(), 4);
        c1496a.m6439d(this.binding.f61641e);
        this.binding.f61641e.setPadding(AbstractC22253e.m70898d(12), AbstractC22253e.m70898d(8), AbstractC22253e.m70898d(12), AbstractC22253e.m70898d(8));
    }

    /* renamed from: G */
    public final void m22580G() {
        setBackgroundState(hasFocus() ? BackgroundState.FOCUS : BackgroundState.DEFAULT);
        TextView textView = this.binding.f61639c;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        textView.setText((CharSequence) null);
    }

    /* renamed from: H */
    public final void m22581H(AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] FreshInput = AbstractC17786j.f53073n0;
        Intrinsics.checkNotNullExpressionValue(FreshInput, "FreshInput");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, FreshInput, defStyleAttr, defStyleRes);
        String string = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53081r0);
        if (string != null) {
            m22582L(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53083s0);
        if (string2 != null) {
            setHint(string2);
        }
        String string3 = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53085t0);
        if (string3 != null) {
            setText(string3);
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC17786j.f53075o0, true));
        setInputType(typedArrayObtainStyledAttributes.getInteger(AbstractC17786j.f53091w0, 1));
        setActionButtonState(m22585O(typedArrayObtainStyledAttributes.getInt(AbstractC17786j.f53079q0, 0)));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC17786j.f53077p0);
        if (drawable != null) {
            setCustomActionButtonIcon(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: L */
    public final void m22582L(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setBackgroundState(hasFocus() ? BackgroundState.FOCUS : BackgroundState.DEFAULT);
        TextView textView = this.binding.f61639c;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        textView.setText(text);
        textView.setTextColor(AbstractC1576a.m7002d(textView.getResources(), AbstractC17779c.f52793e, null));
    }

    /* renamed from: M */
    public final void m22583M(int text) {
        String string = getContext().getString(text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        m22584N(string);
    }

    /* renamed from: N */
    public final void m22584N(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        setBackgroundState(BackgroundState.ERROR);
        TextView textView = this.binding.f61639c;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        textView.setText(text);
        textView.setTextColor(AbstractC1576a.m7002d(textView.getResources(), AbstractC17779c.f52795g, null));
    }

    /* renamed from: O */
    public final ActionButtonType m22585O(int i11) {
        return ActionButtonType.getEntries().get(i11);
    }

    /* renamed from: P */
    public final void m22586P() {
        if (this.actionButtonState == ActionButtonType.CLEAR_BUFFER) {
            this.binding.f61638b.setVisibility(StringsKt.isBlank(getText()) ? 8 : 0);
        }
    }

    /* renamed from: Q */
    public final void m22587Q() {
        Editable text;
        CharSequence hint = getHint();
        setHintState(((hint == null || StringsKt.isBlank(hint) || (text = this.binding.f61640d.getText()) == null || text.length() == 0) && !this.binding.f61640d.hasFocus()) ? HintState.COLLAPSED : HintState.EXPANDED);
    }

    @Override // com.aliexpress.aer.kernel.design.input.InterfaceC5621k
    @NotNull
    public android.widget.EditText getEditText() {
        AppCompatEditText editText = this.binding.f61640d;
        Intrinsics.checkNotNullExpressionValue(editText, "editText");
        return editText;
    }

    @Nullable
    public final CharSequence getHint() {
        return this.binding.f61642f.getText();
    }

    @Override // com.aliexpress.aer.kernel.design.input.InterfaceC5621k
    @NotNull
    public Editable getText() {
        Editable text = this.binding.f61640d.getText();
        Intrinsics.checkNotNull(text);
        return text;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        m22587Q();
    }

    public final void setCustomActionButtonIcon(@Nullable Drawable icon) {
        this.binding.f61638b.setImageDrawable(icon);
    }

    public final void setCustomActionButtonOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.actionButtonState == ActionButtonType.CUSTOM) {
            this.binding.f61638b.setOnClickListener(listener);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        setBackgroundState(BackgroundState.DEFAULT);
        AppCompatEditText appCompatEditText = this.binding.f61640d;
        appCompatEditText.setEnabled(enabled);
        appCompatEditText.setTextColor(AbstractC1576a.m7002d(appCompatEditText.getResources(), enabled ? AbstractC17779c.f52792d : AbstractC17779c.f52793e, null));
        int iM7002d = AbstractC1576a.m7002d(getResources(), enabled ? AbstractC17779c.f52794f : AbstractC17779c.f52793e, null);
        this.binding.f61639c.setTextColor(iM7002d);
        this.binding.f61642f.setTextColor(iM7002d);
        super.setEnabled(enabled);
    }

    public final void setHint(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.binding.f61642f.setText(text);
    }

    public final void setInputType(int inputType) {
        this.binding.f61640d.setInputType(inputType);
    }

    @Override // com.aliexpress.aer.kernel.design.input.InterfaceC5621k
    public void setText(@Nullable CharSequence text) {
        this.binding.f61640d.setText(text);
        m22587Q();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FreshInput(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setCustomActionButtonIcon(@DrawableRes int res) {
        setCustomActionButtonIcon(getContext().getDrawable(res));
    }

    public final void setHint(@StringRes int text) {
        String string = getContext().getString(text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setHint(string);
    }

    public /* synthetic */ FreshInput(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    public final void setText(@StringRes int text) {
        setText(getContext().getString(text));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FreshInput(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C20832h c20832hM66702b = C20832h.m66702b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20832hM66702b, "inflate(...)");
        this.binding = c20832hM66702b;
        C1496a c1496a = new C1496a();
        c1496a.m6445j(c20832hM66702b.f61641e);
        this.originalConstraintSet = c1496a;
        this.backgroundState = BackgroundState.DEFAULT;
        this.hintState = HintState.COLLAPSED;
        this.actionButtonState = ActionButtonType.INVISIBLE;
        this.passwordModifier = new C5605a();
        m22581H(attributeSet, i11, i11);
        m22575I();
    }
}
