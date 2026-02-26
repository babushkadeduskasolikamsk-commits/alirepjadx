package p479p;

import java.lang.ref.WeakReference;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.InterfaceC13869b;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;

/* renamed from: p.b */
/* loaded from: classes3.dex */
public class C19996b implements InterfaceC13869b {

    /* renamed from: a */
    public WeakReference f58715a;

    public C19996b(InterfaceC17370c interfaceC17370c) {
        this.f58715a = new WeakReference(interfaceC17370c);
    }

    @Override // p142d0.InterfaceC13869b
    public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
        WeakReference weakReference;
        try {
            if (i11 == 3006) {
                WeakReference weakReference2 = this.f58715a;
                if (weakReference2 == null) {
                    return null;
                }
                InterfaceC17370c interfaceC17370c = (InterfaceC17370c) weakReference2.get();
                if (interfaceC17370c == null) {
                    if (!AbstractC14671l.m51726h()) {
                        return null;
                    }
                    AbstractC14671l.m51727i("WVJsPatchListener", "WVJsPatchListener is free");
                    return null;
                }
                interfaceC17370c.fireEvent((String) objArr[0], (String) objArr[1]);
            } else {
                if (i11 != 3014 || (weakReference = this.f58715a) == null) {
                    return null;
                }
                InterfaceC17370c interfaceC17370c2 = (InterfaceC17370c) weakReference.get();
                if (interfaceC17370c2 == null) {
                    if (!AbstractC14671l.m51726h()) {
                        return null;
                    }
                    AbstractC14671l.m51727i("WVJsPatchListener", "WVJsPatchListener is free");
                    return null;
                }
                interfaceC17370c2.fireEvent("WV.Event.APP.TakeScreenshot", "{}");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
