package pk;

import android.widget.EditText;
import androidx.core.view.ViewCompat;
import com.aliexpress.aer.kernel.design.input.InterfaceC5621k;
import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import pk.AbstractC20244o;

/* renamed from: pk.r */
/* loaded from: classes4.dex */
public final class C20247r {

    /* renamed from: a */
    public final InterfaceC5621k f59550a;

    /* renamed from: b */
    public final a f59551b;

    /* renamed from: c */
    public final C20240k f59552c;

    /* renamed from: d */
    public final C20249t f59553d;

    /* renamed from: e */
    public AbstractC20244o f59554e;

    /* renamed from: pk.r$a */
    public interface a {
        /* renamed from: a */
        void mo24993a(AbstractC20244o abstractC20244o);
    }

    public C20247r(List phoneMasks, InterfaceC5621k input, a textListener) {
        Intrinsics.checkNotNullParameter(phoneMasks, "phoneMasks");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(textListener, "textListener");
        this.f59550a = input;
        this.f59551b = textListener;
        C20240k c20240k = new C20240k(phoneMasks);
        this.f59552c = c20240k;
        C20249t c20249t = new C20249t(input.getEditText(), c20240k, new Function1() { // from class: pk.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20247r.m64801g(this.f59548a, (String) obj);
            }
        });
        this.f59553d = c20249t;
        this.f59554e = new AbstractC20244o.a(null, 1, null);
        EditText editText = input.getEditText();
        editText.addTextChangedListener(c20249t);
        ViewCompat.m7232S0(editText, C20243n.f59541b.m64794a(), new C20243n(new Function1() { // from class: pk.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20247r.m64799a(this.f59549a, (String) obj);
            }
        }));
    }

    /* renamed from: a */
    public static Unit m64799a(C20247r c20247r, String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        c20247r.m64803d(phone, c20247r.f59554e);
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public static final Unit m64801g(C20247r c20247r, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        c20247r.m64804e(text);
        return Unit.INSTANCE;
    }

    /* renamed from: c */
    public final C20249t m64802c() {
        return this.f59553d;
    }

    /* renamed from: d */
    public final void m64803d(String str, AbstractC20244o abstractC20244o) {
        this.f59550a.setText(this.f59552c.m64786f(abstractC20244o.m64795a(), str, abstractC20244o instanceof AbstractC20244o.b ? ((AbstractC20244o.b) abstractC20244o).m64797b() : null).m64790b());
    }

    /* renamed from: e */
    public final void m64804e(String str) {
        if (Intrinsics.areEqual(this.f59554e.m64795a(), str)) {
            return;
        }
        PhoneMask phoneMaskM64785e = AbstractC5775f.m23275b(str) ? null : this.f59552c.m64785e(str);
        m64805f(phoneMaskM64785e == null ? new AbstractC20244o.a(str) : new AbstractC20244o.b(str, phoneMaskM64785e));
    }

    /* renamed from: f */
    public final void m64805f(AbstractC20244o abstractC20244o) {
        this.f59554e = abstractC20244o;
        this.f59551b.mo24993a(abstractC20244o);
    }
}
