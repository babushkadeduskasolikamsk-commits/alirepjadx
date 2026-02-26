package p694w1;

import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1131y0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p801z1.AbstractC23296b;

/* renamed from: w1.d */
/* loaded from: classes3.dex */
public class C22622d implements InterfaceC1131y0 {

    /* renamed from: c */
    public final InterfaceC1131y0 f67247c;

    /* renamed from: d */
    public final DynamicRange f67248d;

    /* renamed from: e */
    public final Map f67249e = new HashMap();

    public C22622d(InterfaceC1131y0 interfaceC1131y0, DynamicRange dynamicRange) {
        this.f67247c = interfaceC1131y0;
        this.f67248d = dynamicRange;
    }

    /* renamed from: c */
    public static EncoderProfilesProxy m72028c(EncoderProfilesProxy encoderProfilesProxy, DynamicRange dynamicRange) {
        if (encoderProfilesProxy == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (EncoderProfilesProxy.VideoProfileProxy videoProfileProxy : encoderProfilesProxy.mo3922b()) {
            if (AbstractC23296b.m73689f(videoProfileProxy, dynamicRange)) {
                arrayList.add(videoProfileProxy);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return EncoderProfilesProxy.AbstractC0995a.m3943e(encoderProfilesProxy.mo3921a(), encoderProfilesProxy.mo3923c(), encoderProfilesProxy.mo3924d(), arrayList);
    }

    /* renamed from: d */
    private EncoderProfilesProxy m72029d(int i11) {
        if (this.f67249e.containsKey(Integer.valueOf(i11))) {
            return (EncoderProfilesProxy) this.f67249e.get(Integer.valueOf(i11));
        }
        if (!this.f67247c.mo138a(i11)) {
            return null;
        }
        EncoderProfilesProxy encoderProfilesProxyM72028c = m72028c(this.f67247c.mo139b(i11), this.f67248d);
        this.f67249e.put(Integer.valueOf(i11), encoderProfilesProxyM72028c);
        return encoderProfilesProxyM72028c;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: a */
    public boolean mo138a(int i11) {
        return this.f67247c.mo138a(i11) && m72029d(i11) != null;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: b */
    public EncoderProfilesProxy mo139b(int i11) {
        return m72029d(i11);
    }
}
