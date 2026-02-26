package pk;

import com.aliexpress.aer.kernel.design.input.InterfaceC5621k;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pk.C20247r;

/* renamed from: pk.s */
/* loaded from: classes4.dex */
public abstract class AbstractC20248s {

    /* renamed from: a */
    public static final Map f59555a = new LinkedHashMap();

    /* renamed from: a */
    public static final void m64806a(InterfaceC5621k interfaceC5621k, List phoneMasks, C20247r.a textListener) {
        Intrinsics.checkNotNullParameter(interfaceC5621k, "<this>");
        Intrinsics.checkNotNullParameter(phoneMasks, "phoneMasks");
        Intrinsics.checkNotNullParameter(textListener, "textListener");
        C20247r c20247rM64807b = m64807b(interfaceC5621k);
        if (c20247rM64807b != null) {
            interfaceC5621k.getEditText().removeTextChangedListener(c20247rM64807b.m64802c());
        }
        m64808c(interfaceC5621k, new C20247r(phoneMasks, interfaceC5621k, textListener));
    }

    /* renamed from: b */
    public static final C20247r m64807b(InterfaceC5621k interfaceC5621k) {
        return (C20247r) f59555a.get(interfaceC5621k);
    }

    /* renamed from: c */
    public static final void m64808c(InterfaceC5621k interfaceC5621k, C20247r c20247r) {
        f59555a.put(interfaceC5621k, c20247r);
    }
}
