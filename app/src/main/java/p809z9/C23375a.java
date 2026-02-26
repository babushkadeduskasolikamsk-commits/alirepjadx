package p809z9;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.SoftReference;
import p454oa.AbstractC19612b;

/* renamed from: z9.a */
/* loaded from: classes4.dex */
public class C23375a {

    /* renamed from: a */
    public SoftReference f69638a;

    /* renamed from: b */
    public boolean f69639b;

    /* renamed from: c */
    public boolean f69640c;

    /* renamed from: d */
    public boolean f69641d;

    public C23375a(EditText editText, boolean z11, boolean z12, boolean z13) {
        this.f69640c = z12;
        this.f69639b = z11;
        this.f69641d = z13;
        SoftReference softReference = new SoftReference(editText);
        this.f69638a = softReference;
        m73995d((EditText) softReference.get());
    }

    /* renamed from: e */
    public static C23375a m73994e(EditText editText, boolean z11, boolean z12, boolean z13) {
        return new C23375a(editText, z11, z12, z13);
    }

    /* renamed from: d */
    public void m73995d(EditText editText) {
        if (editText == null) {
            return;
        }
        editText.addTextChangedListener(new a());
    }

    /* renamed from: z9.a$a */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            boolean z11;
            SoftReference softReference;
            String string = charSequence.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String string2 = charSequence.toString();
            boolean z12 = true;
            if (C23375a.this.f69640c || !AbstractC19612b.m62624a(string)) {
                z11 = false;
            } else {
                string = AbstractC19612b.m62629f(string);
                z11 = true;
            }
            if (!C23375a.this.f69641d && AbstractC19612b.m62626c(string)) {
                string = AbstractC19612b.m62628e(string);
                z11 = true;
            }
            if (C23375a.this.f69639b || !AbstractC19612b.m62625b(string)) {
                z12 = z11;
            } else {
                string = AbstractC19612b.m62627d(string);
            }
            if (!z12 || string2.equals(string) || (softReference = C23375a.this.f69638a) == null || softReference.get() == null) {
                return;
            }
            ((EditText) C23375a.this.f69638a.get()).setText(string);
            ((EditText) C23375a.this.f69638a.get()).setSelection(string.length());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
