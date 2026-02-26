package com.bumptech.glide.request;

import com.bumptech.glide.load.engine.AbstractC8354h;
import p197ev.InterfaceC14298b;

/* renamed from: com.bumptech.glide.request.g */
/* loaded from: classes.dex */
public class C8448g extends AbstractC8442a {

    /* renamed from: A */
    public static C8448g f26117A;

    /* renamed from: B */
    public static C8448g f26118B;

    /* renamed from: C */
    public static C8448g f26119C;

    /* renamed from: A0 */
    public static C8448g m31917A0(Class cls) {
        return (C8448g) new C8448g().mo31871h(cls);
    }

    /* renamed from: B0 */
    public static C8448g m31918B0(AbstractC8354h abstractC8354h) {
        return (C8448g) new C8448g().mo31874j(abstractC8354h);
    }

    /* renamed from: C0 */
    public static C8448g m31919C0(InterfaceC14298b interfaceC14298b) {
        return (C8448g) new C8448g().mo31886p0(interfaceC14298b);
    }

    /* renamed from: D0 */
    public static C8448g m31920D0(boolean z11) {
        if (z11) {
            if (f26117A == null) {
                f26117A = (C8448g) ((C8448g) new C8448g().mo31890r0(true)).mo31864c();
            }
            return f26117A;
        }
        if (f26118B == null) {
            f26118B = (C8448g) ((C8448g) new C8448g().mo31890r0(false)).mo31864c();
        }
        return f26118B;
    }

    /* renamed from: z0 */
    public static C8448g m31921z0() {
        if (f26119C == null) {
            f26119C = (C8448g) ((C8448g) new C8448g().mo31867e()).mo31864c();
        }
        return f26119C;
    }

    @Override // com.bumptech.glide.request.AbstractC8442a
    public boolean equals(Object obj) {
        return (obj instanceof C8448g) && super.equals(obj);
    }

    @Override // com.bumptech.glide.request.AbstractC8442a
    public int hashCode() {
        return super.hashCode();
    }
}
