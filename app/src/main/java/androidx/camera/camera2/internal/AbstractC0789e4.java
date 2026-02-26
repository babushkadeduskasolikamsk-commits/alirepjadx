package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.C0803g4;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.AbstractC1006a;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1029f1;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1037h1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p540r1.C20595h;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.e4 */
/* loaded from: classes3.dex */
public abstract class AbstractC0789e4 {

    /* renamed from: a */
    public static final Config.AbstractC0993a f2861a = Config.AbstractC0993a.m3900a("camera2.streamSpec.streamUseCase", Long.TYPE);

    /* renamed from: b */
    public static final Map f2862b;

    /* renamed from: c */
    public static final Map f2863c;

    static {
        HashMap map = new HashMap();
        f2862b = map;
        HashMap map2 = new HashMap();
        f2863c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            UseCaseConfigFactory.CaptureType captureType = UseCaseConfigFactory.CaptureType.PREVIEW;
            hashSet.add(captureType);
            UseCaseConfigFactory.CaptureType captureType2 = UseCaseConfigFactory.CaptureType.METERING_REPEATING;
            hashSet.add(captureType2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(captureType);
            hashSet2.add(captureType2);
            hashSet2.add(UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            UseCaseConfigFactory.CaptureType captureType3 = UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE;
            hashSet3.add(captureType3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            UseCaseConfigFactory.CaptureType captureType4 = UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE;
            hashSet4.add(captureType4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(captureType);
            hashSet5.add(captureType3);
            hashSet5.add(captureType4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(captureType);
            hashSet6.add(captureType4);
            map2.put(3L, hashSet6);
        }
    }

    /* renamed from: a */
    public static boolean m3045a(Map map, Map map2, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            long jMo4034f = ((SurfaceConfig) list.get(i11)).mo4034f();
            if (map.containsKey(Integer.valueOf(i11))) {
                AbstractC1006a abstractC1006a = (AbstractC1006a) map.get(Integer.valueOf(i11));
                if (!m3051g(abstractC1006a.mo4038b().size() == 1 ? (UseCaseConfigFactory.CaptureType) abstractC1006a.mo4038b().get(0) : UseCaseConfigFactory.CaptureType.STREAM_SHARING, jMo4034f, abstractC1006a.mo4038b())) {
                    return false;
                }
            } else {
                if (!map2.containsKey(Integer.valueOf(i11))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) map2.get(Integer.valueOf(i11));
                if (!m3051g(interfaceC1010a3.mo2762L(), jMo4034f, interfaceC1010a3.mo2762L() == UseCaseConfigFactory.CaptureType.STREAM_SHARING ? ((C20595h) interfaceC1010a3).m65871S() : Collections.EMPTY_LIST)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m3046b(Set set, Set set2) {
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (!set.contains((Long) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m3047c(C0776z c0776z, List list) {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) c0776z.m3007a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j11 : jArr) {
            hashSet.add(Long.valueOf(j11));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(Long.valueOf(((SurfaceConfig) it.next()).mo4034f()))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m3048d(List list, List list2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1006a abstractC1006a = (AbstractC1006a) it.next();
            if (m3054j(abstractC1006a.mo4041e(), (UseCaseConfigFactory.CaptureType) abstractC1006a.mo4038b().get(0))) {
                return true;
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) it2.next();
            if (m3054j(interfaceC1010a3, interfaceC1010a3.mo2762L())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static C23288a m3049e(InterfaceC1010a3 interfaceC1010a3) {
        C1085t1 c1085t1M4272V = C1085t1.m4272V();
        Config.AbstractC0993a abstractC0993a = C23288a.f69326K;
        if (interfaceC1010a3.mo2767b(abstractC0993a)) {
            c1085t1M4272V.mo4265o(abstractC0993a, (Long) interfaceC1010a3.mo2766a(abstractC0993a));
        }
        Config.AbstractC0993a abstractC0993a2 = InterfaceC1010a3.f3626z;
        if (interfaceC1010a3.mo2767b(abstractC0993a2)) {
            c1085t1M4272V.mo4265o(abstractC0993a2, (Boolean) interfaceC1010a3.mo2766a(abstractC0993a2));
        }
        Config.AbstractC0993a abstractC0993a3 = C1029f1.f3680J;
        if (interfaceC1010a3.mo2767b(abstractC0993a3)) {
            c1085t1M4272V.mo4265o(abstractC0993a3, (Integer) interfaceC1010a3.mo2766a(abstractC0993a3));
        }
        Config.AbstractC0993a abstractC0993a4 = InterfaceC1037h1.f3708h;
        if (interfaceC1010a3.mo2767b(abstractC0993a4)) {
            c1085t1M4272V.mo4265o(abstractC0993a4, (Integer) interfaceC1010a3.mo2766a(abstractC0993a4));
        }
        return new C23288a(c1085t1M4272V);
    }

    /* renamed from: f */
    public static Config m3050f(Config config, long j11) {
        Config.AbstractC0993a abstractC0993a = f2861a;
        if (config.mo2767b(abstractC0993a) && ((Long) config.mo2766a(abstractC0993a)).longValue() == j11) {
            return null;
        }
        C1085t1 c1085t1M4273W = C1085t1.m4273W(config);
        c1085t1M4273W.mo4265o(abstractC0993a, Long.valueOf(j11));
        return new C23288a(c1085t1M4273W);
    }

    /* renamed from: g */
    public static boolean m3051g(UseCaseConfigFactory.CaptureType captureType, long j11, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (captureType != UseCaseConfigFactory.CaptureType.STREAM_SHARING) {
            Map map = f2862b;
            return map.containsKey(Long.valueOf(j11)) && ((Set) map.get(Long.valueOf(j11))).contains(captureType);
        }
        Map map2 = f2863c;
        if (!map2.containsKey(Long.valueOf(j11))) {
            return false;
        }
        Set set = (Set) map2.get(Long.valueOf(j11));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((UseCaseConfigFactory.CaptureType) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m3052h(C0776z c0776z) {
        long[] jArr;
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) c0776z.m3007a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m3053i(java.util.List r10, java.util.List r11, java.util.Set r12) {
        /*
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Iterator r10 = r10.iterator()
            boolean r1 = r10.hasNext()
            r2 = 0
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L3e
            java.lang.Object r10 = r10.next()
            androidx.camera.core.impl.a r10 = (androidx.camera.core.impl.AbstractC1006a) r10
            androidx.camera.core.impl.Config r1 = r10.mo4041e()
            androidx.camera.core.impl.Config$a r6 = p800z0.C23288a.f69326K
            boolean r1 = r1.mo2767b(r6)
            if (r1 != 0) goto L28
        L25:
            r10 = 0
            r1 = 1
            goto L40
        L28:
            androidx.camera.core.impl.Config r10 = r10.mo4041e()
            java.lang.Object r10 = r10.mo2766a(r6)
            java.lang.Long r10 = (java.lang.Long) r10
            long r6 = r10.longValue()
            int r10 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r10 != 0) goto L3b
            goto L25
        L3b:
            r10 = 1
        L3c:
            r1 = 0
            goto L40
        L3e:
            r10 = 0
            goto L3c
        L40:
            java.util.Iterator r11 = r11.iterator()
        L44:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L7d
            java.lang.Object r6 = r11.next()
            androidx.camera.core.impl.a3 r6 = (androidx.camera.core.impl.InterfaceC1010a3) r6
            androidx.camera.core.impl.Config$a r7 = p800z0.C23288a.f69326K
            boolean r8 = r6.mo2767b(r7)
            if (r8 != 0) goto L5f
            if (r10 == 0) goto L5d
            m3059o()
        L5d:
            r1 = 1
            goto L44
        L5f:
            java.lang.Object r6 = r6.mo2766a(r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r7 = r6.longValue()
            int r9 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r9 != 0) goto L73
            if (r10 == 0) goto L5d
            m3059o()
            goto L5d
        L73:
            if (r1 == 0) goto L78
            m3059o()
        L78:
            r0.add(r6)
            r10 = 1
            goto L44
        L7d:
            if (r1 != 0) goto L86
            boolean r10 = m3046b(r12, r0)
            if (r10 == 0) goto L86
            return r4
        L86:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.AbstractC0789e4.m3053i(java.util.List, java.util.List, java.util.Set):boolean");
    }

    /* renamed from: j */
    public static boolean m3054j(Config config, UseCaseConfigFactory.CaptureType captureType) {
        if (((Boolean) config.mo2769d(InterfaceC1010a3.f3626z, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        Config.AbstractC0993a abstractC0993a = C1029f1.f3680J;
        return config.mo2767b(abstractC0993a) && AbstractC0892t4.m3281b(captureType, ((Integer) config.mo2766a(abstractC0993a)).intValue()) == 5;
    }

    /* renamed from: k */
    public static boolean m3055k(C0776z c0776z, List list, Map map, Map map2) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<InterfaceC1010a3> arrayList = new ArrayList(map.keySet());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1614i.m7168g(((AbstractC1006a) it.next()).mo4041e());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC1614i.m7168g(((AbstractC1070p2) AbstractC1614i.m7168g((AbstractC1070p2) map.get((InterfaceC1010a3) it2.next()))).mo4148d());
        }
        long[] jArr = (long[]) c0776z.m3007a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j11 : jArr) {
                hashSet.add(Long.valueOf(j11));
            }
            if (m3053i(list, arrayList, hashSet)) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    AbstractC1006a abstractC1006a = (AbstractC1006a) it3.next();
                    Config configMo4041e = abstractC1006a.mo4041e();
                    Config configM3050f = m3050f(configMo4041e, ((Long) configMo4041e.mo2766a(C23288a.f69326K)).longValue());
                    if (configM3050f != null) {
                        map2.put(abstractC1006a, abstractC1006a.m4045i(configM3050f));
                    }
                }
                for (InterfaceC1010a3 interfaceC1010a3 : arrayList) {
                    AbstractC1070p2 abstractC1070p2 = (AbstractC1070p2) map.get(interfaceC1010a3);
                    Config configMo4148d = abstractC1070p2.mo4148d();
                    Config configM3050f2 = m3050f(configMo4148d, ((Long) configMo4148d.mo2766a(C23288a.f69326K)).longValue());
                    if (configM3050f2 != null) {
                        map.put(interfaceC1010a3, abstractC1070p2.mo4151g().mo4155d(configM3050f2).mo4152a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static void m3056l(Map map, Map map2, Map map3, Map map4, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            long jMo4034f = ((SurfaceConfig) list.get(i11)).mo4034f();
            if (map3.containsKey(Integer.valueOf(i11))) {
                AbstractC1006a abstractC1006a = (AbstractC1006a) map3.get(Integer.valueOf(i11));
                Config configM3050f = m3050f(abstractC1006a.mo4041e(), jMo4034f);
                if (configM3050f != null) {
                    map2.put(abstractC1006a, abstractC1006a.m4045i(configM3050f));
                }
            } else {
                if (!map4.containsKey(Integer.valueOf(i11))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) map4.get(Integer.valueOf(i11));
                AbstractC1070p2 abstractC1070p2 = (AbstractC1070p2) map.get(interfaceC1010a3);
                Config configM3050f2 = m3050f(abstractC1070p2.mo4148d(), jMo4034f);
                if (configM3050f2 != null) {
                    map.put(interfaceC1010a3, abstractC1070p2.mo4151g().mo4155d(configM3050f2).mo4152a());
                }
            }
        }
    }

    /* renamed from: m */
    public static void m3057m(Collection collection, Collection collection2, Map map) {
        ArrayList arrayList = new ArrayList(collection2);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            SessionConfig sessionConfig = (SessionConfig) it.next();
            Config configM3969f = sessionConfig.m3969f();
            Config.AbstractC0993a abstractC0993a = f2861a;
            if (configM3969f.mo2767b(abstractC0993a) && sessionConfig.m3977n().size() != 1) {
                AbstractC0967c1.m3808c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(sessionConfig.m3977n().size())));
                return;
            }
            if (sessionConfig.m3969f().mo2767b(abstractC0993a)) {
                Iterator it2 = collection.iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    SessionConfig sessionConfig2 = (SessionConfig) it2.next();
                    if (((InterfaceC1010a3) arrayList.get(i11)).mo2762L() == UseCaseConfigFactory.CaptureType.METERING_REPEATING) {
                        AbstractC1614i.m7171j(!sessionConfig2.m3977n().isEmpty(), "MeteringRepeating should contain a surface");
                        map.put((DeferrableSurface) sessionConfig2.m3977n().get(0), 1L);
                    } else {
                        Config configM3969f2 = sessionConfig2.m3969f();
                        Config.AbstractC0993a abstractC0993a2 = f2861a;
                        if (configM3969f2.mo2767b(abstractC0993a2) && !sessionConfig2.m3977n().isEmpty()) {
                            map.put((DeferrableSurface) sessionConfig2.m3977n().get(0), (Long) sessionConfig2.m3969f().mo2766a(abstractC0993a2));
                        }
                    }
                    i11++;
                }
                return;
            }
        }
    }

    /* renamed from: n */
    public static boolean m3058n(C0803g4.b bVar) {
        return bVar.mo3036a() == 0 && bVar.mo3037b() == 8;
    }

    /* renamed from: o */
    public static void m3059o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
