package androidx.camera.core;

import androidx.annotation.OptIn;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.C1053l1;
import androidx.camera.core.impl.CameraInternal;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes3.dex */
public final class CameraSelector {

    /* renamed from: c */
    public static final CameraSelector f3282c = new C0929a().m3494b(0).m3493a();

    /* renamed from: d */
    public static final CameraSelector f3283d = new C0929a().m3494b(1).m3493a();

    /* renamed from: a */
    public final LinkedHashSet f3284a;

    /* renamed from: b */
    public final String f3285b;

    @Target({ElementType.TYPE, ElementType.TYPE_USE, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE})
    @OptIn
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface LensFacing {
    }

    /* renamed from: androidx.camera.core.CameraSelector$a */
    public static final class C0929a {

        /* renamed from: a */
        public final LinkedHashSet f3286a = new LinkedHashSet();

        /* renamed from: b */
        public String f3287b;

        /* renamed from: a */
        public CameraSelector m3493a() {
            return new CameraSelector(this.f3286a, this.f3287b);
        }

        /* renamed from: b */
        public C0929a m3494b(int i11) {
            AbstractC1614i.m7171j(i11 != -1, "The specified lens facing is invalid.");
            this.f3286a.add(new C1053l1(i11));
            return this;
        }
    }

    public CameraSelector(LinkedHashSet linkedHashSet, String str) {
        this.f3284a = linkedHashSet;
        this.f3285b = str;
    }

    /* renamed from: a */
    public LinkedHashSet m3488a(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((CameraInternal) it.next()).mo2617a());
        }
        List listM3489b = m3489b(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            CameraInternal cameraInternal = (CameraInternal) it2.next();
            if (listM3489b.contains(cameraInternal.mo2617a())) {
                linkedHashSet2.add(cameraInternal);
            }
        }
        return linkedHashSet2;
    }

    /* renamed from: b */
    public List m3489b(List list) {
        List arrayList = new ArrayList(list);
        Iterator it = this.f3284a.iterator();
        while (it.hasNext()) {
            arrayList = ((InterfaceC1159p) it.next()).mo4196a(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    /* renamed from: c */
    public LinkedHashSet m3490c() {
        return this.f3284a;
    }

    /* renamed from: d */
    public Integer m3491d() {
        Iterator it = this.f3284a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            InterfaceC1159p interfaceC1159p = (InterfaceC1159p) it.next();
            if (interfaceC1159p instanceof C1053l1) {
                Integer numValueOf = Integer.valueOf(((C1053l1) interfaceC1159p).m4197b());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    /* renamed from: e */
    public CameraInternal m3492e(LinkedHashSet linkedHashSet) {
        Iterator it = m3488a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return (CameraInternal) it.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
