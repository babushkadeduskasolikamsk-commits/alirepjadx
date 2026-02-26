package ad;

import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.InterfaceC4604e;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import p185ed.InterfaceC14221a;

/* renamed from: ad.a */
/* loaded from: classes.dex */
public interface InterfaceC0180a extends InterfaceC4604e {

    /* renamed from: ad.a$a */
    public static final class a {
        /* renamed from: a */
        public static CachePolicy m602a(InterfaceC0180a interfaceC0180a) {
            return InterfaceC4604e.a.m19295a(interfaceC0180a);
        }

        /* renamed from: b */
        public static C5225a m603b(InterfaceC0180a interfaceC0180a) {
            return InterfaceC4604e.a.m19296b(interfaceC0180a);
        }
    }

    int getBusinessId();

    InterfaceC14221a getCallback();

    Class getResponseClass();

    void setCallback(InterfaceC14221a interfaceC14221a);
}
