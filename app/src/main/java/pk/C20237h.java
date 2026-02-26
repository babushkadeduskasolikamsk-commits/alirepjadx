package pk;

import android.text.method.DigitsKeyListener;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pk.h */
/* loaded from: classes4.dex */
public final class C20237h {

    /* renamed from: a */
    public final EditText f59526a;

    /* renamed from: b */
    public final a f59527b;

    /* renamed from: c */
    public final C20240k f59528c;

    /* renamed from: d */
    public final C20242m f59529d;

    /* renamed from: e */
    public C20233d f59530e;

    /* renamed from: pk.h$a */
    public interface a {
        /* renamed from: a */
        void mo26720a(C20233d c20233d);
    }

    public C20237h(List phoneMasks, EditText input, a textListener) {
        Intrinsics.checkNotNullParameter(phoneMasks, "phoneMasks");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(textListener, "textListener");
        this.f59526a = input;
        this.f59527b = textListener;
        C20240k c20240k = new C20240k(phoneMasks);
        this.f59528c = c20240k;
        C20242m c20242m = new C20242m(input, c20240k, new Function1() { // from class: pk.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20237h.m64774e(this.f59524a, (String) obj);
            }
        });
        this.f59529d = c20242m;
        this.f59530e = new C20233d("", null);
        input.addTextChangedListener(c20242m);
        input.setKeyListener(DigitsKeyListener.getInstance(" +-()0123456789"));
        input.setInputType(3);
        ViewCompat.m7232S0(input, C20234e.f59521b.m64771a(), new C20234e(new Function1() { // from class: pk.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20237h.m64772a(this.f59525a, (String) obj);
            }
        }));
    }

    /* renamed from: a */
    public static Unit m64772a(C20237h c20237h, String phoneText) {
        Intrinsics.checkNotNullParameter(phoneText, "phoneText");
        c20237h.m64775c(phoneText, c20237h.f59530e);
        return Unit.INSTANCE;
    }

    /* renamed from: e */
    public static final Unit m64774e(C20237h c20237h, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        c20237h.m64776d(text);
        return Unit.INSTANCE;
    }

    /* renamed from: c */
    public final void m64775c(String str, C20233d c20233d) {
        String strM64769b;
        C20240k c20240k = this.f59528c;
        if (c20233d == null || (strM64769b = c20233d.m64769b()) == null) {
            strM64769b = "";
        }
        this.f59526a.setText(c20240k.m64786f(strM64769b, str, c20233d != null ? c20233d.m64768a() : null).m64790b());
    }

    /* renamed from: d */
    public final void m64776d(String str) {
        if (Intrinsics.areEqual(this.f59530e.m64769b(), str)) {
            return;
        }
        m64777f(new C20233d(str, this.f59528c.m64785e(str)));
    }

    /* renamed from: f */
    public final void m64777f(C20233d c20233d) {
        this.f59530e = c20233d;
        this.f59527b.mo26720a(c20233d);
    }
}
