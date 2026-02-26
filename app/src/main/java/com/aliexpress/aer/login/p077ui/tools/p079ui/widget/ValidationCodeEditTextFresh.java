package com.aliexpress.aer.login.p077ui.tools.p079ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p299ii.AbstractC15400b;
import p365kj.AbstractC17785i;
import p404m0.AbstractC19008a;
import p517qf.AbstractC20471a;
import p649uj.AbstractC22253e;
import p678vk.C22532n;
import tk.AbstractC21886c;
import tk.AbstractC21891h;
import tk.AbstractC21892i;

@Metadata(m57990d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0005xyz{|B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010\u001fJ!\u0010'\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\r¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J'\u00101\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u0010\u0018J\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u000203H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\r2\u0006\u00107\u001a\u000203H\u0002¢\u0006\u0004\b:\u00109J\u0019\u0010;\u001a\u0004\u0018\u0001032\u0006\u00107\u001a\u000203H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u0004\u0018\u0001032\u0006\u00107\u001a\u000203H\u0002¢\u0006\u0004\b=\u0010<J\u0019\u0010?\u001a\u0004\u0018\u0001032\u0006\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u000203H\u0002¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\bD\u00105J\u0011\u0010E\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\bE\u00105J)\u0010K\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u00062\b\u0010J\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LJ\u001d\u0010N\u001a\u00020\r*\u0002032\b\b\u0001\u0010M\u001a\u00020\u0006H\u0003¢\u0006\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u0002030R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010c\u001a\u00020]2\u0006\u0010^\u001a\u00020]8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hRR\u0010p\u001a@\u0012\u0004\u0012\u00020\u0006\u00126\u00124\u0012\u0013\u0012\u00110\u0000¢\u0006\f\bl\u0012\b\bm\u0012\u0004\b\b(G\u0012\u0015\u0012\u0013\u0018\u00010I¢\u0006\f\bl\u0012\b\bm\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020\u001c0k0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010WR\u0014\u0010u\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0014\u0010w\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u0011¨\u0006}"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "getCellCount", "()I", "cellCount", "setCellCount", "(I)V", "", "text", "setText", "(Ljava/lang/CharSequence;)V", "", "getText", "()Ljava/lang/String;", "", "enabled", "setEnabled", "(Z)V", "clickable", "setClickable", "focusable", "setFocusable", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "requestFocus", "(ILandroid/graphics/Rect;)Z", "a0", "(Ljava/lang/String;)V", "T", "()V", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh$b;", "listener", "setOnTextChangeListener", "(Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh$b;)V", "U", "(Landroid/util/AttributeSet;II)V", "Landroid/widget/EditText;", "L", "()Landroid/widget/EditText;", "setTextInternal", "currentCell", "Y", "(Landroid/widget/EditText;)V", "X", "R", "(Landroid/widget/EditText;)Landroid/widget/EditText;", "Q", "position", "O", "(I)Landroid/widget/EditText;", "edit", "P", "(Landroid/widget/EditText;)I", "getFirstEmptyCell", "getFirstEmptyOrLastCell", "Landroid/widget/TextView;", "view", "action", "Landroid/view/KeyEvent;", "event", "W", "(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z", "cursorDrawableRes", "Z", "(Landroid/widget/EditText;I)V", "x", "isChanging", "", "y", "Ljava/util/List;", "cells", "z", "I", "cellsCount", "Lvk/n;", "A", "Lvk/n;", "binding", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh$e;", "value", "B", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh$e;", "setState", "(Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh$e;)V", "state", "C", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh$b;", "onTextChangeListener", "D", "Ljava/lang/Integer;", "cellImeOptions", "", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "E", "Ljava/util/Map;", "onEditorActionListeners", "F", "cellSize", "V", "()Z", "isFilled", "getCellTextSize", "cellTextSize", "e", "c", "d", "a", "b", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nValidationCodeEditTextFresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidationCodeEditTextFresh.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,382:1\n262#2,2:383\n177#2,2:393\n1869#3,2:385\n1869#3,2:387\n1563#3:389\n1634#3,3:390\n1878#3,3:395\n1869#3,2:398\n1869#3,2:400\n1869#3,2:402\n1878#3,3:405\n1869#3,2:408\n1#4:404\n*S KotlinDebug\n*F\n+ 1 ValidationCodeEditTextFresh.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditTextFresh\n*L\n68#1:383,2\n144#1:393,2\n71#1:385,2\n123#1:387,2\n133#1:389\n133#1:390,3\n170#1:395,3\n185#1:398,2\n192#1:400,2\n199#1:402,2\n264#1:405,3\n273#1:408,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ValidationCodeEditTextFresh extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public final C22532n binding;

    /* renamed from: B, reason: from kotlin metadata */
    public AbstractC7030e state;

    /* renamed from: C, reason: from kotlin metadata */
    public InterfaceC7027b onTextChangeListener;

    /* renamed from: D, reason: from kotlin metadata */
    public Integer cellImeOptions;

    /* renamed from: E, reason: from kotlin metadata */
    public final Map onEditorActionListeners;

    /* renamed from: F, reason: from kotlin metadata */
    public int cellSize;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isChanging;

    /* renamed from: y, reason: from kotlin metadata */
    public final List cells;

    /* renamed from: z, reason: from kotlin metadata */
    public int cellsCount;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditTextFresh$a */
    public final class ViewOnFocusChangeListenerC7026a implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC7026a() {
        }

        /* renamed from: b */
        public static final void m26826b(View view) {
            EditText editText = (EditText) view;
            editText.setSelection(editText.getText().length());
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(final View view, boolean z11) {
            if (!ValidationCodeEditTextFresh.this.isChanging && z11 && (view instanceof EditText)) {
                EditText firstEmptyOrLastCell = ValidationCodeEditTextFresh.this.getFirstEmptyOrLastCell();
                if (firstEmptyOrLastCell != null) {
                    firstEmptyOrLastCell.requestFocus();
                    AbstractC15400b.m53466b(firstEmptyOrLastCell);
                }
                EditText editText = (EditText) view;
                Editable text = editText.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() > 0) {
                    editText.post(new Runnable() { // from class: hl.p
                        @Override // java.lang.Runnable
                        public final void run() {
                            ValidationCodeEditTextFresh.ViewOnFocusChangeListenerC7026a.m26826b(view);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditTextFresh$b */
    public interface InterfaceC7027b {
        /* renamed from: a */
        void mo24919a(String str, boolean z11);
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditTextFresh$c */
    public final class C7028c extends AbstractC20471a {

        /* renamed from: a */
        public final EditText f22148a;

        /* renamed from: b */
        public boolean f22149b;

        /* renamed from: c */
        public final Regex f22150c;

        /* renamed from: d */
        public final /* synthetic */ ValidationCodeEditTextFresh f22151d;

        public C7028c(ValidationCodeEditTextFresh validationCodeEditTextFresh, EditText edit) {
            Intrinsics.checkNotNullParameter(edit, "edit");
            this.f22151d = validationCodeEditTextFresh;
            this.f22148a = edit;
            this.f22150c = new Regex("[^\\d]");
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            Intrinsics.checkNotNullParameter(s11, "s");
            if (this.f22151d.isChanging || this.f22149b || s11.length() == 0) {
                return;
            }
            this.f22149b = true;
            String strReplace = this.f22150c.replace(s11.toString(), "");
            if (strReplace.length() == 0) {
                s11.clear();
            } else if (strReplace.length() == 1) {
                s11.replace(0, s11.length(), strReplace);
                this.f22151d.isChanging = true;
                EditText editTextM26817Q = this.f22151d.m26817Q(this.f22148a);
                if (editTextM26817Q != null) {
                    editTextM26817Q.requestFocus();
                }
                InterfaceC7027b interfaceC7027b = this.f22151d.onTextChangeListener;
                if (interfaceC7027b != null) {
                    interfaceC7027b.mo24919a(this.f22151d.getText().toString(), this.f22151d.m26820V());
                }
                this.f22151d.isChanging = false;
            } else {
                ValidationCodeEditTextFresh validationCodeEditTextFresh = this.f22151d;
                validationCodeEditTextFresh.setText(this.f22150c.replace(validationCodeEditTextFresh.getText(), ""));
                InterfaceC7027b interfaceC7027b2 = this.f22151d.onTextChangeListener;
                if (interfaceC7027b2 != null) {
                    interfaceC7027b2.mo24919a(this.f22151d.getText().toString(), this.f22151d.m26820V());
                }
            }
            this.f22149b = false;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditTextFresh$d */
    public final class ViewOnKeyListenerC7029d implements View.OnKeyListener {
        public ViewOnKeyListenerC7029d() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (ValidationCodeEditTextFresh.this.isChanging || i11 != 67 || event.getAction() != 0 || !(view instanceof EditText)) {
                return false;
            }
            EditText editText = (EditText) view;
            Editable text = editText.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                ValidationCodeEditTextFresh.this.m26822Y(editText);
                return true;
            }
            ValidationCodeEditTextFresh.this.m26821X(editText);
            return true;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditTextFresh$e */
    public static abstract class AbstractC7030e {

        /* renamed from: a */
        public final int f22153a;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditTextFresh$e$a */
        public static final class a extends AbstractC7030e {

            /* renamed from: b */
            public static final a f22154b = new a();

            public a() {
                super(AbstractC21886c.f65072e, null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return 1276625982;
            }

            public String toString() {
                return "Default";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditTextFresh$e$b */
        public static final class b extends AbstractC7030e {

            /* renamed from: b */
            public final String f22155b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String text) {
                super(AbstractC21886c.f65071d, null);
                Intrinsics.checkNotNullParameter(text, "text");
                this.f22155b = text;
            }

            /* renamed from: b */
            public final String m26828b() {
                return this.f22155b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f22155b, ((b) obj).f22155b);
            }

            public int hashCode() {
                return this.f22155b.hashCode();
            }

            public String toString() {
                return "Error(text=" + this.f22155b + ")";
            }
        }

        public /* synthetic */ AbstractC7030e(int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11);
        }

        /* renamed from: a */
        public final int m26827a() {
            return this.f22153a;
        }

        public AbstractC7030e(int i11) {
            this.f22153a = i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidationCodeEditTextFresh(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: M */
    public static final boolean m26809M(ValidationCodeEditTextFresh validationCodeEditTextFresh, TextView textView, int i11, KeyEvent keyEvent) {
        Intrinsics.checkNotNull(textView);
        return validationCodeEditTextFresh.m26813W(textView, i11, keyEvent);
    }

    /* renamed from: N */
    public static final void m26810N(ValidationCodeEditTextFresh validationCodeEditTextFresh, View view) {
        validationCodeEditTextFresh.performClick();
    }

    /* renamed from: S */
    public static final CharSequence m26811S(EditText it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Editable text = it.getText();
        return text != null ? text : "";
    }

    /* renamed from: U */
    private final void m26812U(AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, AbstractC21892i.f65203a, defStyleAttr, defStyleRes);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.cellsCount = typedArrayObtainStyledAttributes.getInteger(AbstractC21892i.f65204b, 6);
        } catch (Throwable th2) {
            try {
                Log.e("ValidationCodeFresh", "Error appears on parse attrs", th2);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* renamed from: W */
    private final boolean m26813W(TextView view, int action, KeyEvent event) {
        Function2 function2 = (Function2) this.onEditorActionListeners.get(Integer.valueOf(action));
        if (function2 != null) {
            return ((Boolean) function2.invoke(this, event)).booleanValue();
        }
        return false;
    }

    private final int getCellTextSize() {
        return (this.cellSize * 21) / 48;
    }

    private final EditText getFirstEmptyCell() {
        for (EditText editText : this.cells) {
            Editable text = editText.getText();
            if (text != null && text.length() == 0) {
                return editText;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EditText getFirstEmptyOrLastCell() {
        try {
            EditText firstEmptyCell = getFirstEmptyCell();
            return firstEmptyCell == null ? (EditText) CollectionsKt.last(this.cells) : firstEmptyCell;
        } catch (NoSuchElementException e11) {
            Log.e("ValidationCodeFresh", "getFirstEmptyOrLastCell NoSuchElementException", e11);
            return null;
        }
    }

    private final void setState(AbstractC7030e abstractC7030e) {
        String strM26828b;
        if (Intrinsics.areEqual(this.state, abstractC7030e)) {
            return;
        }
        TextView textView = this.binding.f67006d;
        boolean z11 = abstractC7030e instanceof AbstractC7030e.b;
        AbstractC7030e.b bVar = z11 ? (AbstractC7030e.b) abstractC7030e : null;
        if (bVar == null || (strM26828b = bVar.m26828b()) == null) {
            strM26828b = "";
        }
        textView.setText(strM26828b);
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(z11 ? 0 : 8);
        Iterator it = this.cells.iterator();
        while (it.hasNext()) {
            ((EditText) it.next()).setBackgroundResource(abstractC7030e.m26827a());
        }
        this.state = abstractC7030e;
    }

    private final void setTextInternal(CharSequence text) {
        this.isChanging = true;
        int i11 = 0;
        for (Object obj : this.cells) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EditText editText = (EditText) obj;
            if (i11 < text.length()) {
                editText.setText(String.valueOf(text.charAt(i11)));
            } else {
                editText.setText("");
            }
            i11 = i12;
        }
        InterfaceC7027b interfaceC7027b = this.onTextChangeListener;
        if (interfaceC7027b != null) {
            interfaceC7027b.mo24919a(text.toString(), m26820V());
        }
        this.isChanging = false;
    }

    /* renamed from: L */
    public final EditText m26814L() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        EditText editText = new EditText(new ContextThemeWrapper(getContext(), AbstractC21891h.f65202a));
        editText.setId(View.generateViewId());
        int i11 = this.cellSize;
        Context context = editText.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iM70899e = AbstractC22253e.m70899e(i11, context);
        int i12 = this.cellSize;
        Context context2 = editText.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        editText.setLayoutParams(new ViewGroup.LayoutParams(iM70899e, AbstractC22253e.m70899e(i12, context2)));
        editText.setGravity(17);
        editText.setInputType(8194);
        editText.setMaxLines(1);
        editText.setTextAppearance(editText.getContext(), AbstractC17785i.f53006g);
        editText.setTextSize(getCellTextSize());
        editText.setPadding(0, 0, 0, 0);
        editText.setBackground(AbstractC19008a.m60966b(editText.getContext(), AbstractC21886c.f65072e));
        editText.setFocusableInTouchMode(true);
        m26823Z(editText, AbstractC21886c.f65070c);
        editText.addTextChangedListener(new C7028c(this, editText));
        editText.setOnKeyListener(new ViewOnKeyListenerC7029d());
        editText.setOnFocusChangeListener(new ViewOnFocusChangeListenerC7026a());
        Integer num = this.cellImeOptions;
        editText.setImeOptions(num != null ? num.intValue() : editText.getImeOptions());
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hl.n
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i13, KeyEvent keyEvent) {
                return ValidationCodeEditTextFresh.m26809M(this.f44871a, textView, i13, keyEvent);
            }
        });
        editText.setOnClickListener(new View.OnClickListener() { // from class: hl.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ValidationCodeEditTextFresh.m26810N(this.f44872a, view);
            }
        });
        return editText;
    }

    /* renamed from: O */
    public final EditText m26815O(int position) {
        if (position < 0 || position >= this.cells.size()) {
            return null;
        }
        return (EditText) this.cells.get(position);
    }

    /* renamed from: P */
    public final int m26816P(EditText edit) {
        int i11 = 0;
        for (Object obj : this.cells) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(edit, (EditText) obj)) {
                return i11;
            }
            i11 = i12;
        }
        return -1;
    }

    /* renamed from: Q */
    public final EditText m26817Q(EditText currentCell) {
        return m26815O(m26816P(currentCell) + 1);
    }

    /* renamed from: R */
    public final EditText m26818R(EditText currentCell) {
        return m26815O(m26816P(currentCell) - 1);
    }

    /* renamed from: T */
    public final void m26819T() {
        setState(AbstractC7030e.a.f22154b);
    }

    /* renamed from: V */
    public final boolean m26820V() {
        return getText().length() == this.cells.size();
    }

    /* renamed from: X */
    public final void m26821X(EditText currentCell) {
        Editable text;
        this.isChanging = true;
        currentCell.setText("");
        EditText editTextM26817Q = m26817Q(currentCell);
        if (editTextM26817Q == null || (text = editTextM26817Q.getText()) == null || text.length() == 0) {
            InterfaceC7027b interfaceC7027b = this.onTextChangeListener;
            if (interfaceC7027b != null) {
                interfaceC7027b.mo24919a(getText().toString(), false);
            }
        } else {
            setTextInternal(getText());
            EditText editTextM26818R = m26818R(currentCell);
            if (editTextM26818R != null) {
                editTextM26818R.requestFocus();
            }
        }
        this.isChanging = false;
    }

    /* renamed from: Y */
    public final void m26822Y(EditText currentCell) {
        String text;
        this.isChanging = true;
        int iM26816P = m26816P(currentCell);
        int i11 = iM26816P - 1;
        if (i11 >= 0) {
            String text2 = getText();
            if (text2.length() <= i11) {
                text2 = null;
            }
            if (text2 == null || (text = StringsKt.removeRange((CharSequence) text2, i11, iM26816P).toString()) == null) {
                text = getText();
            }
            setTextInternal(text);
            EditText editTextM26815O = m26815O(i11);
            if (editTextM26815O != null) {
                editTextM26815O.setText("");
                editTextM26815O.requestFocus();
            }
        }
        this.isChanging = false;
    }

    /* renamed from: Z */
    public final void m26823Z(EditText editText, int i11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 29) {
            editText.setTextCursorDrawable(i11);
            return;
        }
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(editText, Integer.valueOf(i11));
            Unit unit = Unit.INSTANCE;
        } catch (Exception e11) {
            Log.e("ValidationCodeFresh", "setupCursorDrawable ReflectionException", e11);
        }
    }

    /* renamed from: a0 */
    public final void m26824a0(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setState(new AbstractC7030e.b(text));
    }

    public final int getCellCount() {
        return this.cells.size();
    }

    @NotNull
    public final String getText() {
        return CollectionsKt.joinToString$default(this.cells, "", null, null, 0, null, new Function1() { // from class: hl.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ValidationCodeEditTextFresh.m26811S((EditText) obj);
            }
        }, 30, null);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int i11 = (this.cellsCount + 1) * 8;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iM70899e = size - AbstractC22253e.m70899e(i11, context);
        int i12 = this.cellsCount;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.cellSize = Math.min(48, iM70899e / AbstractC22253e.m70899e(i12, context2));
        setCellCount(this.cellsCount);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        EditText firstEmptyOrLastCell = getFirstEmptyOrLastCell();
        return firstEmptyOrLastCell != null ? firstEmptyOrLastCell.requestFocus(direction, previouslyFocusedRect) : super.requestFocus(direction, previouslyFocusedRect);
    }

    public final void setCellCount(int cellCount) {
        if (this.cells.size() == cellCount || cellCount < 0) {
            return;
        }
        this.cellsCount = cellCount;
        List list = this.cells;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.binding.f67004b.removeView((EditText) it.next());
        }
        list.clear();
        int i11 = 1;
        if (1 <= cellCount) {
            while (true) {
                EditText editTextM26814L = m26814L();
                this.cells.add(editTextM26814L);
                this.binding.f67004b.addView(editTextM26814L);
                if (i11 == cellCount) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        ((EditText) this.cells.get(0)).requestFocus();
        Flow flow = this.binding.f67005c;
        List list2 = this.cells;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((EditText) it2.next()).getId()));
        }
        flow.setReferencedIds(CollectionsKt.toIntArray(arrayList));
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        super.setClickable(clickable);
        Iterator it = this.cells.iterator();
        while (it.hasNext()) {
            ((EditText) it.next()).setClickable(clickable);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        Iterator it = this.cells.iterator();
        while (it.hasNext()) {
            ((EditText) it.next()).setEnabled(enabled);
        }
    }

    @Override // android.view.View
    public void setFocusable(boolean focusable) {
        super.setFocusable(focusable);
        Iterator it = this.cells.iterator();
        while (it.hasNext()) {
            ((EditText) it.next()).setFocusable(focusable);
        }
    }

    public final void setOnTextChangeListener(@NotNull InterfaceC7027b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTextChangeListener = listener;
    }

    public final void setText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setTextInternal(text);
        this.isChanging = true;
        EditText firstEmptyCell = getFirstEmptyCell();
        if (firstEmptyCell != null) {
            firstEmptyCell.requestFocus();
            firstEmptyCell.setSelection(firstEmptyCell.getText().length());
        }
        this.isChanging = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidationCodeEditTextFresh(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ValidationCodeEditTextFresh(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidationCodeEditTextFresh(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cells = new ArrayList();
        this.cellsCount = 6;
        C22532n c22532nM71864b = C22532n.m71864b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c22532nM71864b, "inflate(...)");
        this.binding = c22532nM71864b;
        this.state = AbstractC7030e.a.f22154b;
        this.onEditorActionListeners = new LinkedHashMap();
        this.cellSize = 48;
        if (attributeSet != null) {
            m26812U(attributeSet, i11, i12);
        }
    }
}
