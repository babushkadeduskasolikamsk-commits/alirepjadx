package com.aliexpress.aer.login.p077ui.tools.p079ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.Editable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditText;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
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
import p315j$.util.Objects;
import p365kj.AbstractC17780d;
import p365kj.AbstractC17781e;
import p517qf.AbstractC20471a;
import p649uj.AbstractC22249a;
import t10.AbstractC21671a;
import tk.AbstractC21884a;
import tk.AbstractC21888e;
import tk.AbstractC21892i;

@Metadata(m57990d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\b\u0004\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0004*\u0002]a\u0018\u00002\u00020\u0001:\u0004WYURB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ!\u0010\"\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010%J\u000f\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J0\u0010.\u001a\u00020\f2!\u0010-\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\f0*¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\u000eJO\u00107\u001a\u00020\f2\u0006\u00102\u001a\u00020\u000628\u0010-\u001a4\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(4\u0012\u0015\u0012\u0013\u0018\u000105¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u001703¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b9\u0010:J)\u0010;\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010<J'\u0010=\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\b>\u0010%J\u000f\u0010?\u001a\u00020'H\u0002¢\u0006\u0004\b?\u0010)J\u0017\u0010@\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b@\u0010\u0014J\u0017\u0010B\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u0017H\u0002¢\u0006\u0004\bB\u0010\u001aJ\u0017\u0010D\u001a\u00020\f2\u0006\u0010C\u001a\u00020'H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\f2\u0006\u0010C\u001a\u00020'H\u0002¢\u0006\u0004\bF\u0010EJ\u0019\u0010G\u001a\u0004\u0018\u00010'2\u0006\u0010C\u001a\u00020'H\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u0004\u0018\u00010'2\u0006\u0010C\u001a\u00020'H\u0002¢\u0006\u0004\bI\u0010HJ\u0019\u0010K\u001a\u0004\u0018\u00010'2\u0006\u0010J\u001a\u00020\u0006H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u00020'H\u0002¢\u0006\u0004\bN\u0010OJ\u0011\u0010P\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\bP\u0010)R\u0014\u0010T\u001a\u00020Q8\u0002X\u0082D¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010A\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010XR\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010VR\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR3\u0010g\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iRR\u0010n\u001a@\u0012\u0004\u0012\u00020\u0006\u00126\u00124\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(4\u0012\u0015\u0012\u0013\u0018\u000105¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0017030k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006o"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditText;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "cellCount", "", "setCellCount", "(I)V", "getCellCount", "()I", "", "text", "setText", "(Ljava/lang/CharSequence;)V", "getText", "()Ljava/lang/CharSequence;", "", "enabled", "setEnabled", "(Z)V", "clickable", "setClickable", "focusable", "setFocusable", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "requestFocus", "(ILandroid/graphics/Rect;)Z", "A", "()V", "q", "Landroid/widget/EditText;", "getFirstEmptyCell", "()Landroid/widget/EditText;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "listener", "setOnTextChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "imeOptions", "setImeOptions", "action", "Lkotlin/Function2;", "view", "Landroid/view/KeyEvent;", "event", "z", "(ILkotlin/jvm/functions/Function2;)V", "w", "(ILandroid/view/KeyEvent;)Z", "p", "(Landroid/util/AttributeSet;II)V", "u", MtopJSBridge.MtopJSParam.f38572V, "r", "setTextInternal", "isError", "setError", "currentCell", "y", "(Landroid/widget/EditText;)V", "x", "o", "(Landroid/widget/EditText;)Landroid/widget/EditText;", "n", "position", "l", "(I)Landroid/widget/EditText;", "edit", "m", "(Landroid/widget/EditText;)I", "getFirstEmptyOrLastCell", "", "a", "Ljava/lang/String;", "tag", "b", "I", "c", "Z", "d", "isChanging", "e", "textColorPrimary", "com/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditText$e", "f", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditText$e;", "errorCellState", "com/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditText$f", "g", "Lcom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditText$f;", "normalCellState", "h", "Lkotlin/jvm/functions/Function1;", "onTextChangeListener", "i", "Ljava/lang/Integer;", "cellImeOptions", "", "j", "Ljava/util/Map;", "onEditorActionListeners", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nValidationCodeEditText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidationCodeEditText.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditText\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,356:1\n280#1,8:357\n280#1,8:365\n280#1,8:373\n280#1,8:381\n280#1,8:389\n280#1,8:397\n280#1,8:406\n280#1,8:414\n280#1,8:422\n1#2:405\n*S KotlinDebug\n*F\n+ 1 ValidationCodeEditText.kt\ncom/aliexpress/aer/login/ui/tools/ui/widget/ValidationCodeEditText\n*L\n130#1:357,8\n143#1:365,8\n152#1:373,8\n159#1:381,8\n166#1:389,8\n184#1:397,8\n238#1:406,8\n247#1:414,8\n266#1:422,8\n*E\n"})
/* loaded from: classes4.dex */
public final class ValidationCodeEditText extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final String tag;

    /* renamed from: b, reason: from kotlin metadata */
    public int cellCount;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isError;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isChanging;

    /* renamed from: e, reason: from kotlin metadata */
    public int textColorPrimary;

    /* renamed from: f, reason: from kotlin metadata */
    public final C7024e errorCellState;

    /* renamed from: g, reason: from kotlin metadata */
    public final C7025f normalCellState;

    /* renamed from: h, reason: from kotlin metadata */
    public Function1 onTextChangeListener;

    /* renamed from: i, reason: from kotlin metadata */
    public Integer cellImeOptions;

    /* renamed from: j, reason: from kotlin metadata */
    public final Map onEditorActionListeners;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditText$a */
    public interface InterfaceC7020a {
        /* renamed from: a */
        int mo26794a();

        /* renamed from: c */
        int mo26795c();
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditText$b */
    public final class ViewOnFocusChangeListenerC7021b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC7021b() {
        }

        /* renamed from: b */
        public static final void m26797b(View view) {
            EditText editText = (EditText) view;
            editText.setSelection(editText.getText().length());
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(final View view, boolean z11) {
            if (!ValidationCodeEditText.this.isChanging && z11 && (view instanceof EditText)) {
                EditText firstEmptyOrLastCell = ValidationCodeEditText.this.getFirstEmptyOrLastCell();
                if (firstEmptyOrLastCell != null) {
                    firstEmptyOrLastCell.requestFocus();
                    AbstractC15400b.m53466b(firstEmptyOrLastCell);
                }
                EditText editText = (EditText) view;
                Editable text = editText.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() > 0) {
                    editText.post(new Runnable() { // from class: hl.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            ValidationCodeEditText.ViewOnFocusChangeListenerC7021b.m26797b(view);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditText$c */
    public final class C7022c extends AbstractC20471a {

        /* renamed from: a */
        public final EditText f22129a;

        /* renamed from: b */
        public boolean f22130b;

        /* renamed from: c */
        public final Regex f22131c;

        /* renamed from: d */
        public final /* synthetic */ ValidationCodeEditText f22132d;

        public C7022c(ValidationCodeEditText validationCodeEditText, EditText edit) {
            Intrinsics.checkNotNullParameter(edit, "edit");
            this.f22132d = validationCodeEditText;
            this.f22129a = edit;
            this.f22131c = new Regex("[^\\d]");
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            Intrinsics.checkNotNullParameter(s11, "s");
            if (this.f22132d.isChanging || this.f22130b || s11.length() == 0) {
                return;
            }
            this.f22130b = true;
            String strReplace = this.f22131c.replace(s11.toString(), "");
            String unused = this.f22132d.tag;
            if (strReplace.length() == 0) {
                s11.clear();
            } else if (strReplace.length() == 1) {
                s11.replace(0, s11.length(), strReplace);
                this.f22132d.isChanging = true;
                EditText editTextM26783n = this.f22132d.m26783n(this.f22129a);
                if (editTextM26783n != null) {
                    editTextM26783n.requestFocus();
                }
                Function1 function1 = this.f22132d.onTextChangeListener;
                if (function1 != null) {
                    function1.invoke(this.f22132d.getText());
                }
                this.f22132d.isChanging = false;
            } else {
                ValidationCodeEditText validationCodeEditText = this.f22132d;
                validationCodeEditText.setText(this.f22131c.replace(validationCodeEditText.getText(), ""));
            }
            this.f22130b = false;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditText$d */
    public final class ViewOnKeyListenerC7023d implements View.OnKeyListener {
        public ViewOnKeyListenerC7023d() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (ValidationCodeEditText.this.isChanging || i11 != 67 || event.getAction() != 0 || !(view instanceof EditText)) {
                return false;
            }
            EditText editText = (EditText) view;
            Editable text = editText.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                ValidationCodeEditText.this.m26792y(editText);
                return true;
            }
            ValidationCodeEditText.this.m26791x(editText);
            return true;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditText$e */
    public static final class C7024e implements InterfaceC7020a {

        /* renamed from: a */
        public final int f22134a = AbstractC17781e.f52834j;

        /* renamed from: b */
        public final int f22135b;

        public C7024e(ValidationCodeEditText validationCodeEditText) {
            this.f22135b = validationCodeEditText.textColorPrimary;
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditText.InterfaceC7020a
        /* renamed from: a */
        public int mo26794a() {
            return this.f22135b;
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditText.InterfaceC7020a
        /* renamed from: c */
        public int mo26795c() {
            return this.f22134a;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.widget.ValidationCodeEditText$f */
    public static final class C7025f implements InterfaceC7020a {

        /* renamed from: a */
        public final int f22136a = AbstractC17781e.f52835k;

        /* renamed from: b */
        public final int f22137b;

        public C7025f(ValidationCodeEditText validationCodeEditText) {
            this.f22137b = validationCodeEditText.textColorPrimary;
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditText.InterfaceC7020a
        /* renamed from: a */
        public int mo26794a() {
            return this.f22137b;
        }

        @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditText.InterfaceC7020a
        /* renamed from: c */
        public int mo26795c() {
            return this.f22136a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidationCodeEditText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EditText getFirstEmptyOrLastCell() {
        EditText firstEmptyCell = getFirstEmptyCell();
        if (firstEmptyCell != null) {
            return firstEmptyCell;
        }
        View childAt = getChildAt(getChildCount() - 1);
        if (childAt instanceof EditText) {
            return (EditText) childAt;
        }
        return null;
    }

    /* renamed from: s */
    public static final boolean m26778s(ValidationCodeEditText validationCodeEditText, TextView textView, int i11, KeyEvent keyEvent) {
        return validationCodeEditText.m26790w(i11, keyEvent);
    }

    private final void setError(boolean isError) {
        if (this.isError == isError) {
            return;
        }
        this.isError = isError;
        InterfaceC7020a interfaceC7020a = isError ? this.errorCellState : this.normalCellState;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null) {
                editText.setBackgroundResource(interfaceC7020a.mo26795c());
                editText.setTextColor(interfaceC7020a.mo26794a());
            }
        }
    }

    private final void setTextInternal(CharSequence text) {
        this.isChanging = true;
        Objects.toString(text);
        int childCount = getChildCount();
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null) {
                if (i11 < text.length()) {
                    editText.setText(String.valueOf(text.charAt(i11)));
                } else {
                    editText.setText("");
                }
                i11++;
            }
        }
        Function1 function1 = this.onTextChangeListener;
        if (function1 != null) {
            function1.invoke(text);
        }
        this.isChanging = false;
    }

    /* renamed from: t */
    public static final void m26779t(ValidationCodeEditText validationCodeEditText, View view) {
        validationCodeEditText.performClick();
    }

    /* renamed from: A */
    public final void m26780A() {
        setError(true);
    }

    public final int getCellCount() {
        return this.cellCount;
    }

    @Nullable
    public final EditText getFirstEmptyCell() {
        Editable text;
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            if (i11 >= childCount) {
                return null;
            }
            View childAt = getChildAt(i11);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null && (text = editText.getText()) != null && text.length() == 0) {
                return editText;
            }
            i11++;
        }
    }

    @NotNull
    public final CharSequence getText() {
        StringBuilder sb2 = new StringBuilder();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null) {
                CharSequence text = editText.getText();
                if (text == null) {
                    text = "";
                }
                sb2.append(text);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: l */
    public final EditText m26781l(int position) {
        if (position >= 0 && position < this.cellCount) {
            View childAt = getChildAt(position);
            if (childAt instanceof EditText) {
                return (EditText) childAt;
            }
        }
        return null;
    }

    /* renamed from: m */
    public final int m26782m(EditText edit) {
        int childCount = getChildCount();
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null) {
                if (Intrinsics.areEqual(edit, editText)) {
                    return i11;
                }
                i11++;
            }
        }
        return -1;
    }

    /* renamed from: n */
    public final EditText m26783n(EditText currentCell) {
        return m26781l(m26782m(currentCell) + 1);
    }

    /* renamed from: o */
    public final EditText m26784o(EditText currentCell) {
        return m26781l(m26782m(currentCell) - 1);
    }

    /* renamed from: p */
    public final void m26785p(AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        if (attrs != null) {
            m26788u(attrs, defStyleAttr, defStyleRes);
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.textColorPrimary = AbstractC22249a.m70890b(context, AbstractC21884a.f65066a, null, false, 6, null);
    }

    /* renamed from: q */
    public final void m26786q() {
        setError(false);
    }

    /* renamed from: r */
    public final EditText m26787r() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC21888e.f65145p, (ViewGroup) this, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.EditText");
        EditText editText = (EditText) viewInflate;
        editText.setFocusableInTouchMode(true);
        editText.addTextChangedListener(new C7022c(this, editText));
        editText.setOnKeyListener(new ViewOnKeyListenerC7023d());
        editText.setOnFocusChangeListener(new ViewOnFocusChangeListenerC7021b());
        Integer num = this.cellImeOptions;
        editText.setImeOptions(num != null ? num.intValue() : editText.getImeOptions());
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hl.j
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return ValidationCodeEditText.m26778s(this.f44868a, textView, i11, keyEvent);
            }
        });
        editText.setOnClickListener(new View.OnClickListener() { // from class: hl.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ValidationCodeEditText.m26779t(this.f44869a, view);
            }
        });
        return editText;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        EditText firstEmptyOrLastCell = getFirstEmptyOrLastCell();
        return firstEmptyOrLastCell != null ? firstEmptyOrLastCell.requestFocus(direction, previouslyFocusedRect) : super.requestFocus(direction, previouslyFocusedRect);
    }

    public final void setCellCount(int cellCount) {
        if (this.cellCount == cellCount || cellCount < 0) {
            return;
        }
        this.cellCount = cellCount;
        removeAllViews();
        int i11 = 1;
        if (1 > cellCount) {
            return;
        }
        while (true) {
            EditText editTextM26787r = m26787r();
            ViewGroup.LayoutParams layoutParams = editTextM26787r.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (i11 != cellCount) {
                marginLayoutParams.setMarginEnd(getContext().getResources().getDimensionPixelOffset(AbstractC17780d.f52810k));
            }
            addView(editTextM26787r);
            if (i11 == cellCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        super.setClickable(clickable);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null) {
                editText.setClickable(clickable);
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null) {
                editText.setEnabled(enabled);
            }
        }
    }

    @Override // android.view.View
    public void setFocusable(boolean focusable) {
        super.setFocusable(focusable);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null) {
                editText.setFocusable(focusable);
            }
        }
    }

    public final void setImeOptions(int imeOptions) {
        this.cellImeOptions = Integer.valueOf(imeOptions);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            EditText editText = childAt instanceof EditText ? (EditText) childAt : null;
            if (editText != null) {
                editText.setImeOptions(imeOptions);
            }
        }
    }

    public final void setOnTextChangeListener(@NotNull Function1<? super CharSequence, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTextChangeListener = listener;
    }

    public final void setText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setTextInternal(text);
        this.isChanging = true;
        EditText firstEmptyOrLastCell = getFirstEmptyOrLastCell();
        if (firstEmptyOrLastCell != null) {
            firstEmptyOrLastCell.requestFocus();
            firstEmptyOrLastCell.setSelection(firstEmptyOrLastCell.getText().length());
        }
        this.isChanging = false;
    }

    /* renamed from: u */
    public final void m26788u(AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, AbstractC21892i.f65203a, defStyleAttr, defStyleRes);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            setCellCount(typedArrayObtainStyledAttributes.getInteger(AbstractC21892i.f65204b, 6));
            this.textColorPrimary = typedArrayObtainStyledAttributes.getColor(AbstractC21892i.f65205c, this.textColorPrimary);
        } catch (Throwable th2) {
            try {
                Log.e("ValidationCodeEditText", "Error appears on parse attrs", th2);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* renamed from: v */
    public final void m26789v() {
        setOrientation(0);
    }

    /* renamed from: w */
    public final boolean m26790w(int action, KeyEvent event) {
        Function2 function2 = (Function2) this.onEditorActionListeners.get(Integer.valueOf(action));
        if (function2 != null) {
            return ((Boolean) function2.invoke(this, event)).booleanValue();
        }
        return false;
    }

    /* renamed from: x */
    public final void m26791x(EditText currentCell) {
        Editable text;
        this.isChanging = true;
        currentCell.setText("");
        EditText editTextM26783n = m26783n(currentCell);
        if (editTextM26783n == null || (text = editTextM26783n.getText()) == null || text.length() == 0) {
            Function1 function1 = this.onTextChangeListener;
            if (function1 != null) {
                function1.invoke(getText());
            }
        } else {
            setTextInternal(getText());
            EditText editTextM26784o = m26784o(currentCell);
            if (editTextM26784o != null) {
                editTextM26784o.requestFocus();
            }
        }
        this.isChanging = false;
    }

    /* renamed from: y */
    public final void m26792y(EditText currentCell) {
        CharSequence text;
        this.isChanging = true;
        int iM26782m = m26782m(currentCell) - 1;
        if (iM26782m >= 0) {
            CharSequence text2 = getText();
            if (text2.length() <= iM26782m) {
                text2 = null;
            }
            if (text2 == null || (text = StringsKt.removeRange(text2, iM26782m, iM26782m)) == null) {
                text = getText();
            }
            setTextInternal(text);
            EditText editTextM26781l = m26781l(iM26782m);
            if (editTextM26781l != null) {
                editTextM26781l.setText("");
                editTextM26781l.requestFocus();
            }
        }
        this.isChanging = false;
    }

    /* renamed from: z */
    public final void m26793z(int action, Function2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onEditorActionListeners.put(Integer.valueOf(action), listener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidationCodeEditText(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ValidationCodeEditText(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidationCodeEditText(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tag = "ValidationCode";
        this.textColorPrimary = AbstractC21671a.m69419d(this, AbstractC21884a.f65066a);
        this.errorCellState = new C7024e(this);
        this.normalCellState = new C7025f(this);
        this.onEditorActionListeners = new LinkedHashMap();
        m26789v();
        m26785p(attributeSet, i11, i12);
    }
}
