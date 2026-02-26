package p005a1;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.DynamicRange;
import androidx.core.util.AbstractC1614i;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p005a1.C0046f;

/* renamed from: a1.g */
/* loaded from: classes3.dex */
public class C0047g implements C0046f.a {

    /* renamed from: a */
    public final DynamicRangeProfiles f69a;

    public C0047g(Object obj) {
        this.f69a = (DynamicRangeProfiles) obj;
    }

    /* renamed from: e */
    public static Set m102e(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(m103f(((Long) it.next()).longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: f */
    public static DynamicRange m103f(long j11) {
        return (DynamicRange) AbstractC1614i.m7169h(AbstractC0043c.m91b(j11), "Dynamic range profile cannot be converted to a DynamicRange object: " + j11);
    }

    @Override // p005a1.C0046f.a
    /* renamed from: a */
    public DynamicRangeProfiles mo99a() {
        return this.f69a;
    }

    @Override // p005a1.C0046f.a
    /* renamed from: b */
    public Set mo100b() {
        return m102e(this.f69a.getSupportedProfiles());
    }

    @Override // p005a1.C0046f.a
    /* renamed from: c */
    public Set mo101c(DynamicRange dynamicRange) {
        Long lM104d = m104d(dynamicRange);
        AbstractC1614i.m7163b(lM104d != null, "DynamicRange is not supported: " + dynamicRange);
        return m102e(this.f69a.getProfileCaptureRequestConstraints(lM104d.longValue()));
    }

    /* renamed from: d */
    public final Long m104d(DynamicRange dynamicRange) {
        return AbstractC0043c.m90a(dynamicRange, this.f69a);
    }
}
