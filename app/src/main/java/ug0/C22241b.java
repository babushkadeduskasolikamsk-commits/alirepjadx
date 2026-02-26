package ug0;

import android.os.Message;
import f90.InterfaceC14459a;
import ih0.InterfaceC15398a;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import uf0.InterfaceC22225d;

/* renamed from: ug0.b */
/* loaded from: classes6.dex */
public final class C22241b implements InterfaceC15398a {

    /* renamed from: a */
    public final LinkedHashSet[] f65957a = new LinkedHashSet[AbstractC21235e.f63056a.length];

    /* renamed from: b */
    public final InterfaceC14459a f65958b;

    /* renamed from: ug0.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Message f65959a;

        public a(Message message) {
            this.f65959a = message;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C22241b.this.mo53461a(this.f65959a);
        }
    }

    public C22241b(InterfaceC14459a interfaceC14459a) {
        this.f65958b = interfaceC14459a;
    }

    @Override // ih0.InterfaceC15398a
    /* renamed from: a */
    public final void mo53461a(Message message) {
        if (!((InterfaceC22225d) this.f65958b.get()).mo52130a().m70882c()) {
            ((InterfaceC22225d) this.f65958b.get()).mo52130a().post(new a(message));
            return;
        }
        int i11 = message.what;
        if (i11 < 0 || i11 >= AbstractC21235e.f63056a.length) {
            throw new IllegalArgumentException("Illegal message type");
        }
        LinkedHashSet linkedHashSet = this.f65957a[i11];
        if (linkedHashSet == null) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC22243d) it.next()).handleMessage(message);
        }
    }

    @Override // ih0.InterfaceC15398a
    /* renamed from: b */
    public final void mo53462b(Collection collection, InterfaceC22243d interfaceC22243d) {
        if (!((InterfaceC22225d) this.f65958b.get()).mo52130a().m70882c()) {
            throw new IllegalArgumentException("Components must be registered in the dispatcher thread");
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            EnumC21234a enumC21234a = (EnumC21234a) it.next();
            LinkedHashSet linkedHashSet = this.f65957a[enumC21234a.ordinal()];
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                this.f65957a[enumC21234a.ordinal()] = linkedHashSet;
            }
            linkedHashSet.add(interfaceC22243d);
        }
    }
}
