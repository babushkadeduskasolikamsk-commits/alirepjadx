package androidx.camera.camera2.internal;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Size;
import androidx.camera.camera2.internal.compat.C0751m0;
import androidx.camera.core.impl.InterfaceC1130y;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.core.util.AbstractC1614i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.camera.camera2.internal.e2 */
/* loaded from: classes3.dex */
public final class C0787e2 implements InterfaceC1130y {

    /* renamed from: a */
    public final Map f2855a;

    /* renamed from: b */
    public final InterfaceC0791f f2856b;

    /* renamed from: androidx.camera.camera2.internal.e2$a */
    public class a implements InterfaceC0791f {
        @Override // androidx.camera.camera2.internal.InterfaceC0791f
        /* renamed from: a */
        public CamcorderProfile mo2657a(int i11, int i12) {
            return CamcorderProfile.get(i11, i12);
        }

        @Override // androidx.camera.camera2.internal.InterfaceC0791f
        /* renamed from: b */
        public boolean mo2658b(int i11, int i12) {
            return CamcorderProfile.hasProfile(i11, i12);
        }
    }

    public C0787e2(Context context, Object obj, Set set) {
        this(context, new a(), obj, set);
    }

    @Override // androidx.camera.core.impl.InterfaceC1130y
    /* renamed from: a */
    public Pair mo3040a(int i11, String str, List list, Map map, boolean z11, boolean z12) {
        AbstractC1614i.m7163b(!map.isEmpty(), "No new use cases to be bound.");
        C0803g4 c0803g4 = (C0803g4) this.f2855a.get(str);
        if (c0803g4 != null) {
            return c0803g4.m3094A(i11, list, map, z11, z12);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }

    @Override // androidx.camera.core.impl.InterfaceC1130y
    /* renamed from: b */
    public SurfaceConfig mo3041b(int i11, String str, int i12, Size size) {
        C0803g4 c0803g4 = (C0803g4) this.f2855a.get(str);
        if (c0803g4 != null) {
            return c0803g4.m3104M(i11, i12, size);
        }
        return null;
    }

    /* renamed from: c */
    public final void m3042c(Context context, C0751m0 c0751m0, Set set) {
        AbstractC1614i.m7168g(context);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            this.f2855a.put(str, new C0803g4(context, str, c0751m0, this.f2856b));
        }
    }

    public C0787e2(Context context, InterfaceC0791f interfaceC0791f, Object obj, Set set) {
        this.f2855a = new HashMap();
        AbstractC1614i.m7168g(interfaceC0791f);
        this.f2856b = interfaceC0791f;
        m3042c(context, obj instanceof C0751m0 ? (C0751m0) obj : C0751m0.m2822a(context), set);
    }
}
