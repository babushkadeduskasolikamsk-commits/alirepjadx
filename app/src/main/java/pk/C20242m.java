package pk;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import y50.ViewOnFocusChangeListenerC23143a;

/* renamed from: pk.m */
/* loaded from: classes4.dex */
public final class C20242m implements TextWatcher {

    /* renamed from: a */
    public final EditText f59536a;

    /* renamed from: b */
    public final C20240k f59537b;

    /* renamed from: c */
    public final Function1 f59538c;

    /* renamed from: d */
    public ViewOnFocusChangeListenerC23143a f59539d;

    /* renamed from: e */
    public boolean f59540e;

    public C20242m(EditText input, C20240k phoneMaskUtil, Function1 onAfterTextChanged) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(phoneMaskUtil, "phoneMaskUtil");
        Intrinsics.checkNotNullParameter(onAfterTextChanged, "onAfterTextChanged");
        this.f59536a = input;
        this.f59537b = phoneMaskUtil;
        this.f59538c = onAfterTextChanged;
    }

    /* renamed from: a */
    public final boolean m64792a(String str) {
        return this.f59537b.m64785e(str) == null && this.f59537b.m64784d(str) == null;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        if (this.f59540e) {
            return;
        }
        this.f59540e = true;
        String strValueOf = String.valueOf(editable);
        if (m64792a(strValueOf)) {
            this.f59539d = null;
            if (editable != null) {
                editable.replace(0, strValueOf.length(), AbstractC5775f.m23276c(strValueOf));
            }
        }
        ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a = this.f59539d;
        if (viewOnFocusChangeListenerC23143a != null) {
            viewOnFocusChangeListenerC23143a.afterTextChanged(editable);
        }
        this.f59536a.removeTextChangedListener(this.f59539d);
        this.f59540e = false;
        Function1 function1 = this.f59538c;
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        function1.invoke(string);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a;
        if (this.f59540e || (viewOnFocusChangeListenerC23143a = this.f59539d) == null) {
            return;
        }
        viewOnFocusChangeListenerC23143a.beforeTextChanged(charSequence, i11, i12, i13);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        String string;
        if (this.f59540e) {
            return;
        }
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        PhoneMask phoneMaskM64785e = this.f59537b.m64785e(string);
        if (phoneMaskM64785e == null && (phoneMaskM64785e = this.f59537b.m64784d(string)) == null) {
            return;
        }
        ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a = this.f59539d;
        if (!Intrinsics.areEqual(viewOnFocusChangeListenerC23143a != null ? viewOnFocusChangeListenerC23143a.m73301b() : null, phoneMaskM64785e.getPhoneMask())) {
            this.f59539d = new ViewOnFocusChangeListenerC23143a(phoneMaskM64785e.getPhoneMask(), false, this.f59536a, null, null);
        }
        ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a2 = this.f59539d;
        if (viewOnFocusChangeListenerC23143a2 != null) {
            viewOnFocusChangeListenerC23143a2.onTextChanged(string, i11, i12, i13);
        }
    }
}
