package p781yh;

import com.aliexpress.aer.core.mixer.p074ab.storage.C4947b;
import com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4948c;
import com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4949d;
import com.aliexpress.aer.core.mixer.p074ab.storage.dto.MixerAB;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p676vh.AbstractC22500a;
import p676vh.C22507h;

/* renamed from: yh.b */
/* loaded from: classes.dex */
public final class C23222b extends AbstractC22500a {

    /* renamed from: c */
    public static final C23222b f69200c = new C23222b();

    /* renamed from: d */
    public static final InterfaceC4948c f69201d;

    static {
        InterfaceC4948c interfaceC4948cM20488d = C4947b.f17514a.m20488d();
        f69201d = interfaceC4948cM20488d;
        interfaceC4948cM20488d.mo20489b(new InterfaceC4949d() { // from class: yh.a
            @Override // com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4949d
            /* renamed from: a */
            public final void mo20490a(Set set) {
                C23222b.m73566g(set);
            }
        });
    }

    /* renamed from: g */
    public static final void m73566g(Set it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f69200c.m71812b(new C22507h(it));
    }

    @Override // p676vh.InterfaceC22506g
    public String getString(String key, String str) {
        Object next;
        String value;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator it = f69201d.get().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((MixerAB) next).getAlias(), key)) {
                break;
            }
        }
        MixerAB mixerAB = (MixerAB) next;
        return (mixerAB == null || (value = mixerAB.getValue()) == null) ? str : value;
    }
}
