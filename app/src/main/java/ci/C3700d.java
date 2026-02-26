package ci;

import com.aliexpress.aer.core.mixer.p074ab.storage.C4947b;
import com.aliexpress.aer.core.mixer.p074ab.storage.dto.MixerAB;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.d */
/* loaded from: classes.dex */
public class C3700d implements InterfaceC3702f {

    /* renamed from: a */
    public final String f12627a;

    /* renamed from: b */
    public final String f12628b;

    /* renamed from: c */
    public final String f12629c;

    public C3700d(String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        this.f12627a = alias;
        this.f12628b = mo16007a();
        this.f12629c = "mixerAB";
    }

    @Override // ci.InterfaceC3702f
    /* renamed from: a */
    public String mo16007a() {
        return this.f12627a;
    }

    @Override // ci.InterfaceC3699c
    public String getKey() {
        return this.f12628b;
    }

    @Override // ci.InterfaceC3699c
    public String getTypeName() {
        return this.f12629c;
    }

    @Override // ci.InterfaceC3699c
    public String getValue() {
        Object next;
        Iterator it = C4947b.f17514a.m20488d().get().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((MixerAB) next).getAlias(), mo16007a())) {
                break;
            }
        }
        MixerAB mixerAB = (MixerAB) next;
        if (mixerAB != null) {
            return mixerAB.getValue();
        }
        return null;
    }
}
