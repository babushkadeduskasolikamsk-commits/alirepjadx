package pk;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import y50.ViewOnFocusChangeListenerC23143a;

/* renamed from: pk.t */
/* loaded from: classes4.dex */
public final class C20249t implements TextWatcher {

    /* renamed from: a */
    public final EditText f59556a;

    /* renamed from: b */
    public final C20240k f59557b;

    /* renamed from: c */
    public final Function1 f59558c;

    /* renamed from: d */
    public ViewOnFocusChangeListenerC23143a f59559d;

    /* renamed from: e */
    public boolean f59560e;

    public C20249t(EditText input, C20240k phoneMaskUtil, Function1 onAfterTextChanged) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(phoneMaskUtil, "phoneMaskUtil");
        Intrinsics.checkNotNullParameter(onAfterTextChanged, "onAfterTextChanged");
        this.f59556a = input;
        this.f59557b = phoneMaskUtil;
        this.f59558c = onAfterTextChanged;
    }

    /* renamed from: a */
    public final boolean m64809a(String str) {
        return AbstractC5775f.m23275b(str) || this.f59557b.m64785e(str) == null;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        String string2;
        if (this.f59560e) {
            return;
        }
        this.f59560e = true;
        String str = "";
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        if (m64809a(string) && this.f59559d != null) {
            this.f59559d = null;
            CharSequence charSequenceM23277d = AbstractC5775f.m23277d(string);
            if (editable != null) {
                editable.replace(0, string.length(), charSequenceM23277d);
            }
        }
        if (AbstractC5775f.m23275b(string)) {
            String strM23277d = AbstractC5775f.m23277d(string);
            if (editable != null) {
                editable.replace(0, RangesKt.coerceAtMost(editable.length(), strM23277d.length()), strM23277d);
            }
        }
        ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a = this.f59559d;
        if (viewOnFocusChangeListenerC23143a != null) {
            viewOnFocusChangeListenerC23143a.afterTextChanged(editable);
        }
        this.f59556a.removeTextChangedListener(this.f59559d);
        this.f59560e = false;
        Function1 function1 = this.f59558c;
        if (editable != null && (string2 = editable.toString()) != null) {
            str = string2;
        }
        function1.invoke(str);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a;
        if (this.f59560e || (viewOnFocusChangeListenerC23143a = this.f59559d) == null) {
            return;
        }
        viewOnFocusChangeListenerC23143a.beforeTextChanged(charSequence, i11, i12, i13);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        String string;
        if (this.f59560e) {
            return;
        }
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        String str = string;
        if (AbstractC5775f.m23275b(str)) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) " ", false, 2, (Object) null)) {
                EditText editText = this.f59556a;
                editText.setText(StringsKt.replace$default(str, " ", "", false, 4, (Object) null));
                editText.setSelection(editText.getText().length());
                return;
            }
            return;
        }
        PhoneMask phoneMaskM64785e = this.f59557b.m64785e(str);
        if (phoneMaskM64785e == null) {
            return;
        }
        ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a = this.f59559d;
        if (!Intrinsics.areEqual(viewOnFocusChangeListenerC23143a != null ? viewOnFocusChangeListenerC23143a.m73301b() : null, phoneMaskM64785e.getPhoneMask())) {
            this.f59559d = new ViewOnFocusChangeListenerC23143a(phoneMaskM64785e.getPhoneMask(), false, this.f59556a, null, null);
        }
        ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a2 = this.f59559d;
        if (viewOnFocusChangeListenerC23143a2 != null) {
            viewOnFocusChangeListenerC23143a2.onTextChanged(str, i11, i12, i13);
        }
    }
}
