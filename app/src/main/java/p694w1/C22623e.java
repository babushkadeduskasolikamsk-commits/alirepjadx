package p694w1;

import android.util.Size;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.camera.core.impl.utils.C1097d;
import androidx.camera.video.AbstractC1324j;
import androidx.camera.video.C1252h;
import androidx.camera.video.internal.encoder.InterfaceC1287i1;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p315j$.util.Objects;
import p405m1.AbstractC19013c;
import p632u0.InterfaceC21967a;
import p766y1.AbstractC23099c;
import p801z1.AbstractC23296b;
import p801z1.AbstractC23297c;

/* renamed from: w1.e */
/* loaded from: classes3.dex */
public class C22623e implements InterfaceC1131y0 {

    /* renamed from: c */
    public final InterfaceC1131y0 f67250c;

    /* renamed from: d */
    public final Set f67251d;

    /* renamed from: e */
    public final Set f67252e;

    /* renamed from: f */
    public final Set f67253f;

    /* renamed from: g */
    public final InterfaceC21967a f67254g;

    /* renamed from: h */
    public final Map f67255h = new HashMap();

    /* renamed from: i */
    public final Map f67256i = new HashMap();

    public C22623e(InterfaceC1131y0 interfaceC1131y0, Collection collection, Collection collection2, Collection collection3, InterfaceC21967a interfaceC21967a) {
        m72030c(collection2);
        this.f67250c = interfaceC1131y0;
        this.f67251d = new HashSet(collection);
        this.f67253f = new HashSet(collection2);
        this.f67252e = new HashSet(collection3);
        this.f67254g = interfaceC21967a;
    }

    /* renamed from: c */
    public static void m72030c(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            DynamicRange dynamicRange = (DynamicRange) it.next();
            if (!dynamicRange.m3523e()) {
                throw new IllegalArgumentException("Contains non-fully specified DynamicRange: " + dynamicRange);
            }
        }
    }

    /* renamed from: g */
    private EncoderProfilesProxy m72031g(int i11) {
        if (this.f67255h.containsKey(Integer.valueOf(i11))) {
            return (EncoderProfilesProxy) this.f67255h.get(Integer.valueOf(i11));
        }
        EncoderProfilesProxy encoderProfilesProxyMo139b = this.f67250c.mo139b(i11);
        AbstractC1324j.b bVarM72035e = m72035e(i11);
        if (bVarM72035e != null && !m72037h(encoderProfilesProxyMo139b)) {
            encoderProfilesProxyMo139b = m72033j(encoderProfilesProxyMo139b, m72034d(bVarM72035e));
        }
        this.f67255h.put(Integer.valueOf(i11), encoderProfilesProxyMo139b);
        return encoderProfilesProxyMo139b;
    }

    /* renamed from: i */
    public static boolean m72032i(EncoderProfilesProxy encoderProfilesProxy, DynamicRange dynamicRange) {
        if (encoderProfilesProxy == null) {
            return false;
        }
        Iterator it = encoderProfilesProxy.mo3922b().iterator();
        while (it.hasNext()) {
            if (AbstractC23296b.m73689f((EncoderProfilesProxy.VideoProfileProxy) it.next(), dynamicRange)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static EncoderProfilesProxy m72033j(EncoderProfilesProxy encoderProfilesProxy, EncoderProfilesProxy encoderProfilesProxy2) {
        if (encoderProfilesProxy == null && encoderProfilesProxy2 == null) {
            return null;
        }
        int iMo3921a = encoderProfilesProxy != null ? encoderProfilesProxy.mo3921a() : encoderProfilesProxy2.mo3921a();
        int iMo3923c = encoderProfilesProxy != null ? encoderProfilesProxy.mo3923c() : encoderProfilesProxy2.mo3923c();
        List listMo3924d = encoderProfilesProxy != null ? encoderProfilesProxy.mo3924d() : encoderProfilesProxy2.mo3924d();
        ArrayList arrayList = new ArrayList();
        if (encoderProfilesProxy != null) {
            arrayList.addAll(encoderProfilesProxy.mo3922b());
        }
        if (encoderProfilesProxy2 != null) {
            arrayList.addAll(encoderProfilesProxy2.mo3922b());
        }
        return EncoderProfilesProxy.AbstractC0995a.m3943e(iMo3921a, iMo3923c, listMo3924d, arrayList);
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: a */
    public boolean mo138a(int i11) {
        return m72031g(i11) != null;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: b */
    public EncoderProfilesProxy mo139b(int i11) {
        return m72031g(i11);
    }

    /* renamed from: d */
    public final EncoderProfilesProxy m72034d(AbstractC1324j.b bVar) {
        AbstractC22624f abstractC22624fM4980b;
        AbstractC1614i.m7162a(this.f67251d.contains(bVar));
        EncoderProfilesProxy encoderProfilesProxyMo139b = this.f67250c.mo139b(bVar.mo4965e());
        for (Size size : bVar.mo4964d()) {
            if (this.f67252e.contains(size)) {
                TreeMap treeMap = new TreeMap(new C1097d());
                ArrayList arrayList = new ArrayList();
                for (DynamicRange dynamicRange : this.f67253f) {
                    if (!m72032i(encoderProfilesProxyMo139b, dynamicRange) && (abstractC22624fM4980b = m72036f(dynamicRange).m4980b(size)) != null) {
                        EncoderProfilesProxy.VideoProfileProxy videoProfileProxyMo72015h = abstractC22624fM4980b.mo72015h();
                        InterfaceC1287i1 interfaceC1287i1 = (InterfaceC1287i1) this.f67254g.apply(AbstractC23099c.m73077f(videoProfileProxyMo72015h));
                        if (interfaceC1287i1 != null && interfaceC1287i1.mo151e(size.getWidth(), size.getHeight())) {
                            treeMap.put(new Size(videoProfileProxyMo72015h.mo3942k(), videoProfileProxyMo72015h.mo3939h()), abstractC22624fM4980b);
                            arrayList.add(AbstractC23297c.m73692a(videoProfileProxyMo72015h, size, interfaceC1287i1.mo153g()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    EncoderProfilesProxy encoderProfilesProxy = (EncoderProfilesProxy) AbstractC19013c.m60977a(size, treeMap);
                    Objects.requireNonNull(encoderProfilesProxy);
                    EncoderProfilesProxy encoderProfilesProxy2 = encoderProfilesProxy;
                    return EncoderProfilesProxy.AbstractC0995a.m3943e(encoderProfilesProxy2.mo3921a(), encoderProfilesProxy2.mo3923c(), encoderProfilesProxy2.mo3924d(), arrayList);
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public final AbstractC1324j.b m72035e(int i11) {
        Iterator it = this.f67251d.iterator();
        while (it.hasNext()) {
            AbstractC1324j.b bVar = (AbstractC1324j.b) ((AbstractC1324j) it.next());
            if (bVar.mo4965e() == i11) {
                return bVar;
            }
        }
        return null;
    }

    /* renamed from: f */
    public final C1252h m72036f(DynamicRange dynamicRange) {
        if (this.f67256i.containsKey(dynamicRange)) {
            C1252h c1252h = (C1252h) this.f67256i.get(dynamicRange);
            Objects.requireNonNull(c1252h);
            return c1252h;
        }
        C1252h c1252h2 = new C1252h(new C22622d(this.f67250c, dynamicRange));
        this.f67256i.put(dynamicRange, c1252h2);
        return c1252h2;
    }

    /* renamed from: h */
    public final boolean m72037h(EncoderProfilesProxy encoderProfilesProxy) {
        if (encoderProfilesProxy == null) {
            return false;
        }
        Iterator it = this.f67253f.iterator();
        while (it.hasNext()) {
            if (!m72032i(encoderProfilesProxy, (DynamicRange) it.next())) {
                return false;
            }
        }
        return true;
    }
}
