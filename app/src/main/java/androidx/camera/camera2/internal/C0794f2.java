package androidx.camera.camera2.internal;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1131y0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p029b1.AbstractC3237d;
import p236g1.AbstractC14675a;

/* renamed from: androidx.camera.camera2.internal.f2 */
/* loaded from: classes3.dex */
public class C0794f2 implements InterfaceC1131y0 {

    /* renamed from: c */
    public final boolean f2871c;

    /* renamed from: d */
    public final String f2872d;

    /* renamed from: e */
    public final int f2873e;

    /* renamed from: f */
    public final Map f2874f = new HashMap();

    /* renamed from: g */
    public final C1034g2 f2875g;

    /* renamed from: androidx.camera.camera2.internal.f2$a */
    public static class a {
        /* renamed from: a */
        public static EncoderProfiles m3065a(String str, int i11) {
            return CamcorderProfile.getAll(str, i11);
        }
    }

    public C0794f2(String str, C1034g2 c1034g2) throws NumberFormatException {
        boolean z11;
        int i11;
        this.f2872d = str;
        try {
            i11 = Integer.parseInt(str);
            z11 = true;
        } catch (NumberFormatException unused) {
            AbstractC0967c1.m3817l("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z11 = false;
            i11 = -1;
        }
        this.f2871c = z11;
        this.f2873e = i11;
        this.f2875g = c1034g2;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: a */
    public boolean mo138a(int i11) {
        return this.f2871c && mo139b(i11) != null;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: b */
    public EncoderProfilesProxy mo139b(int i11) {
        EncoderProfilesProxy encoderProfilesProxyM3062e = null;
        if (!this.f2871c || !CamcorderProfile.hasProfile(this.f2873e, i11)) {
            return null;
        }
        if (this.f2874f.containsKey(Integer.valueOf(i11))) {
            return (EncoderProfilesProxy) this.f2874f.get(Integer.valueOf(i11));
        }
        EncoderProfilesProxy encoderProfilesProxyM3063f = m3063f(i11);
        if (encoderProfilesProxyM3063f == null || m3064g(encoderProfilesProxyM3063f)) {
            encoderProfilesProxyM3062e = encoderProfilesProxyM3063f;
        } else if (i11 == 1) {
            encoderProfilesProxyM3062e = m3061d();
        } else if (i11 == 0) {
            encoderProfilesProxyM3062e = m3062e();
        }
        this.f2874f.put(Integer.valueOf(i11), encoderProfilesProxyM3062e);
        return encoderProfilesProxyM3062e;
    }

    /* renamed from: c */
    public final EncoderProfilesProxy m3060c(int i11) {
        CamcorderProfile camcorderProfile;
        try {
            camcorderProfile = CamcorderProfile.get(this.f2873e, i11);
        } catch (RuntimeException e11) {
            AbstractC0967c1.m3818m("Camera2EncoderProfilesProvider", "Unable to get CamcorderProfile by quality: " + i11, e11);
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return AbstractC14675a.m51761a(camcorderProfile);
        }
        return null;
    }

    /* renamed from: d */
    public final EncoderProfilesProxy m3061d() {
        Iterator it = InterfaceC1131y0.f3938b.iterator();
        while (it.hasNext()) {
            EncoderProfilesProxy encoderProfilesProxyMo139b = mo139b(((Integer) it.next()).intValue());
            if (encoderProfilesProxyMo139b != null) {
                return encoderProfilesProxyMo139b;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final EncoderProfilesProxy m3062e() {
        for (int size = InterfaceC1131y0.f3938b.size() - 1; size >= 0; size--) {
            EncoderProfilesProxy encoderProfilesProxyMo139b = mo139b(size);
            if (encoderProfilesProxyMo139b != null) {
                return encoderProfilesProxyMo139b;
            }
        }
        return null;
    }

    /* renamed from: f */
    public final EncoderProfilesProxy m3063f(int i11) {
        if (Build.VERSION.SDK_INT >= 31) {
            EncoderProfiles encoderProfilesM3065a = a.m3065a(this.f2872d, i11);
            if (encoderProfilesM3065a == null) {
                return null;
            }
            if (AbstractC3237d.m14898b(InvalidVideoProfilesQuirk.class) != null) {
                AbstractC0967c1.m3806a("Camera2EncoderProfilesProvider", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
            } else {
                try {
                    return AbstractC14675a.m51762b(encoderProfilesM3065a);
                } catch (NullPointerException e11) {
                    AbstractC0967c1.m3818m("Camera2EncoderProfilesProvider", "Failed to create EncoderProfilesProxy, EncoderProfiles might  contain invalid video profiles. Use CamcorderProfile instead.", e11);
                }
            }
        }
        return m3060c(i11);
    }

    /* renamed from: g */
    public final boolean m3064g(EncoderProfilesProxy encoderProfilesProxy) {
        CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.f2875g.m4100b(CamcorderProfileResolutionQuirk.class);
        if (camcorderProfileResolutionQuirk == null) {
            return true;
        }
        List listMo3922b = encoderProfilesProxy.mo3922b();
        if (listMo3922b.isEmpty()) {
            return true;
        }
        EncoderProfilesProxy.VideoProfileProxy videoProfileProxy = (EncoderProfilesProxy.VideoProfileProxy) listMo3922b.get(0);
        return camcorderProfileResolutionQuirk.m2874d().contains(new Size(videoProfileProxy.mo3942k(), videoProfileProxy.mo3939h()));
    }
}
