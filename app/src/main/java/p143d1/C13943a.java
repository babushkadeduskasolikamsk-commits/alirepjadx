package p143d1;

import androidx.camera.camera2.internal.AbstractC0836l2;
import androidx.camera.camera2.internal.compat.C0751m0;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.InitializationException;
import androidx.camera.core.concurrent.CameraCoordinator;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p174e1.C14115h;

/* renamed from: d1.a */
/* loaded from: classes3.dex */
public class C13943a implements CameraCoordinator {

    /* renamed from: a */
    public final C0751m0 f41371a;

    /* renamed from: f */
    public int f41376f = 0;

    /* renamed from: c */
    public final Map f41373c = new HashMap();

    /* renamed from: e */
    public Set f41375e = new HashSet();

    /* renamed from: b */
    public final List f41372b = new ArrayList();

    /* renamed from: d */
    public List f41374d = new ArrayList();

    public C13943a(C0751m0 c0751m0) {
        this.f41371a = c0751m0;
        m49385e();
    }

    @Override // androidx.camera.core.concurrent.CameraCoordinator
    /* renamed from: a */
    public String mo3819a(String str) {
        if (!this.f41373c.containsKey(str)) {
            return null;
        }
        for (String str2 : (List) this.f41373c.get(str)) {
            Iterator it = this.f41374d.iterator();
            while (it.hasNext()) {
                if (str2.equals(C14115h.m49878a((CameraInfo) it.next()).m49879b())) {
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // androidx.camera.core.concurrent.CameraCoordinator
    /* renamed from: b */
    public int mo3820b() {
        return this.f41376f;
    }

    @Override // androidx.camera.core.concurrent.CameraCoordinator
    /* renamed from: c */
    public void mo3821c(CameraCoordinator.InterfaceC0969a interfaceC0969a) {
        this.f41372b.add(interfaceC0969a);
    }

    @Override // androidx.camera.core.concurrent.CameraCoordinator
    /* renamed from: d */
    public void mo3822d(int i11) {
        if (i11 != this.f41376f) {
            Iterator it = this.f41372b.iterator();
            while (it.hasNext()) {
                ((CameraCoordinator.InterfaceC0969a) it.next()).mo3823a(this.f41376f, i11);
            }
        }
        if (this.f41376f == 2 && i11 != 2) {
            this.f41374d.clear();
        }
        this.f41376f = i11;
    }

    /* renamed from: e */
    public final void m49385e() {
        Set hashSet = new HashSet();
        try {
            hashSet = this.f41371a.m2826e();
        } catch (CameraAccessExceptionCompat unused) {
            AbstractC0967c1.m3808c("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList((Set) it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (AbstractC0836l2.m3208a(this.f41371a, str) && AbstractC0836l2.m3208a(this.f41371a, str2)) {
                        this.f41375e.add(new HashSet(Arrays.asList(str, str2)));
                        if (!this.f41373c.containsKey(str)) {
                            this.f41373c.put(str, new ArrayList());
                        }
                        if (!this.f41373c.containsKey(str2)) {
                            this.f41373c.put(str2, new ArrayList());
                        }
                        ((List) this.f41373c.get(str)).add((String) arrayList.get(1));
                        ((List) this.f41373c.get(str2)).add((String) arrayList.get(0));
                    }
                } catch (InitializationException unused2) {
                    AbstractC0967c1.m3806a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + AVFSCacheConstants.COMMA_SEP + str2 + ") is not backward compatible");
                }
            }
        }
    }
}
