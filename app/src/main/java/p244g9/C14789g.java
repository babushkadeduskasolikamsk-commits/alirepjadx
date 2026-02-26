package p244g9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: g9.g */
/* loaded from: classes4.dex */
public class C14789g {

    /* renamed from: b */
    public static InterfaceC14790h f43736b;

    /* renamed from: a */
    public List f43737a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    public void m51966a(InterfaceC14790h interfaceC14790h) {
        this.f43737a.add(interfaceC14790h);
    }

    public void onEvent(C14788f c14788f) {
        InterfaceC14790h interfaceC14790h = f43736b;
        if (interfaceC14790h != null) {
            interfaceC14790h.onEvent(c14788f);
        }
        for (int i11 = 0; i11 < this.f43737a.size(); i11++) {
            ((InterfaceC14790h) this.f43737a.get(i11)).onEvent(c14788f);
        }
    }
}
