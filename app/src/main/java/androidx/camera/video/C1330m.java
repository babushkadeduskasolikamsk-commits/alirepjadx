package androidx.camera.video;

import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.video.AbstractC1254i;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p315j$.util.Objects;
import p694w1.AbstractC22624f;

/* renamed from: androidx.camera.video.m */
/* loaded from: classes3.dex */
public final class C1330m {

    /* renamed from: a */
    public final List f4558a;

    /* renamed from: b */
    public final AbstractC1254i f4559b;

    public C1330m(List list, AbstractC1254i abstractC1254i) {
        AbstractC1614i.m7163b((list.isEmpty() && abstractC1254i == AbstractC1254i.f4354a) ? false : true, "No preferred quality and fallback strategy.");
        this.f4558a = Collections.unmodifiableList(new ArrayList(list));
        this.f4559b = abstractC1254i;
    }

    /* renamed from: b */
    public static void m5202b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1324j abstractC1324j = (AbstractC1324j) it.next();
            AbstractC1614i.m7163b(AbstractC1324j.m5190a(abstractC1324j), "qualities contain invalid quality: " + abstractC1324j);
        }
    }

    /* renamed from: c */
    public static C1330m m5203c(List list, AbstractC1254i abstractC1254i) {
        AbstractC1614i.m7169h(list, "qualities cannot be null");
        AbstractC1614i.m7169h(abstractC1254i, "fallbackStrategy cannot be null");
        AbstractC1614i.m7163b(!list.isEmpty(), "qualities cannot be empty");
        m5202b(list);
        return new C1330m(list, abstractC1254i);
    }

    /* renamed from: e */
    public static Size m5204e(AbstractC22624f abstractC22624f) {
        EncoderProfilesProxy.VideoProfileProxy videoProfileProxyMo72015h = abstractC22624f.mo72015h();
        return new Size(videoProfileProxyMo72015h.mo3942k(), videoProfileProxyMo72015h.mo3939h());
    }

    /* renamed from: f */
    public static Map m5205f(InterfaceC1249f0 interfaceC1249f0, DynamicRange dynamicRange) {
        HashMap map = new HashMap();
        for (AbstractC1324j abstractC1324j : interfaceC1249f0.mo4957b(dynamicRange)) {
            AbstractC22624f abstractC22624fMo4958c = interfaceC1249f0.mo4958c(abstractC1324j, dynamicRange);
            Objects.requireNonNull(abstractC22624fMo4958c);
            map.put(abstractC1324j, m5204e(abstractC22624fMo4958c));
        }
        return map;
    }

    /* renamed from: a */
    public final void m5206a(List list, Set set) {
        if (list.isEmpty() || set.containsAll(list)) {
            return;
        }
        AbstractC0967c1.m3806a("QualitySelector", "Select quality by fallbackStrategy = " + this.f4559b);
        AbstractC1254i abstractC1254i = this.f4559b;
        if (abstractC1254i == AbstractC1254i.f4354a) {
            return;
        }
        AbstractC1614i.m7171j(abstractC1254i instanceof AbstractC1254i.b, "Currently only support type RuleStrategy");
        AbstractC1254i.b bVar = (AbstractC1254i.b) this.f4559b;
        List listM5191b = AbstractC1324j.m5191b();
        AbstractC1324j abstractC1324jMo4951b = bVar.mo4951b() == AbstractC1324j.f4544f ? (AbstractC1324j) listM5191b.get(0) : bVar.mo4951b() == AbstractC1324j.f4543e ? (AbstractC1324j) listM5191b.get(listM5191b.size() - 1) : bVar.mo4951b();
        int iIndexOf = listM5191b.indexOf(abstractC1324jMo4951b);
        AbstractC1614i.m7170i(iIndexOf != -1);
        ArrayList arrayList = new ArrayList();
        for (int i11 = iIndexOf - 1; i11 >= 0; i11--) {
            AbstractC1324j abstractC1324j = (AbstractC1324j) listM5191b.get(i11);
            if (list.contains(abstractC1324j)) {
                arrayList.add(abstractC1324j);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = iIndexOf + 1; i12 < listM5191b.size(); i12++) {
            AbstractC1324j abstractC1324j2 = (AbstractC1324j) listM5191b.get(i12);
            if (list.contains(abstractC1324j2)) {
                arrayList2.add(abstractC1324j2);
            }
        }
        AbstractC0967c1.m3806a("QualitySelector", "sizeSortedQualities = " + listM5191b + ", fallback quality = " + abstractC1324jMo4951b + ", largerQualities = " + arrayList + ", smallerQualities = " + arrayList2);
        int iMo4952c = bVar.mo4952c();
        if (iMo4952c != 0) {
            if (iMo4952c == 1) {
                set.addAll(arrayList);
                set.addAll(arrayList2);
                return;
            }
            if (iMo4952c == 2) {
                set.addAll(arrayList);
                return;
            }
            if (iMo4952c != 3) {
                if (iMo4952c == 4) {
                    set.addAll(arrayList2);
                    return;
                }
                throw new AssertionError("Unhandled fallback strategy: " + this.f4559b);
            }
            set.addAll(arrayList2);
            set.addAll(arrayList);
        }
    }

    /* renamed from: d */
    public List m5207d(List list) {
        if (list.isEmpty()) {
            AbstractC0967c1.m3817l("QualitySelector", "No supported quality on the device.");
            return new ArrayList();
        }
        AbstractC0967c1.m3806a("QualitySelector", "supportedQualities = " + list);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = this.f4558a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC1324j abstractC1324j = (AbstractC1324j) it.next();
            if (abstractC1324j == AbstractC1324j.f4544f) {
                linkedHashSet.addAll(list);
                break;
            }
            if (abstractC1324j == AbstractC1324j.f4543e) {
                ArrayList arrayList = new ArrayList(list);
                Collections.reverse(arrayList);
                linkedHashSet.addAll(arrayList);
                break;
            }
            if (list.contains(abstractC1324j)) {
                linkedHashSet.add(abstractC1324j);
            } else {
                AbstractC0967c1.m3817l("QualitySelector", "quality is not supported and will be ignored: " + abstractC1324j);
            }
        }
        m5206a(list, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }

    public String toString() {
        return "QualitySelector{preferredQualities=" + this.f4558a + ", fallbackStrategy=" + this.f4559b + "}";
    }
}
