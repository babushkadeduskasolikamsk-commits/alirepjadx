package pk;

import android.text.method.DigitsKeyListener;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import com.aliexpress.aer.kernel.design.input.InterfaceC5621k;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import pk.C20240k;
import y50.ViewOnFocusChangeListenerC23143a;

/* renamed from: pk.b */
/* loaded from: classes4.dex */
public final class C20231b {

    /* renamed from: a */
    public InterfaceC5621k f59512a;

    /* renamed from: b */
    public a f59513b;

    /* renamed from: c */
    public C20240k f59514c;

    /* renamed from: d */
    public ViewOnFocusChangeListenerC23143a f59515d;

    /* renamed from: e */
    public String f59516e = "";

    /* renamed from: f */
    public PhoneMask f59517f;

    /* renamed from: pk.b$a */
    public interface a {
        /* renamed from: a */
        void mo25618a(String str, PhoneMask phoneMask);
    }

    /* renamed from: pk.b$b */
    public static final class b implements ViewOnFocusChangeListenerC23143a.b {
        public b() {
        }

        @Override // y50.ViewOnFocusChangeListenerC23143a.b
        /* renamed from: a */
        public void mo64766a(boolean z11, String extractedValue, String formattedValue) {
            Intrinsics.checkNotNullParameter(extractedValue, "extractedValue");
            Intrinsics.checkNotNullParameter(formattedValue, "formattedValue");
            C20231b.this.m64762f(formattedValue);
        }
    }

    /* renamed from: e */
    public static final Unit m64758e(C20231b c20231b, String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        c20231b.m64763g(phone, c20231b.f59516e);
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static /* synthetic */ void m64759h(C20231b c20231b, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        c20231b.m64763g(str, str2);
    }

    /* renamed from: c */
    public final ViewOnFocusChangeListenerC23143a.b m64760c() {
        return new b();
    }

    /* renamed from: d */
    public final void m64761d(List newPhoneMasks, InterfaceC5621k newInput, a newTextListener) {
        Intrinsics.checkNotNullParameter(newPhoneMasks, "newPhoneMasks");
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        Intrinsics.checkNotNullParameter(newTextListener, "newTextListener");
        this.f59512a = newInput;
        this.f59513b = newTextListener;
        this.f59514c = new C20240k(newPhoneMasks);
        EditText editText = newInput.getEditText();
        editText.setKeyListener(DigitsKeyListener.getInstance(" +-()0123456789"));
        editText.setInputType(3);
        ViewCompat.m7232S0(editText, C20234e.f59521b.m64771a(), new C20234e(new Function1() { // from class: pk.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20231b.m64758e(this.f59511a, (String) obj);
            }
        }));
        String string = newInput.getText().toString();
        if (StringsKt.isBlank(string)) {
            m64764i((PhoneMask) CollectionsKt.first(newPhoneMasks));
        } else {
            m64759h(this, string, null, 2, null);
        }
    }

    /* renamed from: f */
    public final void m64762f(String str) {
        if (Intrinsics.areEqual(this.f59516e, str)) {
            return;
        }
        m64765j(str);
        C20240k c20240k = this.f59514c;
        m64764i(c20240k != null ? c20240k.m64785e(str) : null);
    }

    /* renamed from: g */
    public final void m64763g(String str, String str2) {
        String strM64790b;
        C20240k c20240k = this.f59514c;
        C20240k.b bVarM64786f = c20240k != null ? c20240k.m64786f(str2, str, this.f59517f) : null;
        m64764i(null);
        if (bVarM64786f == null || (strM64790b = bVarM64786f.m64790b()) == null) {
            strM64790b = "";
        }
        m64765j(strM64790b);
        m64764i(bVarM64786f != null ? bVarM64786f.m64789a() : null);
        InterfaceC5621k interfaceC5621k = this.f59512a;
        if (interfaceC5621k != null) {
            interfaceC5621k.setText(this.f59516e);
        }
    }

    /* renamed from: i */
    public final void m64764i(PhoneMask phoneMask) {
        InterfaceC5621k interfaceC5621k;
        String phoneMask2;
        if (Intrinsics.areEqual(phoneMask, this.f59517f) || (interfaceC5621k = this.f59512a) == null) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC5621k);
        interfaceC5621k.getEditText().removeTextChangedListener(this.f59515d);
        ViewOnFocusChangeListenerC23143a.a aVar = ViewOnFocusChangeListenerC23143a.f68620m;
        InterfaceC5621k interfaceC5621k2 = this.f59512a;
        Intrinsics.checkNotNull(interfaceC5621k2);
        EditText editText = interfaceC5621k2.getEditText();
        if (phoneMask == null || (phoneMask2 = phoneMask.getPhoneMask()) == null) {
            phoneMask2 = "[p…]";
        }
        this.f59515d = ViewOnFocusChangeListenerC23143a.a.m73305b(aVar, editText, phoneMask2, null, CollectionsKt.listOf(C20240k.f59531b.m64788a()), null, false, false, null, m64760c(), 244, null);
        this.f59517f = phoneMask;
        InterfaceC5621k interfaceC5621k3 = this.f59512a;
        if (interfaceC5621k3 != null) {
            interfaceC5621k3.setText(this.f59516e);
        }
    }

    /* renamed from: j */
    public final void m64765j(String str) {
        if (Intrinsics.areEqual(str, this.f59516e)) {
            return;
        }
        a aVar = this.f59513b;
        if (aVar != null) {
            aVar.mo25618a(str, this.f59517f);
        }
        this.f59516e = str;
    }
}
