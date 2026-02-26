package com.fusion.engine.atom.textField;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import ax.InterfaceC3104a;
import com.alibaba.wireless.security.SecExceptionCode;
import com.fusion.C8775g;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8662f;
import com.fusion.engine.utils.AbstractC8674r;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextFieldNode;
import com.fusion.nodes.standard.TextNode;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p310iw.C16876d;
import p310iw.InterfaceC16873a;
import rw.InterfaceC21309a;
import uy.C22302f;

/* loaded from: classes.dex */
public final class TextField extends ViewRendering implements InterfaceC3104a {

    /* renamed from: d */
    public static final TextField f26760d = new TextField();

    /* renamed from: com.fusion.engine.atom.textField.TextField$a */
    /* loaded from: classes4.dex */
    public static final class C8624a extends AppCompatEditText implements InterfaceC21309a {

        /* renamed from: g */
        public boolean f26761g;

        /* renamed from: h */
        public boolean f26762h;

        /* renamed from: i */
        public boolean f26763i;

        /* renamed from: j */
        public CharSequence f26764j;

        /* renamed from: k */
        public int f26765k;

        /* renamed from: l */
        public int f26766l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8624a(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.f26765k = Integer.MAX_VALUE;
            this.f26766l = Integer.MAX_VALUE;
        }

        /* renamed from: e */
        public final boolean m32728e() {
            return this.f26761g;
        }

        /* renamed from: f */
        public final boolean m32729f() {
            return this.f26762h;
        }

        public final boolean getHasFusionMutatedText$fusion_engine_release() {
            return this.f26763i;
        }

        public int getMaximumHeight() {
            return this.f26766l;
        }

        public int getMaximumWidth() {
            return this.f26765k;
        }

        @Nullable
        public final CharSequence getSavedText$fusion_engine_release() {
            return this.f26764j;
        }

        @Override // android.widget.TextView, android.view.View
        public void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            boolean z11 = false;
            boolean z12 = measuredWidth > getMaximumWidth() && mode != 1073741824;
            if (measuredHeight > getMaximumHeight() && mode2 != 1073741824) {
                z11 = true;
            }
            if (z12) {
                measuredWidth = getMaximumWidth();
            }
            if (z11) {
                measuredHeight = getMaximumHeight();
            }
            setMeasuredDimension(measuredWidth, measuredHeight);
        }

        public final void setHasFusionMutatedText$fusion_engine_release(boolean z11) {
            this.f26763i = z11;
        }

        @Override // rw.InterfaceC21309a
        public void setMaximumHeight(int i11) {
            if (i11 == this.f26766l) {
                return;
            }
            this.f26766l = i11;
            requestLayout();
        }

        @Override // rw.InterfaceC21309a
        public void setMaximumWidth(int i11) {
            if (i11 == this.f26765k) {
                return;
            }
            this.f26765k = i11;
            requestLayout();
        }

        public final void setSavedText$fusion_engine_release(@Nullable CharSequence charSequence) {
            this.f26764j = charSequence;
        }

        @Override // android.widget.EditText, android.widget.TextView
        public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
            if (this.f26761g) {
                this.f26763i = true;
            }
            Editable text = getText();
            if (TextUtils.equals(charSequence, text != null ? new SpannableStringBuilder(text) : null)) {
                return;
            }
            if (getText() == null) {
                if (charSequence == null) {
                    charSequence = "";
                }
                super.setText(charSequence, bufferType);
                return;
            }
            Editable text2 = getText();
            if (text2 != null) {
                Editable text3 = getText();
                int length = text3 != null ? text3.length() : 0;
                if (charSequence == null) {
                    charSequence = "";
                }
                text2.replace(0, length, charSequence);
            }
        }

        public final void setTextUpdatedByFusion$fusion_engine_release(boolean z11) {
            this.f26761g = z11;
        }

        public final void setTextUpdatedByNode$fusion_engine_release(boolean z11) {
            this.f26762h = z11;
        }
    }

    /* renamed from: com.fusion.engine.atom.textField.TextField$b */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C8625b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26767a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f26768b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f26769c;

        static {
            int[] iArr = new int[TextFieldNode.KeyboardOptions.ImeAction.values().length];
            try {
                iArr[TextFieldNode.KeyboardOptions.ImeAction.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextFieldNode.KeyboardOptions.ImeAction.None.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextFieldNode.KeyboardOptions.ImeAction.f27412Go.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextFieldNode.KeyboardOptions.ImeAction.Next.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TextFieldNode.KeyboardOptions.ImeAction.Previous.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TextFieldNode.KeyboardOptions.ImeAction.Search.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TextFieldNode.KeyboardOptions.ImeAction.Send.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TextFieldNode.KeyboardOptions.ImeAction.Done.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f26767a = iArr;
            int[] iArr2 = new int[TextFieldNode.KeyboardOptions.KeyboardType.values().length];
            try {
                iArr2[TextFieldNode.KeyboardOptions.KeyboardType.Text.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TextFieldNode.KeyboardOptions.KeyboardType.Ascii.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TextFieldNode.KeyboardOptions.KeyboardType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TextFieldNode.KeyboardOptions.KeyboardType.Phone.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[TextFieldNode.KeyboardOptions.KeyboardType.Uri.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[TextFieldNode.KeyboardOptions.KeyboardType.Email.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[TextFieldNode.KeyboardOptions.KeyboardType.Password.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[TextFieldNode.KeyboardOptions.KeyboardType.NumberPassword.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            f26768b = iArr2;
            int[] iArr3 = new int[TextFieldNode.KeyboardOptions.KeyboardCapitalization.values().length];
            try {
                iArr3[TextFieldNode.KeyboardOptions.KeyboardCapitalization.Characters.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[TextFieldNode.KeyboardOptions.KeyboardCapitalization.Words.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[TextFieldNode.KeyboardOptions.KeyboardCapitalization.Sentences.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            f26769c = iArr3;
        }
    }

    /* renamed from: com.fusion.engine.atom.textField.TextField$c */
    /* loaded from: classes4.dex */
    public static final class C8626c implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ C8624a f26770a;

        /* renamed from: b */
        public final /* synthetic */ C22302f f26771b;

        /* renamed from: c */
        public final /* synthetic */ C8624a f26772c;

        public C8626c(C8624a c8624a, C22302f c22302f, C8624a c8624a2) {
            this.f26770a = c8624a;
            this.f26771b = c22302f;
            this.f26772c = c8624a2;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strM60513h;
            if (this.f26770a.m32728e() || this.f26770a.m32729f()) {
                if (TextField.f26760d.m32712Z(this.f26770a)) {
                    this.f26770a.setHasFusionMutatedText$fusion_engine_release(false);
                    return;
                }
                return;
            }
            if (this.f26771b == null) {
                TextField.f26760d.m32724p0(this.f26770a);
                return;
            }
            C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
            try {
                C22302f c22302f = this.f26771b;
                if (editable == null || (strM60513h = AbstractC18807q.m60513h(editable)) == null) {
                    strM60513h = "";
                }
                c22302f.m71180c(strM60513h);
                Unit unit = Unit.INSTANCE;
                c8775gM32936b.m32932f();
                c8775gM32936b.m32930a();
                if (this.f26770a.getHasFusionMutatedText$fusion_engine_release()) {
                    this.f26770a.setHasFusionMutatedText$fusion_engine_release(false);
                } else {
                    TextField.f26760d.m32724p0(this.f26770a);
                }
            } catch (Throwable th2) {
                c8775gM32936b.m32930a();
                throw th2;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            if (this.f26772c.m32728e() || this.f26772c.m32729f()) {
                return;
            }
            this.f26772c.setSavedText$fusion_engine_release(new SpannableStringBuilder(this.f26772c.getText()));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* renamed from: com.fusion.engine.atom.textField.TextField$d */
    /* loaded from: classes4.dex */
    public static final class ViewOnAttachStateChangeListenerC8627d implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f26773a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3104a f26774b;

        /* renamed from: c */
        public final /* synthetic */ View f26775c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC8853p f26776d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC16873a f26777e;

        public ViewOnAttachStateChangeListenerC8627d(View view, InterfaceC3104a interfaceC3104a, View view2, AbstractC8853p abstractC8853p, InterfaceC16873a interfaceC16873a) {
            this.f26773a = view;
            this.f26774b = interfaceC3104a;
            this.f26775c = view2;
            this.f26776d = abstractC8853p;
            this.f26777e = interfaceC16873a;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f26773a.removeOnAttachStateChangeListener(this);
            this.f26774b.mo14462b(this.f26775c, this.f26776d, this.f26777e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: j0 */
    public static final void m32701j0(final TextFieldNode node, View view, final boolean z11) {
        Intrinsics.checkNotNullParameter(node, "$node");
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.fusion.engine.atom.textField.TextField$setOnFocusedChange$1$notifier$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Unit invoke() {
                C22302f c22302fM33233H = node.m33233H();
                if (c22302fM33233H == null) {
                    return null;
                }
                c22302fM33233H.m71180c(Boolean.valueOf(z11));
                return Unit.INSTANCE;
            }
        };
        if (node.m33370u()) {
            function0.invoke();
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Intrinsics.checkNotNull(looperMyLooper);
        new Handler(looperMyLooper).post(new Runnable() { // from class: com.fusion.engine.atom.textField.d
            @Override // java.lang.Runnable
            public final void run() {
                TextField.m32702k0(function0);
            }
        });
    }

    /* renamed from: k0 */
    public static final void m32702k0(Function0 notifier) {
        Intrinsics.checkNotNullParameter(notifier, "$notifier");
        notifier.invoke();
    }

    /* renamed from: m0 */
    public static final boolean m32703m0(C22302f c22302f, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        Boolean bool = action != 0 ? action != 1 ? null : Boolean.FALSE : Boolean.TRUE;
        if (bool != null) {
            c22302f.m71180c(bool);
        }
        return false;
    }

    /* renamed from: o0 */
    public static final boolean m32704o0(C8624a this_setOnTapKeyboardAction, TextFieldNode node, TextView textView, int i11, KeyEvent keyEvent) {
        TextFieldNode.KeyboardOptions.ImeAction imeAction;
        Intrinsics.checkNotNullParameter(this_setOnTapKeyboardAction, "$this_setOnTapKeyboardAction");
        Intrinsics.checkNotNullParameter(node, "$node");
        if (i11 != 0) {
            switch (i11) {
                case 2:
                    AbstractC8662f.m32807a(this_setOnTapKeyboardAction);
                    imeAction = TextFieldNode.KeyboardOptions.ImeAction.f27412Go;
                    break;
                case 3:
                    AbstractC8662f.m32807a(this_setOnTapKeyboardAction);
                    imeAction = TextFieldNode.KeyboardOptions.ImeAction.Search;
                    break;
                case 4:
                    AbstractC8662f.m32807a(this_setOnTapKeyboardAction);
                    imeAction = TextFieldNode.KeyboardOptions.ImeAction.Send;
                    break;
                case 5:
                    imeAction = TextFieldNode.KeyboardOptions.ImeAction.Next;
                    break;
                case 6:
                    AbstractC8662f.m32807a(this_setOnTapKeyboardAction);
                    imeAction = TextFieldNode.KeyboardOptions.ImeAction.Done;
                    break;
                case 7:
                    imeAction = TextFieldNode.KeyboardOptions.ImeAction.Previous;
                    break;
                default:
                    imeAction = TextFieldNode.KeyboardOptions.ImeAction.Default;
                    break;
            }
        } else {
            imeAction = TextFieldNode.KeyboardOptions.ImeAction.Default;
        }
        return node.m33228C().m33247a(imeAction);
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public C16876d mo14461a(C8624a view, TextFieldNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C16876d(m32709W(view));
    }

    /* renamed from: W */
    public final C8633f m32709W(C8624a c8624a) {
        return new C8633f(new WeakReference(c8624a));
    }

    /* renamed from: X */
    public final boolean m32710X(int i11) {
        return (i11 & 1) == 1;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void mo22294A(C8624a view, TextFieldNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo22294A(view, node);
        m32720h0(view, node, node.m33234I());
        m32723n0(view, node);
        m32721i0(view, node);
    }

    /* renamed from: Z */
    public final boolean m32712Z(C8624a c8624a) {
        return c8624a.m32728e() && c8624a.getSavedText$fusion_engine_release() == null && c8624a.getHasFusionMutatedText$fusion_engine_release();
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public C8624a mo22295B(FusionView fusionView, TextFieldNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C8624a c8624a = new C8624a(context);
        c8624a.setBackground(null);
        c8624a.setIncludeFontPadding(false);
        c8624a.setMaxLines(1);
        c8624a.setInputType(1);
        c8624a.setFocusable(true);
        c8624a.setFocusableInTouchMode(true);
        c8624a.setGravity(16);
        AbstractC8676t.m32858i(c8624a, null);
        return c8624a;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public C16876d mo14463c(C8624a view, TextFieldNode node, C16876d state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(state, "state");
        state.m55873c(f26760d.m32709W(view));
        return state;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public C16876d mo14464d(C8624a c8624a, C16876d c16876d) {
        return (C16876d) InterfaceC3104a.a.m14466b(this, c8624a, c16876d);
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void mo14462b(C8624a c8624a, TextFieldNode textFieldNode, C16876d c16876d) {
        InterfaceC3104a.a.m14467c(this, c8624a, textFieldNode, c16876d);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void mo32705D(C8624a view, InterfaceC8816f isEnabled) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        super.mo32705D(view, isEnabled);
        if (isEnabled.mo33159c()) {
            Boolean bool = (Boolean) isEnabled.getValue();
            Boolean bool2 = Boolean.FALSE;
            view.setFocusable(!Intrinsics.areEqual(bool, bool2));
            view.setFocusableInTouchMode(!Intrinsics.areEqual(bool, bool2));
        }
    }

    /* renamed from: f0 */
    public final void m32718f0(AppCompatEditText appCompatEditText, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            TextFieldNode.KeyboardOptions keyboardOptions = (TextFieldNode.KeyboardOptions) interfaceC8816f.getValue();
            TextFieldNode.KeyboardOptions.ImeAction imeActionM33240d = keyboardOptions != null ? keyboardOptions.m33240d() : null;
            int i11 = 6;
            switch (imeActionM33240d == null ? -1 : C8625b.f26767a[imeActionM33240d.ordinal()]) {
                case 1:
                case 8:
                    break;
                case 2:
                default:
                    i11 = 1;
                    break;
                case 3:
                    i11 = 2;
                    break;
                case 4:
                    i11 = 5;
                    break;
                case 5:
                    i11 = 7;
                    break;
                case 6:
                    i11 = 3;
                    break;
                case 7:
                    i11 = 4;
                    break;
            }
            appCompatEditText.setImeOptions(i11);
            TextFieldNode.KeyboardOptions keyboardOptions2 = (TextFieldNode.KeyboardOptions) interfaceC8816f.getValue();
            if ((keyboardOptions2 != null ? keyboardOptions2.m33241e() : null) == TextFieldNode.KeyboardOptions.KeyboardType.Ascii) {
                appCompatEditText.setImeOptions(appCompatEditText.getImeOptions() | Integer.MIN_VALUE);
            }
            TextFieldNode.KeyboardOptions keyboardOptions3 = (TextFieldNode.KeyboardOptions) interfaceC8816f.getValue();
            TextFieldNode.KeyboardOptions.KeyboardType keyboardTypeM33241e = keyboardOptions3 != null ? keyboardOptions3.m33241e() : null;
            switch (keyboardTypeM33241e == null ? -1 : C8625b.f26768b[keyboardTypeM33241e.ordinal()]) {
                case 1:
                    appCompatEditText.setInputType(1);
                    break;
                case 2:
                    appCompatEditText.setInputType(1);
                    break;
                case 3:
                    appCompatEditText.setInputType(2);
                    break;
                case 4:
                    appCompatEditText.setInputType(3);
                    break;
                case 5:
                    appCompatEditText.setInputType(17);
                    break;
                case 6:
                    appCompatEditText.setInputType(33);
                    break;
                case 7:
                    appCompatEditText.setInputType(SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR);
                    break;
                case 8:
                    appCompatEditText.setInputType(130);
                    break;
            }
            if (m32710X(appCompatEditText.getInputType())) {
                appCompatEditText.setInputType(appCompatEditText.getInputType());
                TextFieldNode.KeyboardOptions keyboardOptions4 = (TextFieldNode.KeyboardOptions) interfaceC8816f.getValue();
                if ((keyboardOptions4 != null ? keyboardOptions4.m33240d() : null) == TextFieldNode.KeyboardOptions.ImeAction.Default) {
                    appCompatEditText.setImeOptions(appCompatEditText.getImeOptions() | UCCore.VERIFY_POLICY_QUICK);
                }
            }
            if (m32710X(appCompatEditText.getInputType())) {
                TextFieldNode.KeyboardOptions keyboardOptions5 = (TextFieldNode.KeyboardOptions) interfaceC8816f.getValue();
                TextFieldNode.KeyboardOptions.KeyboardCapitalization keyboardCapitalizationM33239c = keyboardOptions5 != null ? keyboardOptions5.m33239c() : null;
                int i12 = keyboardCapitalizationM33239c != null ? C8625b.f26769c[keyboardCapitalizationM33239c.ordinal()] : -1;
                if (i12 == 1) {
                    appCompatEditText.setInputType(appCompatEditText.getInputType() | 4096);
                } else if (i12 == 2) {
                    appCompatEditText.setInputType(appCompatEditText.getInputType() | 8192);
                } else if (i12 == 3) {
                    appCompatEditText.setInputType(appCompatEditText.getInputType() | 16384);
                }
                TextFieldNode.KeyboardOptions keyboardOptions6 = (TextFieldNode.KeyboardOptions) interfaceC8816f.getValue();
                if (keyboardOptions6 != null && keyboardOptions6.m33238b()) {
                    appCompatEditText.setInputType(appCompatEditText.getInputType() | 32768);
                }
            }
            appCompatEditText.setImeOptions(appCompatEditText.getImeOptions() | UCExtension.EXTEND_INPUT_TYPE_IDCARD);
        }
    }

    /* renamed from: g0 */
    public final void m32719g0(C8624a c8624a, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            if (Intrinsics.areEqual(interfaceC8816f.getValue(), Boolean.TRUE)) {
                c8624a.setSingleLine(false);
                c8624a.setMaxLines(Integer.MAX_VALUE);
                c8624a.setGravity(8388611);
            } else {
                c8624a.setSingleLine(true);
                c8624a.setMaxLines(1);
                c8624a.setGravity(16);
            }
        }
    }

    /* renamed from: h0 */
    public final void m32720h0(C8624a c8624a, TextFieldNode textFieldNode, C22302f c22302f) {
        c8624a.addTextChangedListener(new C8626c(c8624a, c22302f, c8624a));
    }

    /* renamed from: i0 */
    public final void m32721i0(EditText editText, final TextFieldNode textFieldNode) {
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.fusion.engine.atom.textField.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                TextField.m32701j0(textFieldNode, view, z11);
            }
        });
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void mo32706H(C8624a view, final C22302f c22302f) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (c22302f != null) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.fusion.engine.atom.textField.a
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return TextField.m32703m0(c22302f, view2, motionEvent);
                }
            });
        } else {
            view.setOnTouchListener(null);
        }
    }

    /* renamed from: n0 */
    public final void m32723n0(final C8624a c8624a, final TextFieldNode textFieldNode) {
        c8624a.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.fusion.engine.atom.textField.c
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return TextField.m32704o0(c8624a, textFieldNode, textView, i11, keyEvent);
            }
        });
    }

    /* renamed from: p0 */
    public final void m32724p0(C8624a c8624a) {
        if (c8624a.getSavedText$fusion_engine_release() == null) {
            return;
        }
        c8624a.setTextUpdatedByNode$fusion_engine_release(true);
        c8624a.setText(c8624a.getSavedText$fusion_engine_release(), TextView.BufferType.EDITABLE);
        c8624a.setTextUpdatedByNode$fusion_engine_release(false);
        c8624a.setSavedText$fusion_engine_release(null);
    }

    /* renamed from: q0 */
    public final void m32725q0(C8624a c8624a, InterfaceC8816f interfaceC8816f, InterfaceC8816f interfaceC8816f2) {
        c8624a.setTextUpdatedByFusion$fusion_engine_release(true);
        c8624a.setText(AbstractC8674r.m32825b((CharSequence) interfaceC8816f.getValue(), (TextNode.C8834a) interfaceC8816f2.getValue(), 0, 4, null), TextView.BufferType.EDITABLE);
        c8624a.setTextUpdatedByFusion$fusion_engine_release(false);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public void mo32707L(C8624a view, AbstractC8853p.e tapAttributes) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        view.setClickable(true);
        view.setLongClickable(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo32580V(com.fusion.engine.atom.textField.TextField.C8624a r8, com.fusion.nodes.standard.TextFieldNode r9, com.fusion.engine.FusionView r10) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "node"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "fusionView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r9.m33374z()
            if (r0 != 0) goto L48
            iw.a r0 = r9.m33357e()
            boolean r1 = r0 instanceof p310iw.C16876d
            if (r1 == 0) goto L23
            iw.a r0 = r7.mo14463c(r8, r9, r0)
        L21:
            r6 = r0
            goto L28
        L23:
            iw.a r0 = r7.mo14461a(r8, r9)
            goto L21
        L28:
            r9.m33354a(r6)
            boolean r0 = r8.isAttachedToWindow()
            if (r0 != 0) goto L48
            boolean r0 = androidx.core.view.ViewCompat.m7254c0(r8)
            if (r0 == 0) goto L3b
            r7.mo14462b(r8, r9, r6)
            goto L48
        L3b:
            com.fusion.engine.atom.textField.TextField$d r1 = new com.fusion.engine.atom.textField.TextField$d
            r4 = r8
            r3 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r2.addOnAttachStateChangeListener(r1)
            goto L4b
        L48:
            r3 = r7
            r2 = r8
            r5 = r9
        L4b:
            super.mo32580V(r2, r5, r10)
            com.fusion.nodes.attribute.f r8 = r5.m33235J()
            com.fusion.nodes.attribute.f r9 = r5.m33227B()
            r7.m32725q0(r2, r8, r9)
            com.fusion.nodes.attribute.f r8 = r5.m33227B()
            com.fusion.nodes.attribute.f r9 = r5.m33230E()
            com.fusion.engine.utils.AbstractC8675s.m32846k(r2, r8, r9)
            com.fusion.nodes.attribute.f r8 = r5.m33231F()
            com.fusion.nodes.standard.TextNode$LineHeightStyle r9 = r5.m33232G()
            com.fusion.engine.utils.AbstractC8675s.m32839d(r2, r8, r9)
            com.fusion.nodes.attribute.f r8 = r5.m33229D()
            r7.m32718f0(r2, r8)
            com.fusion.nodes.attribute.f r8 = r5.m33236K()
            r7.m32719g0(r2, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fusion.engine.atom.textField.TextField.mo32580V(com.fusion.engine.atom.textField.TextField$a, com.fusion.nodes.standard.TextFieldNode, com.fusion.engine.FusionView):void");
    }
}
