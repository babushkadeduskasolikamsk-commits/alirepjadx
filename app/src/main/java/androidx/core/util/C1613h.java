package androidx.core.util;

/* renamed from: androidx.core.util.h */
/* loaded from: classes.dex */
public class C1613h extends C1612g {

    /* renamed from: c */
    public final Object f6279c;

    public C1613h(int i11) {
        super(i11);
        this.f6279c = new Object();
    }

    @Override // androidx.core.util.C1612g, androidx.core.util.InterfaceC1611f
    /* renamed from: a */
    public boolean mo7159a(Object obj) {
        boolean zMo7159a;
        synchronized (this.f6279c) {
            zMo7159a = super.mo7159a(obj);
        }
        return zMo7159a;
    }

    @Override // androidx.core.util.C1612g, androidx.core.util.InterfaceC1611f
    /* renamed from: b */
    public Object mo7160b() {
        Object objMo7160b;
        synchronized (this.f6279c) {
            objMo7160b = super.mo7160b();
        }
        return objMo7160b;
    }
}
