package pk;

import com.aliexpress.aer.kernel.design.input.InterfaceC5621k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import pk.C20237h;

/* renamed from: pk.i */
/* loaded from: classes4.dex */
public abstract class AbstractC20238i {
    /* renamed from: a */
    public static final void m64778a(InterfaceC5621k interfaceC5621k, List phoneMasks, C20237h.a textListener) {
        Intrinsics.checkNotNullParameter(interfaceC5621k, "<this>");
        Intrinsics.checkNotNullParameter(phoneMasks, "phoneMasks");
        Intrinsics.checkNotNullParameter(textListener, "textListener");
        new C20237h(phoneMasks, interfaceC5621k.getEditText(), textListener);
    }
}
