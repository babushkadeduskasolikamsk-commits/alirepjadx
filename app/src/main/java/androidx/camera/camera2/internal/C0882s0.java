package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Size;
import androidx.camera.camera2.internal.compat.C0751m0;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraState;
import androidx.camera.core.impl.AbstractC1007a0;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.impl.utils.AbstractC1096c;
import androidx.core.util.AbstractC1614i;
import androidx.view.AbstractC2137a0;
import androidx.view.InterfaceC2143d0;
import androidx.view.LiveData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import p005a1.C0046f;
import p029b1.AbstractC3234a;
import p174e1.C14115h;

/* renamed from: androidx.camera.camera2.internal.s0 */
/* loaded from: classes3.dex */
public final class C0882s0 implements InterfaceC1012b0 {

    /* renamed from: a */
    public final String f3091a;

    /* renamed from: b */
    public final C0776z f3092b;

    /* renamed from: c */
    public final C14115h f3093c;

    /* renamed from: e */
    public C0899v f3095e;

    /* renamed from: h */
    public final a f3098h;

    /* renamed from: j */
    public final C1034g2 f3100j;

    /* renamed from: k */
    public final InterfaceC1131y0 f3101k;

    /* renamed from: l */
    public final C0751m0 f3102l;

    /* renamed from: d */
    public final Object f3094d = new Object();

    /* renamed from: f */
    public a f3096f = null;

    /* renamed from: g */
    public a f3097g = null;

    /* renamed from: i */
    public List f3099i = null;

    /* renamed from: androidx.camera.camera2.internal.s0$a */
    public static class a extends AbstractC2137a0 {

        /* renamed from: m */
        public LiveData f3103m;

        /* renamed from: n */
        public final Object f3104n;

        public a(Object obj) {
            this.f3104n = obj;
        }

        @Override // androidx.view.LiveData
        /* renamed from: f */
        public Object mo3271f() {
            LiveData liveData = this.f3103m;
            return liveData == null ? this.f3104n : liveData.mo3271f();
        }

        @Override // androidx.view.AbstractC2137a0
        /* renamed from: p */
        public void mo3272p(LiveData liveData, InterfaceC2143d0 interfaceC2143d0) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: r */
        public void m3273r(LiveData liveData) {
            LiveData liveData2 = this.f3103m;
            if (liveData2 != null) {
                super.m10317q(liveData2);
            }
            this.f3103m = liveData;
            super.mo3272p(liveData, new InterfaceC2143d0() { // from class: androidx.camera.camera2.internal.r0
                @Override // androidx.view.InterfaceC2143d0
                /* renamed from: a */
                public final void mo3238a(Object obj) {
                    this.f3075a.mo10283o(obj);
                }
            });
        }
    }

    public C0882s0(String str, C0751m0 c0751m0) {
        String str2 = (String) AbstractC1614i.m7168g(str);
        this.f3091a = str2;
        this.f3102l = c0751m0;
        C0776z c0776zM2824c = c0751m0.m2824c(str2);
        this.f3092b = c0776zM2824c;
        this.f3093c = new C14115h(this);
        C1034g2 c1034g2M14894a = AbstractC3234a.m14894a(str, c0776zM2824c);
        this.f3100j = c1034g2M14894a;
        this.f3101k = new C0794f2(str, c1034g2M14894a);
        this.f3098h = new a(CameraState.m3495a(CameraState.Type.CLOSED));
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: a */
    public int mo3246a() {
        return mo3260o(0);
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: b */
    public Set mo3247b() {
        return C0046f.m94a(this.f3092b).m97c();
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: c */
    public String mo3248c() {
        return this.f3091a;
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: d */
    public void mo3249d(Executor executor, AbstractC1059n abstractC1059n) {
        synchronized (this.f3094d) {
            try {
                C0899v c0899v = this.f3095e;
                if (c0899v != null) {
                    c0899v.m3297A(executor, abstractC1059n);
                    return;
                }
                if (this.f3099i == null) {
                    this.f3099i = new ArrayList();
                }
                this.f3099i.add(new Pair(abstractC1059n, executor));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: e */
    public int mo3250e() {
        Integer num = (Integer) this.f3092b.m3007a(CameraCharacteristics.LENS_FACING);
        AbstractC1614i.m7163b(num != null, "Unable to get the lens facing of the camera.");
        return AbstractC0927z3.m3487a(num.intValue());
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: f */
    public List mo3251f(int i11) {
        Size[] sizeArrM2993a = this.f3092b.m3008b().m2993a(i11);
        return sizeArrM2993a != null ? Arrays.asList(sizeArrM2993a) : Collections.EMPTY_LIST;
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: g */
    public C1034g2 mo3252g() {
        return this.f3100j;
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: h */
    public List mo3253h(int i11) {
        Size[] sizeArrM2995c = this.f3092b.m3008b().m2995c(i11);
        return sizeArrM2995c != null ? Arrays.asList(sizeArrM2995c) : Collections.EMPTY_LIST;
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: i */
    public void mo3254i(AbstractC1059n abstractC1059n) {
        synchronized (this.f3094d) {
            try {
                C0899v c0899v = this.f3095e;
                if (c0899v != null) {
                    c0899v.m3323b0(abstractC1059n);
                    return;
                }
                List list = this.f3099i;
                if (list == null) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == abstractC1059n) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: j */
    public boolean mo3255j() {
        int[] iArr = (int[]) this.f3092b.m3007a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: k */
    public LiveData mo3256k() {
        synchronized (this.f3094d) {
            try {
                C0899v c0899v = this.f3095e;
                if (c0899v == null) {
                    if (this.f3096f == null) {
                        this.f3096f = new a(0);
                    }
                    return this.f3096f;
                }
                a aVar = this.f3096f;
                if (aVar != null) {
                    return aVar;
                }
                return c0899v.m3312Q().m3430f();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: l */
    public /* synthetic */ InterfaceC1012b0 mo3257l() {
        return AbstractC1007a0.m4046a(this);
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: m */
    public Timebase mo3258m() {
        Integer num = (Integer) this.f3092b.m3007a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        AbstractC1614i.m7168g(num);
        return num.intValue() != 1 ? Timebase.UPTIME : Timebase.REALTIME;
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: n */
    public String mo3259n() {
        return m3266u() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: o */
    public int mo3260o(int i11) {
        return AbstractC1096c.m4320a(AbstractC1096c.m4321b(i11), m3265t(), 1 == mo3250e());
    }

    @Override // androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: p */
    public InterfaceC1131y0 mo3261p() {
        return this.f3101k;
    }

    @Override // androidx.camera.core.CameraInfo
    /* renamed from: q */
    public LiveData mo3262q() {
        synchronized (this.f3094d) {
            try {
                C0899v c0899v = this.f3095e;
                if (c0899v == null) {
                    if (this.f3097g == null) {
                        this.f3097g = new a(C0804g5.m3136h(this.f3092b));
                    }
                    return this.f3097g;
                }
                a aVar = this.f3097g;
                if (aVar != null) {
                    return aVar;
                }
                return c0899v.m3314S().m3141j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public C14115h m3263r() {
        return this.f3093c;
    }

    /* renamed from: s */
    public C0776z m3264s() {
        return this.f3092b;
    }

    /* renamed from: t */
    public int m3265t() {
        Integer num = (Integer) this.f3092b.m3007a(CameraCharacteristics.SENSOR_ORIENTATION);
        AbstractC1614i.m7168g(num);
        return num.intValue();
    }

    /* renamed from: u */
    public int m3266u() {
        Integer num = (Integer) this.f3092b.m3007a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        AbstractC1614i.m7168g(num);
        return num.intValue();
    }

    /* renamed from: v */
    public void m3267v(C0899v c0899v) {
        synchronized (this.f3094d) {
            try {
                this.f3095e = c0899v;
                a aVar = this.f3097g;
                if (aVar != null) {
                    aVar.m3273r(c0899v.m3314S().m3141j());
                }
                a aVar2 = this.f3096f;
                if (aVar2 != null) {
                    aVar2.m3273r(this.f3095e.m3312Q().m3430f());
                }
                List<Pair> list = this.f3099i;
                if (list != null) {
                    for (Pair pair : list) {
                        this.f3095e.m3297A((Executor) pair.second, (AbstractC1059n) pair.first);
                    }
                    this.f3099i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m3268w();
    }

    /* renamed from: w */
    public final void m3268w() {
        m3269x();
    }

    /* renamed from: x */
    public final void m3269x() {
        String str;
        int iM3266u = m3266u();
        if (iM3266u == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iM3266u == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iM3266u == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iM3266u == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iM3266u != 4) {
            str = "Unknown value: " + iM3266u;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        AbstractC0967c1.m3810e("Camera2CameraInfo", "Device Level: " + str);
    }

    /* renamed from: y */
    public void m3270y(LiveData liveData) {
        this.f3098h.m3273r(liveData);
    }
}
