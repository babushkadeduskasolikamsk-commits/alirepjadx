package s30;

import android.os.Bundle;
import java.util.Locale;
import p30.InterfaceC20048a;
import t30.C21734g;
import u30.InterfaceC21989b;

/* renamed from: s30.e */
/* loaded from: classes.dex */
public class C21411e implements InterfaceC20048a.b {

    /* renamed from: a */
    public InterfaceC21989b f63399a;

    /* renamed from: b */
    public InterfaceC21989b f63400b;

    /* renamed from: b */
    public static void m68732b(InterfaceC21989b interfaceC21989b, String str, Bundle bundle) {
        if (interfaceC21989b == null) {
            return;
        }
        interfaceC21989b.onEvent(str, bundle);
    }

    @Override // p30.InterfaceC20048a.b
    /* renamed from: a */
    public void mo64340a(int i11, Bundle bundle) {
        String string;
        C21734g.m69545f().m69553i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i11), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        m68733c(string, bundle2);
    }

    /* renamed from: c */
    public final void m68733c(String str, Bundle bundle) {
        m68732b("clx".equals(bundle.getString("_o")) ? this.f63399a : this.f63400b, str, bundle);
    }

    /* renamed from: d */
    public void m68734d(InterfaceC21989b interfaceC21989b) {
        this.f63400b = interfaceC21989b;
    }

    /* renamed from: e */
    public void m68735e(InterfaceC21989b interfaceC21989b) {
        this.f63399a = interfaceC21989b;
    }
}
