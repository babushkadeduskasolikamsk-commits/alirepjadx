package p669v6;

import com.airbnb.lottie.AbstractC3973d;
import com.airbnb.lottie.InterfaceC3988k0;
import java.util.HashSet;
import java.util.Set;

/* renamed from: v6.c */
/* loaded from: classes3.dex */
public class C22410c implements InterfaceC3988k0 {

    /* renamed from: a */
    public static final Set f66589a = new HashSet();

    @Override // com.airbnb.lottie.InterfaceC3988k0
    /* renamed from: a */
    public void mo16713a(String str, Throwable th2) {
        Set set = f66589a;
        if (set.contains(str)) {
            return;
        }
        set.add(str);
    }

    /* renamed from: b */
    public void m71475b(String str, Throwable th2) {
        boolean z11 = AbstractC3973d.f13420a;
    }

    @Override // com.airbnb.lottie.InterfaceC3988k0
    public void debug(String str) {
        m71475b(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC3988k0
    public void error(String str, Throwable th2) {
        boolean z11 = AbstractC3973d.f13420a;
    }

    @Override // com.airbnb.lottie.InterfaceC3988k0
    public void warning(String str) {
        mo16713a(str, null);
    }
}
