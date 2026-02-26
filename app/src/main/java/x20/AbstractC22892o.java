package x20;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: x20.o */
/* loaded from: classes5.dex */
public abstract class AbstractC22892o {

    /* renamed from: a */
    public static final CopyOnWriteArrayList f67805a = new CopyOnWriteArrayList();

    /* renamed from: a */
    public static InterfaceC22891n m72546a(String str) throws GeneralSecurityException {
        Iterator it = f67805a.iterator();
        while (it.hasNext()) {
            InterfaceC22891n interfaceC22891n = (InterfaceC22891n) it.next();
            if (interfaceC22891n.mo49454a(str)) {
                return interfaceC22891n;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
