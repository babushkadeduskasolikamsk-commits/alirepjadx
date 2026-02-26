package p047c1;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.Iterator;
import java.util.List;

/* renamed from: c1.i */
/* loaded from: classes3.dex */
public class C3509i {

    /* renamed from: a */
    public final boolean f12178a;

    /* renamed from: b */
    public final boolean f12179b;

    /* renamed from: c */
    public final boolean f12180c;

    public C3509i(C1034g2 c1034g2, C1034g2 c1034g22) {
        this.f12178a = c1034g22.m4099a(TextureViewIsClosedQuirk.class);
        this.f12179b = c1034g2.m4099a(PreviewOrientationIncorrectQuirk.class);
        this.f12180c = c1034g2.m4099a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    /* renamed from: a */
    public void m15477a(List list) {
        if (!m15478b() || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((DeferrableSurface) it.next()).mo3909d();
        }
        AbstractC0967c1.m3806a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    /* renamed from: b */
    public boolean m15478b() {
        return this.f12178a || this.f12179b || this.f12180c;
    }
}
