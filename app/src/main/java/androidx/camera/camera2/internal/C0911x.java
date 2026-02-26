package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.camera.camera2.internal.compat.C0751m0;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.concurrent.CameraCoordinator;
import androidx.camera.core.impl.AbstractC1044j0;
import androidx.camera.core.impl.C1040i0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.InterfaceC1134z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p143d1.C13943a;

/* renamed from: androidx.camera.camera2.internal.x */
/* loaded from: classes3.dex */
public final class C0911x implements InterfaceC1134z {

    /* renamed from: a */
    public final Context f3202a;

    /* renamed from: b */
    public final CameraCoordinator f3203b;

    /* renamed from: c */
    public final AbstractC1044j0 f3204c;

    /* renamed from: d */
    public final C1040i0 f3205d;

    /* renamed from: e */
    public final C0751m0 f3206e;

    /* renamed from: f */
    public final List f3207f;

    /* renamed from: g */
    public final C0795f3 f3208g;

    /* renamed from: h */
    public final long f3209h;

    /* renamed from: i */
    public final Map f3210i = new HashMap();

    public C0911x(Context context, AbstractC1044j0 abstractC1044j0, CameraSelector cameraSelector, long j11) {
        this.f3202a = context;
        this.f3204c = abstractC1044j0;
        C0751m0 c0751m0M2823b = C0751m0.m2823b(context, abstractC1044j0.mo4053c());
        this.f3206e = c0751m0M2823b;
        this.f3208g = C0795f3.m3066c(context);
        this.f3207f = m3409e(AbstractC0843m2.m3212b(this, cameraSelector));
        C13943a c13943a = new C13943a(c0751m0M2823b);
        this.f3203b = c13943a;
        C1040i0 c1040i0 = new C1040i0(c13943a, 1);
        this.f3205d = c1040i0;
        c13943a.mo3821c(c1040i0);
        this.f3209h = j11;
    }

    @Override // androidx.camera.core.impl.InterfaceC1134z
    /* renamed from: a */
    public CameraInternal mo3405a(String str) {
        if (this.f3207f.contains(str)) {
            return new Camera2CameraImpl(this.f3202a, this.f3206e, str, m3410f(str), this.f3203b, this.f3205d, this.f3204c.mo4052b(), this.f3204c.mo4053c(), this.f3208g, this.f3209h);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @Override // androidx.camera.core.impl.InterfaceC1134z
    /* renamed from: b */
    public Set mo3406b() {
        return new LinkedHashSet(this.f3207f);
    }

    @Override // androidx.camera.core.impl.InterfaceC1134z
    /* renamed from: d */
    public CameraCoordinator mo3408d() {
        return this.f3203b;
    }

    /* renamed from: e */
    public final List m3409e(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.equals("0") || str.equals("1")) {
                arrayList.add(str);
            } else if (AbstractC0836l2.m3208a(this.f3206e, str)) {
                arrayList.add(str);
            } else {
                AbstractC0967c1.m3806a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public C0882s0 m3410f(String str) throws CameraUnavailableException {
        try {
            C0882s0 c0882s0 = (C0882s0) this.f3210i.get(str);
            if (c0882s0 != null) {
                return c0882s0;
            }
            C0882s0 c0882s02 = new C0882s0(str, this.f3206e);
            this.f3210i.put(str, c0882s02);
            return c0882s02;
        } catch (CameraAccessExceptionCompat e11) {
            throw AbstractC0857o2.m3227a(e11);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1134z
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C0751m0 mo3407c() {
        return this.f3206e;
    }
}
