package p694w1;

import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: w1.f */
/* loaded from: classes3.dex */
public abstract class AbstractC22624f implements EncoderProfilesProxy {
    /* renamed from: e */
    public static AbstractC22624f m72038e(int i11, int i12, List list, List list2) {
        AbstractC1614i.m7163b(!list2.isEmpty(), "Should contain at least one VideoProfile.");
        return new C22619a(i11, i12, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(list2)), !list.isEmpty() ? (EncoderProfilesProxy.AudioProfileProxy) list.get(0) : null, (EncoderProfilesProxy.VideoProfileProxy) list2.get(0));
    }

    /* renamed from: f */
    public static AbstractC22624f m72039f(EncoderProfilesProxy encoderProfilesProxy) {
        return m72038e(encoderProfilesProxy.mo3921a(), encoderProfilesProxy.mo3923c(), encoderProfilesProxy.mo3924d(), encoderProfilesProxy.mo3922b());
    }

    /* renamed from: g */
    public abstract EncoderProfilesProxy.AudioProfileProxy mo72014g();

    /* renamed from: h */
    public abstract EncoderProfilesProxy.VideoProfileProxy mo72015h();
}
