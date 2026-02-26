package p379l1;

import android.media.MediaCodec;
import androidx.camera.core.C1149l1;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p351k1.AbstractC17630b;

/* renamed from: l1.f */
/* loaded from: classes3.dex */
public class C18833f {

    /* renamed from: a */
    public final boolean f54912a;

    public C18833f() {
        this.f54912a = AbstractC17630b.m57508b(SurfaceOrderQuirk.class) != null;
    }

    /* renamed from: a */
    public static /* synthetic */ int m60531a(C18833f c18833f, SessionConfig.AbstractC1002f abstractC1002f, SessionConfig.AbstractC1002f abstractC1002f2) {
        c18833f.getClass();
        return c18833f.m60532b(abstractC1002f.mo4012f()) - c18833f.m60532b(abstractC1002f2.mo4012f());
    }

    /* renamed from: b */
    public final int m60532b(DeferrableSurface deferrableSurface) {
        if (deferrableSurface.m3912g() == MediaCodec.class) {
            return 2;
        }
        return deferrableSurface.m3912g() == C1149l1.class ? 0 : 1;
    }

    /* renamed from: c */
    public void m60533c(List list) {
        if (this.f54912a) {
            Collections.sort(list, new Comparator() { // from class: l1.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C18833f.m60531a(this.f54911a, (SessionConfig.AbstractC1002f) obj, (SessionConfig.AbstractC1002f) obj2);
                }
            });
        }
    }
}
