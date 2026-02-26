package androidx.camera.video;

import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.camera.core.impl.utils.C1097d;
import androidx.camera.video.AbstractC1324j;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p405m1.AbstractC19013c;
import p694w1.AbstractC22624f;

/* renamed from: androidx.camera.video.h */
/* loaded from: classes3.dex */
public class C1252h {

    /* renamed from: a */
    public final Map f4349a = new LinkedHashMap();

    /* renamed from: b */
    public final TreeMap f4350b = new TreeMap(new C1097d());

    /* renamed from: c */
    public final AbstractC22624f f4351c;

    /* renamed from: d */
    public final AbstractC22624f f4352d;

    public C1252h(InterfaceC1131y0 interfaceC1131y0) {
        for (AbstractC1324j abstractC1324j : AbstractC1324j.m5191b()) {
            EncoderProfilesProxy encoderProfilesProxyM4982d = m4982d(abstractC1324j, interfaceC1131y0);
            if (encoderProfilesProxyM4982d != null) {
                AbstractC0967c1.m3806a("CapabilitiesByQuality", "profiles = " + encoderProfilesProxyM4982d);
                AbstractC22624f abstractC22624fM4985g = m4985g(encoderProfilesProxyM4982d);
                if (abstractC22624fM4985g == null) {
                    AbstractC0967c1.m3817l("CapabilitiesByQuality", "EncoderProfiles of quality " + abstractC1324j + " has no video validated profiles.");
                } else {
                    EncoderProfilesProxy.VideoProfileProxy videoProfileProxyMo72015h = abstractC22624fM4985g.mo72015h();
                    this.f4350b.put(new Size(videoProfileProxyMo72015h.mo3942k(), videoProfileProxyMo72015h.mo3939h()), abstractC1324j);
                    this.f4349a.put(abstractC1324j, abstractC22624fM4985g);
                }
            }
        }
        if (this.f4349a.isEmpty()) {
            AbstractC0967c1.m3808c("CapabilitiesByQuality", "No supported EncoderProfiles");
            this.f4352d = null;
            this.f4351c = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.f4349a.values());
            this.f4351c = (AbstractC22624f) arrayDeque.peekFirst();
            this.f4352d = (AbstractC22624f) arrayDeque.peekLast();
        }
    }

    /* renamed from: a */
    public static void m4979a(AbstractC1324j abstractC1324j) {
        AbstractC1614i.m7163b(AbstractC1324j.m5190a(abstractC1324j), "Unknown quality: " + abstractC1324j);
    }

    /* renamed from: b */
    public AbstractC22624f m4980b(Size size) {
        AbstractC1324j abstractC1324jM4981c = m4981c(size);
        AbstractC0967c1.m3806a("CapabilitiesByQuality", "Using supported quality of " + abstractC1324jM4981c + " for size " + size);
        if (abstractC1324jM4981c == AbstractC1324j.f4545g) {
            return null;
        }
        AbstractC22624f abstractC22624fM4983e = m4983e(abstractC1324jM4981c);
        if (abstractC22624fM4983e != null) {
            return abstractC22624fM4983e;
        }
        throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
    }

    /* renamed from: c */
    public AbstractC1324j m4981c(Size size) {
        AbstractC1324j abstractC1324j = (AbstractC1324j) AbstractC19013c.m60977a(size, this.f4350b);
        return abstractC1324j != null ? abstractC1324j : AbstractC1324j.f4545g;
    }

    /* renamed from: d */
    public final EncoderProfilesProxy m4982d(AbstractC1324j abstractC1324j, InterfaceC1131y0 interfaceC1131y0) {
        AbstractC1614i.m7171j(abstractC1324j instanceof AbstractC1324j.b, "Currently only support ConstantQuality");
        return interfaceC1131y0.mo139b(((AbstractC1324j.b) abstractC1324j).mo4965e());
    }

    /* renamed from: e */
    public AbstractC22624f m4983e(AbstractC1324j abstractC1324j) {
        m4979a(abstractC1324j);
        return abstractC1324j == AbstractC1324j.f4544f ? this.f4351c : abstractC1324j == AbstractC1324j.f4543e ? this.f4352d : (AbstractC22624f) this.f4349a.get(abstractC1324j);
    }

    /* renamed from: f */
    public List m4984f() {
        return new ArrayList(this.f4349a.keySet());
    }

    /* renamed from: g */
    public final AbstractC22624f m4985g(EncoderProfilesProxy encoderProfilesProxy) {
        if (encoderProfilesProxy.mo3922b().isEmpty()) {
            return null;
        }
        return AbstractC22624f.m72039f(encoderProfilesProxy);
    }
}
