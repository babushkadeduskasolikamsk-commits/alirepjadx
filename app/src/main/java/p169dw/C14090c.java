package p169dw;

import android.os.Bundle;
import aw.InterfaceC3103a;
import p722wv.InterfaceC22837a;

/* renamed from: dw.c */
/* loaded from: classes4.dex */
public class C14090c implements InterfaceC3103a {
    @Override // aw.InterfaceC3103a
    /* renamed from: a */
    public boolean mo14460a(int i11, Bundle bundle, InterfaceC22837a interfaceC22837a) {
        if (bundle != null && interfaceC22837a != null) {
            if (i11 == 3) {
                C14088a c14088a = new C14088a(bundle);
                if (!c14088a.checkArgs()) {
                    return false;
                }
                interfaceC22837a.mo18884Q0(c14088a);
                return true;
            }
            if (i11 == 4) {
                C14089b c14089b = new C14089b(bundle);
                if (c14089b.checkArgs()) {
                    interfaceC22837a.mo18885T(c14089b);
                    return true;
                }
            }
        }
        return false;
    }
}
