package p405m1;

import java.util.ArrayDeque;
import p405m1.InterfaceC19012b;

/* renamed from: m1.a */
/* loaded from: classes3.dex */
public class C19011a implements InterfaceC19012b {

    /* renamed from: a */
    public final int f55379a;

    /* renamed from: b */
    public final ArrayDeque f55380b;

    /* renamed from: c */
    public final Object f55381c;

    /* renamed from: d */
    public final InterfaceC19012b.a f55382d;

    public C19011a(int i11) {
        this(i11, null);
    }

    @Override // p405m1.InterfaceC19012b
    /* renamed from: a */
    public Object mo60975a() {
        Object objRemoveLast;
        synchronized (this.f55381c) {
            objRemoveLast = this.f55380b.removeLast();
        }
        return objRemoveLast;
    }

    /* renamed from: b */
    public void m60976b(Object obj) {
        Object objMo60975a;
        synchronized (this.f55381c) {
            try {
                objMo60975a = this.f55380b.size() >= this.f55379a ? mo60975a() : null;
                this.f55380b.addFirst(obj);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        InterfaceC19012b.a aVar = this.f55382d;
        if (aVar == null || objMo60975a == null) {
            return;
        }
        aVar.mo3209a(objMo60975a);
    }

    @Override // p405m1.InterfaceC19012b
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f55381c) {
            zIsEmpty = this.f55380b.isEmpty();
        }
        return zIsEmpty;
    }

    public C19011a(int i11, InterfaceC19012b.a aVar) {
        this.f55381c = new Object();
        this.f55379a = i11;
        this.f55380b = new ArrayDeque(i11);
        this.f55382d = aVar;
    }
}
