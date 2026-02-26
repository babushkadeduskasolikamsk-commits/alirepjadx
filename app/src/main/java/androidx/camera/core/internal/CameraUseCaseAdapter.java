package androidx.camera.core.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.C0963b1;
import androidx.camera.core.C1149l1;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC1147l;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.UseCase;
import androidx.camera.core.ViewPort;
import androidx.camera.core.concurrent.CameraCoordinator;
import androidx.camera.core.impl.AbstractC1006a;
import androidx.camera.core.impl.AbstractC1021d1;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1014b2;
import androidx.camera.core.impl.C1029f1;
import androidx.camera.core.impl.C1050k2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1130y;
import androidx.camera.core.impl.RestrictedCameraInfo;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import p285i1.AbstractC15251o;
import p285i1.C15245i;
import p285i1.InterfaceC15248l;
import p315j$.util.Objects;
import p540r1.C20593f;

/* loaded from: classes3.dex */
public final class CameraUseCaseAdapter implements InterfaceC1147l {

    /* renamed from: a */
    public final CameraInternal f3950a;

    /* renamed from: b */
    public final CameraInternal f3951b;

    /* renamed from: c */
    public final InterfaceC1130y f3952c;

    /* renamed from: d */
    public final UseCaseConfigFactory f3953d;

    /* renamed from: e */
    public final AbstractC1138a f3954e;

    /* renamed from: h */
    public final CameraCoordinator f3957h;

    /* renamed from: i */
    public ViewPort f3958i;

    /* renamed from: k */
    public final CameraConfig f3960k;

    /* renamed from: o */
    public UseCase f3964o;

    /* renamed from: p */
    public C20593f f3965p;

    /* renamed from: q */
    public final C1050k2 f3966q;

    /* renamed from: r */
    public final RestrictedCameraInfo f3967r;

    /* renamed from: s */
    public final RestrictedCameraInfo f3968s;

    /* renamed from: t */
    public final C0963b1 f3969t;

    /* renamed from: u */
    public final C0963b1 f3970u;

    /* renamed from: f */
    public final List f3955f = new ArrayList();

    /* renamed from: g */
    public final List f3956g = new ArrayList();

    /* renamed from: j */
    public List f3959j = Collections.EMPTY_LIST;

    /* renamed from: l */
    public final Object f3961l = new Object();

    /* renamed from: m */
    public boolean f3962m = true;

    /* renamed from: n */
    public Config f3963n = null;

    public static final class CameraException extends Exception {
        public CameraException() {
        }

        public CameraException(@NonNull String str) {
            super(str);
        }

        public CameraException(@NonNull Throwable th2) {
            super(th2);
        }
    }

    /* renamed from: androidx.camera.core.internal.CameraUseCaseAdapter$a */
    public static abstract class AbstractC1138a {
        /* renamed from: a */
        public static AbstractC1138a m4543a(String str, AbstractC1021d1 abstractC1021d1) {
            return new C1140a(str, abstractC1021d1);
        }

        /* renamed from: b */
        public abstract AbstractC1021d1 mo4544b();

        /* renamed from: c */
        public abstract String mo4545c();
    }

    /* renamed from: androidx.camera.core.internal.CameraUseCaseAdapter$b */
    public static class C1139b {

        /* renamed from: a */
        public InterfaceC1010a3 f3971a;

        /* renamed from: b */
        public InterfaceC1010a3 f3972b;

        public C1139b(InterfaceC1010a3 interfaceC1010a3, InterfaceC1010a3 interfaceC1010a32) {
            this.f3971a = interfaceC1010a3;
            this.f3972b = interfaceC1010a32;
        }
    }

    public CameraUseCaseAdapter(CameraInternal cameraInternal, CameraInternal cameraInternal2, RestrictedCameraInfo restrictedCameraInfo, RestrictedCameraInfo restrictedCameraInfo2, C0963b1 c0963b1, C0963b1 c0963b12, CameraCoordinator cameraCoordinator, InterfaceC1130y interfaceC1130y, UseCaseConfigFactory useCaseConfigFactory) {
        this.f3950a = cameraInternal;
        this.f3951b = cameraInternal2;
        this.f3969t = c0963b1;
        this.f3970u = c0963b12;
        this.f3957h = cameraCoordinator;
        this.f3952c = interfaceC1130y;
        this.f3953d = useCaseConfigFactory;
        CameraConfig cameraConfigM3961r = restrictedCameraInfo.m3961r();
        this.f3960k = cameraConfigM3961r;
        cameraConfigM3961r.mo3894R(null);
        this.f3966q = new C1050k2(cameraInternal.mo2622e(), null);
        this.f3967r = restrictedCameraInfo;
        this.f3968s = restrictedCameraInfo2;
        this.f3954e = m4498B(restrictedCameraInfo, restrictedCameraInfo2);
    }

    /* renamed from: B */
    public static AbstractC1138a m4498B(RestrictedCameraInfo restrictedCameraInfo, RestrictedCameraInfo restrictedCameraInfo2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(restrictedCameraInfo.mo3248c());
        sb2.append(restrictedCameraInfo2 == null ? "" : restrictedCameraInfo2.mo3248c());
        return AbstractC1138a.m4543a(sb2.toString(), restrictedCameraInfo.m3961r().mo3892M());
    }

    /* renamed from: C */
    public static InterfaceC1010a3 m4499C(UseCaseConfigFactory useCaseConfigFactory, C20593f c20593f) {
        InterfaceC1010a3 interfaceC1010a3Mo3549k = new C1149l1.a().m4597f().mo3549k(false, useCaseConfigFactory);
        if (interfaceC1010a3Mo3549k == null) {
            return null;
        }
        C1085t1 c1085t1M4273W = C1085t1.m4273W(interfaceC1010a3Mo3549k);
        c1085t1M4273W.m4274X(InterfaceC15248l.f45166G);
        return c20593f.mo3556z(c1085t1M4273W).mo3566e();
    }

    /* renamed from: E */
    private int m4500E() {
        synchronized (this.f3961l) {
            try {
                return this.f3957h.mo3820b() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: F */
    public static Map m4501F(Collection collection, UseCaseConfigFactory useCaseConfigFactory, UseCaseConfigFactory useCaseConfigFactory2) {
        HashMap map = new HashMap();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            map.put(useCase, new C1139b(C20593f.m65855q0(useCase) ? m4499C(useCaseConfigFactory, (C20593f) useCase) : useCase.mo3549k(false, useCaseConfigFactory), useCase.mo3549k(true, useCaseConfigFactory2)));
        }
        return map;
    }

    /* renamed from: L */
    public static boolean m4502L(AbstractC1070p2 abstractC1070p2, SessionConfig sessionConfig) {
        Config configMo4148d = abstractC1070p2.mo4148d();
        Config configM3969f = sessionConfig.m3969f();
        if (configMo4148d.mo2768c().size() != sessionConfig.m3969f().mo2768c().size()) {
            return true;
        }
        for (Config.AbstractC0993a abstractC0993a : configMo4148d.mo2768c()) {
            if (!configM3969f.mo2767b(abstractC0993a) || !Objects.equals(configM3969f.mo2766a(abstractC0993a), configMo4148d.mo2766a(abstractC0993a))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: M */
    public static boolean m4503M(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (m4509T(((UseCase) it.next()).m3759j().mo2757C())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: N */
    public static boolean m4504N(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if (m4508S(useCase)) {
                InterfaceC1010a3 interfaceC1010a3M3759j = useCase.m3759j();
                Config.AbstractC0993a abstractC0993a = C1029f1.f3684N;
                if (interfaceC1010a3M3759j.mo2767b(abstractC0993a) && ((Integer) AbstractC1614i.m7168g((Integer) interfaceC1010a3M3759j.mo2766a(abstractC0993a))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: O */
    public static boolean m4505O(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (m4512W((UseCase) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Q */
    public static boolean m4506Q(Collection collection) {
        Iterator it = collection.iterator();
        boolean z11 = false;
        boolean z12 = false;
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if (m4510U(useCase) || C20593f.m65855q0(useCase)) {
                z11 = true;
            } else if (m4508S(useCase)) {
                z12 = true;
            }
        }
        return z11 && !z12;
    }

    /* renamed from: R */
    public static boolean m4507R(Collection collection) {
        Iterator it = collection.iterator();
        boolean z11 = false;
        boolean z12 = false;
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if (m4510U(useCase) || C20593f.m65855q0(useCase)) {
                z12 = true;
            } else if (m4508S(useCase)) {
                z11 = true;
            }
        }
        return z11 && !z12;
    }

    /* renamed from: S */
    public static boolean m4508S(UseCase useCase) {
        return useCase instanceof ImageCapture;
    }

    /* renamed from: T */
    public static boolean m4509T(DynamicRange dynamicRange) {
        return (dynamicRange.m3520a() == 10) || (dynamicRange.m3521b() != 1 && dynamicRange.m3521b() != 0);
    }

    /* renamed from: U */
    public static boolean m4510U(UseCase useCase) {
        return useCase instanceof C1149l1;
    }

    /* renamed from: V */
    public static boolean m4511V(Collection collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (useCase.m3734B(i12)) {
                    if (hashSet.contains(Integer.valueOf(i12))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i12));
                }
            }
        }
        return true;
    }

    /* renamed from: W */
    public static boolean m4512W(UseCase useCase) {
        if (useCase != null) {
            if (useCase.m3759j().mo2767b(InterfaceC1010a3.f3617B)) {
                return useCase.m3759j().mo2762L() == UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", useCase + " UseCase does not have capture type.");
        }
        return false;
    }

    /* renamed from: a0 */
    public static List m4513a0(List list, Collection collection) {
        ArrayList arrayList = new ArrayList(list);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((UseCase) it.next()).m3744S(null);
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                AbstractC0272a.m854a(it2.next());
                throw null;
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static /* synthetic */ void m4514b(SurfaceRequest surfaceRequest) throws ExecutionException, InterruptedException {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(surfaceRequest.m3708p().getWidth(), surfaceRequest.m3708p().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        surfaceRequest.m3713u(surface, AbstractC1101a.m4330a(), new InterfaceC1607b() { // from class: i1.d
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                CameraUseCaseAdapter.m4516d(surface, surfaceTexture, (SurfaceRequest.Result) obj);
            }
        });
    }

    /* renamed from: c0 */
    public static void m4515c0(List list, Collection collection, Collection collection2) {
        List listM4513a0 = m4513a0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List listM4513a02 = m4513a0(listM4513a0, arrayList);
        if (listM4513a02.size() > 0) {
            AbstractC0967c1.m3817l("CameraUseCaseAdapter", "Unused effects: " + listM4513a02);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m4516d(Surface surface, SurfaceTexture surfaceTexture, SurfaceRequest.Result result) {
        surface.release();
        surfaceTexture.release();
    }

    /* renamed from: s */
    public static Collection m4517s(Collection collection, UseCase useCase, C20593f c20593f) {
        ArrayList arrayList = new ArrayList(collection);
        if (useCase != null) {
            arrayList.add(useCase);
        }
        if (c20593f != null) {
            arrayList.add(c20593f);
            arrayList.removeAll(c20593f.m65861k0());
        }
        return arrayList;
    }

    /* renamed from: u */
    public static Matrix m4518u(Rect rect, Size size) {
        AbstractC1614i.m7163b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    /* renamed from: A */
    public void m4519A() {
        synchronized (this.f3961l) {
            try {
                if (this.f3962m) {
                    this.f3950a.mo2632j(new ArrayList(this.f3956g));
                    CameraInternal cameraInternal = this.f3951b;
                    if (cameraInternal != null) {
                        cameraInternal.mo2632j(new ArrayList(this.f3956g));
                    }
                    m4536r();
                    this.f3962m = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: D */
    public AbstractC1138a m4520D() {
        return this.f3954e;
    }

    /* renamed from: G */
    public CameraInfo m4521G() {
        return this.f3968s;
    }

    /* renamed from: H */
    public final int m4522H(boolean z11) {
        int i11;
        synchronized (this.f3961l) {
            try {
                Iterator it = this.f3959j.iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                    throw null;
                }
                i11 = z11 ? 3 : 0;
            } finally {
            }
        }
        return i11;
    }

    /* renamed from: I */
    public final Set m4523I(Collection collection, boolean z11) {
        HashSet hashSet = new HashSet();
        int iM4522H = m4522H(z11);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            AbstractC1614i.m7163b(!C20593f.m65855q0(useCase), "Only support one level of sharing for now.");
            if (useCase.m3734B(iM4522H)) {
                hashSet.add(useCase);
            }
        }
        return hashSet;
    }

    /* renamed from: J */
    public List m4524J() {
        ArrayList arrayList;
        synchronized (this.f3961l) {
            arrayList = new ArrayList(this.f3955f);
        }
        return arrayList;
    }

    /* renamed from: K */
    public final boolean m4525K() {
        synchronized (this.f3961l) {
            this.f3960k.mo3894R(null);
        }
        return false;
    }

    /* renamed from: P */
    public final boolean m4526P() {
        boolean z11;
        synchronized (this.f3961l) {
            z11 = true;
            if (this.f3960k.mo3896s() != 1) {
                z11 = false;
            }
        }
        return z11;
    }

    /* renamed from: X */
    public void m4527X(Collection collection) {
        synchronized (this.f3961l) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f3955f);
            linkedHashSet.removeAll(collection);
            CameraInternal cameraInternal = this.f3951b;
            m4531d0(linkedHashSet, cameraInternal != null, cameraInternal != null);
        }
    }

    /* renamed from: Y */
    public final void m4528Y() {
        synchronized (this.f3961l) {
            try {
                if (this.f3963n != null) {
                    this.f3950a.mo2622e().mo3342l(this.f3963n);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: Z */
    public void m4529Z(List list) {
        synchronized (this.f3961l) {
            this.f3959j = list;
        }
    }

    @Override // androidx.camera.core.InterfaceC1147l
    /* renamed from: a */
    public CameraInfo mo2617a() {
        return this.f3967r;
    }

    /* renamed from: b0 */
    public void m4530b0(ViewPort viewPort) {
        synchronized (this.f3961l) {
            this.f3958i = viewPort;
        }
    }

    @Override // androidx.camera.core.InterfaceC1147l
    /* renamed from: c */
    public CameraControl mo2619c() {
        return this.f3966q;
    }

    /* renamed from: d0 */
    public void m4531d0(Collection collection, boolean z11, boolean z12) {
        AbstractC1070p2 abstractC1070p2;
        Config configMo4148d;
        synchronized (this.f3961l) {
            try {
                m4539w(collection);
                if (!z11 && m4525K() && m4505O(collection)) {
                    m4531d0(collection, true, z12);
                    return;
                }
                C20593f c20593fM4542z = m4542z(collection, z11);
                UseCase useCaseM4537t = m4537t(collection, c20593fM4542z);
                Collection collectionM4517s = m4517s(collection, useCaseM4537t, c20593fM4542z);
                ArrayList<UseCase> arrayList = new ArrayList(collectionM4517s);
                arrayList.removeAll(this.f3956g);
                ArrayList<UseCase> arrayList2 = new ArrayList(collectionM4517s);
                arrayList2.retainAll(this.f3956g);
                ArrayList<UseCase> arrayList3 = new ArrayList(this.f3956g);
                arrayList3.removeAll(collectionM4517s);
                Map mapM4501F = m4501F(arrayList, this.f3960k.mo3895f(), this.f3953d);
                Map mapM4538v = Collections.EMPTY_MAP;
                try {
                    Map mapM4538v2 = m4538v(m4500E(), this.f3950a.mo2634k(), arrayList, arrayList2, mapM4501F);
                    if (this.f3951b != null) {
                        int iM4500E = m4500E();
                        CameraInternal cameraInternal = this.f3951b;
                        Objects.requireNonNull(cameraInternal);
                        mapM4538v = m4538v(iM4500E, cameraInternal.mo2634k(), arrayList, arrayList2, mapM4501F);
                    }
                    m4532e0(mapM4538v2, collectionM4517s);
                    m4515c0(this.f3959j, collectionM4517s, collection);
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        ((UseCase) it.next()).m3746W(this.f3950a);
                    }
                    this.f3950a.mo2632j(arrayList3);
                    if (this.f3951b != null) {
                        for (UseCase useCase : arrayList3) {
                            CameraInternal cameraInternal2 = this.f3951b;
                            Objects.requireNonNull(cameraInternal2);
                            useCase.m3746W(cameraInternal2);
                        }
                        CameraInternal cameraInternal3 = this.f3951b;
                        Objects.requireNonNull(cameraInternal3);
                        cameraInternal3.mo2632j(arrayList3);
                    }
                    if (arrayList3.isEmpty()) {
                        for (UseCase useCase2 : arrayList2) {
                            if (mapM4538v2.containsKey(useCase2) && (configMo4148d = (abstractC1070p2 = (AbstractC1070p2) mapM4538v2.get(useCase2)).mo4148d()) != null && m4502L(abstractC1070p2, useCase2.m3771w())) {
                                useCase2.m3749Z(configMo4148d);
                                if (this.f3962m) {
                                    this.f3950a.mo2620d(useCase2);
                                    CameraInternal cameraInternal4 = this.f3951b;
                                    if (cameraInternal4 != null) {
                                        Objects.requireNonNull(cameraInternal4);
                                        cameraInternal4.mo2620d(useCase2);
                                    }
                                }
                            }
                        }
                    }
                    for (UseCase useCase3 : arrayList) {
                        C1139b c1139b = (C1139b) mapM4501F.get(useCase3);
                        Objects.requireNonNull(c1139b);
                        CameraInternal cameraInternal5 = this.f3951b;
                        if (cameraInternal5 != null) {
                            CameraInternal cameraInternal6 = this.f3950a;
                            Objects.requireNonNull(cameraInternal5);
                            useCase3.m3751b(cameraInternal6, cameraInternal5, c1139b.f3971a, c1139b.f3972b);
                            useCase3.m3748Y((AbstractC1070p2) AbstractC1614i.m7168g((AbstractC1070p2) mapM4538v2.get(useCase3)), (AbstractC1070p2) mapM4538v.get(useCase3));
                        } else {
                            useCase3.m3751b(this.f3950a, null, c1139b.f3971a, c1139b.f3972b);
                            useCase3.m3748Y((AbstractC1070p2) AbstractC1614i.m7168g((AbstractC1070p2) mapM4538v2.get(useCase3)), null);
                        }
                    }
                    if (this.f3962m) {
                        this.f3950a.mo2630i(arrayList);
                        CameraInternal cameraInternal7 = this.f3951b;
                        if (cameraInternal7 != null) {
                            Objects.requireNonNull(cameraInternal7);
                            cameraInternal7.mo2630i(arrayList);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((UseCase) it2.next()).m3740H();
                    }
                    this.f3955f.clear();
                    this.f3955f.addAll(collection);
                    this.f3956g.clear();
                    this.f3956g.addAll(collectionM4517s);
                    this.f3964o = useCaseM4537t;
                    this.f3965p = c20593fM4542z;
                } catch (IllegalArgumentException e11) {
                    if (z11 || m4525K() || this.f3957h.mo3820b() == 2) {
                        throw e11;
                    }
                    m4531d0(collection, true, z12);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e0 */
    public final void m4532e0(Map map, Collection collection) {
        Map map2;
        synchronized (this.f3961l) {
            try {
                if (this.f3958i == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map mapM53147a = AbstractC15251o.m53147a(this.f3950a.mo2622e().mo3330f(), this.f3950a.mo2634k().mo3250e() == 0, this.f3958i.m3773a(), this.f3950a.mo2634k().mo3260o(this.f3958i.m3775c()), this.f3958i.m3776d(), this.f3958i.m3774b(), map2);
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        UseCase useCase = (UseCase) it.next();
                        useCase.mo3542V((Rect) AbstractC1614i.m7168g((Rect) mapM53147a.get(useCase)));
                    }
                }
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    UseCase useCase2 = (UseCase) it2.next();
                    useCase2.mo3541T(m4518u(this.f3950a.mo2622e().mo3330f(), ((AbstractC1070p2) AbstractC1614i.m7168g((AbstractC1070p2) map2.get(useCase2))).mo4149e()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m4533g(Collection collection) {
        synchronized (this.f3961l) {
            try {
                this.f3950a.mo2638m(this.f3960k);
                CameraInternal cameraInternal = this.f3951b;
                if (cameraInternal != null) {
                    cameraInternal.mo2638m(this.f3960k);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f3955f);
                linkedHashSet.addAll(collection);
                try {
                    CameraInternal cameraInternal2 = this.f3951b;
                    m4531d0(linkedHashSet, cameraInternal2 != null, cameraInternal2 != null);
                } catch (IllegalArgumentException e11) {
                    throw new CameraException(e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public void m4534h(boolean z11) {
        this.f3950a.mo2628h(z11);
    }

    /* renamed from: q */
    public void m4535q() {
        synchronized (this.f3961l) {
            try {
                if (!this.f3962m) {
                    if (!this.f3956g.isEmpty()) {
                        this.f3950a.mo2638m(this.f3960k);
                        CameraInternal cameraInternal = this.f3951b;
                        if (cameraInternal != null) {
                            cameraInternal.mo2638m(this.f3960k);
                        }
                    }
                    this.f3950a.mo2630i(this.f3956g);
                    CameraInternal cameraInternal2 = this.f3951b;
                    if (cameraInternal2 != null) {
                        cameraInternal2.mo2630i(this.f3956g);
                    }
                    m4528Y();
                    Iterator it = this.f3956g.iterator();
                    while (it.hasNext()) {
                        ((UseCase) it.next()).m3740H();
                    }
                    this.f3962m = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public final void m4536r() {
        synchronized (this.f3961l) {
            CameraControlInternal cameraControlInternalMo2622e = this.f3950a.mo2622e();
            this.f3963n = cameraControlInternalMo2622e.mo3336i();
            cameraControlInternalMo2622e.mo3345o();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.camera.core.UseCase m4537t(java.util.Collection r3, p540r1.C20593f r4) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f3961l
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L15
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L15
            if (r4 == 0) goto L17
            r1.add(r4)     // Catch: java.lang.Throwable -> L15
            java.util.Set r3 = r4.m65861k0()     // Catch: java.lang.Throwable -> L15
            r1.removeAll(r3)     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r3 = move-exception
            goto L4c
        L17:
            boolean r3 = r2.m4526P()     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L49
            boolean r3 = m4507R(r1)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L33
            androidx.camera.core.UseCase r3 = r2.f3964o     // Catch: java.lang.Throwable -> L15
            boolean r3 = m4510U(r3)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L2e
            androidx.camera.core.UseCase r3 = r2.f3964o     // Catch: java.lang.Throwable -> L15
            goto L4a
        L2e:
            androidx.camera.core.l1 r3 = r2.m4541y()     // Catch: java.lang.Throwable -> L15
            goto L4a
        L33:
            boolean r3 = m4506Q(r1)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L49
            androidx.camera.core.UseCase r3 = r2.f3964o     // Catch: java.lang.Throwable -> L15
            boolean r3 = m4508S(r3)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L44
            androidx.camera.core.UseCase r3 = r2.f3964o     // Catch: java.lang.Throwable -> L15
            goto L4a
        L44:
            androidx.camera.core.ImageCapture r3 = r2.m4540x()     // Catch: java.lang.Throwable -> L15
            goto L4a
        L49:
            r3 = 0
        L4a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return r3
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.internal.CameraUseCaseAdapter.m4537t(java.util.Collection, r1.f):androidx.camera.core.UseCase");
    }

    /* renamed from: v */
    public final Map m4538v(int i11, InterfaceC1012b0 interfaceC1012b0, Collection collection, Collection collection2, Map map) {
        Rect rectMo3330f;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        String strMo3248c = interfaceC1012b0.mo3248c();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator it = collection2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UseCase useCase = (UseCase) it.next();
            AbstractC1006a abstractC1006aM4037a = AbstractC1006a.m4037a(this.f3952c.mo3041b(i11, strMo3248c, useCase.m3761m(), useCase.m3755f()), useCase.m3761m(), useCase.m3755f(), ((AbstractC1070p2) AbstractC1614i.m7168g(useCase.m3754e())).mo4146b(), C20593f.m65851i0(useCase), useCase.m3754e().mo4148d(), useCase.m3759j().mo2779w(null));
            arrayList.add(abstractC1006aM4037a);
            map3.put(abstractC1006aM4037a, useCase);
            map2.put(useCase, useCase.m3754e());
        }
        if (!collection.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectMo3330f = this.f3950a.mo2622e().mo3330f();
            } catch (NullPointerException unused) {
                rectMo3330f = null;
            }
            C15245i c15245i = new C15245i(interfaceC1012b0, rectMo3330f != null ? AbstractC1117p.m4417m(rectMo3330f) : null);
            Iterator it2 = collection.iterator();
            loop1: while (true) {
                z11 = false;
                while (it2.hasNext()) {
                    UseCase useCase2 = (UseCase) it2.next();
                    C1139b c1139b = (C1139b) map.get(useCase2);
                    InterfaceC1010a3 interfaceC1010a3M3736D = useCase2.m3736D(interfaceC1012b0, c1139b.f3971a, c1139b.f3972b);
                    map4.put(interfaceC1010a3M3736D, useCase2);
                    map5.put(interfaceC1010a3M3736D, c15245i.m53137m(interfaceC1010a3M3736D));
                    if (useCase2.m3759j() instanceof C1014b2) {
                        if (((C1014b2) useCase2.m3759j()).mo2756A() == 2) {
                            z11 = true;
                        }
                    }
                }
            }
            Pair pairMo3040a = this.f3952c.mo3040a(i11, strMo3248c, arrayList, map5, z11, m4505O(collection));
            for (Map.Entry entry : map4.entrySet()) {
                map2.put((UseCase) entry.getValue(), (AbstractC1070p2) ((Map) pairMo3040a.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairMo3040a.second).entrySet()) {
                if (map3.containsKey(entry2.getKey())) {
                    map2.put((UseCase) map3.get(entry2.getKey()), (AbstractC1070p2) entry2.getValue());
                }
            }
        }
        return map2;
    }

    /* renamed from: w */
    public final void m4539w(Collection collection) {
        if (m4525K()) {
            if (m4503M(collection)) {
                throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
            }
            if (m4504N(collection)) {
                throw new IllegalArgumentException("Extensions are not supported for use with Ultra HDR image capture.");
            }
        }
        synchronized (this.f3961l) {
            try {
                if (!this.f3959j.isEmpty() && m4504N(collection)) {
                    throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
                }
            } finally {
            }
        }
    }

    /* renamed from: x */
    public final ImageCapture m4540x() {
        return new ImageCapture.C0936b().m3635r("ImageCapture-Extra").m3624f();
    }

    /* renamed from: y */
    public final C1149l1 m4541y() {
        C1149l1 c1149l1M4597f = new C1149l1.a().m4605o("Preview-Extra").m4597f();
        c1149l1M4597f.m4592i0(new C1149l1.c() { // from class: i1.c
            @Override // androidx.camera.core.C1149l1.c
            /* renamed from: a */
            public final void mo4609a(SurfaceRequest surfaceRequest) throws ExecutionException, InterruptedException {
                CameraUseCaseAdapter.m4514b(surfaceRequest);
            }
        });
        return c1149l1M4597f;
    }

    /* renamed from: z */
    public final C20593f m4542z(Collection collection, boolean z11) {
        synchronized (this.f3961l) {
            try {
                Set setM4523I = m4523I(collection, z11);
                if (setM4523I.size() >= 2 || (m4525K() && m4505O(setM4523I))) {
                    C20593f c20593f = this.f3965p;
                    if (c20593f != null && c20593f.m65861k0().equals(setM4523I)) {
                        C20593f c20593f2 = this.f3965p;
                        Objects.requireNonNull(c20593f2);
                        return c20593f2;
                    }
                    if (!m4511V(setM4523I)) {
                        return null;
                    }
                    return new C20593f(this.f3950a, this.f3951b, this.f3969t, this.f3970u, setM4523I, this.f3953d);
                }
                return null;
            } finally {
            }
        }
    }
}
