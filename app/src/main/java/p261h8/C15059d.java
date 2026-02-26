package p261h8;

import androidx.collection.C1377a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p386l8.InterfaceC18887c;

/* renamed from: h8.d */
/* loaded from: classes4.dex */
public class C15059d implements InterfaceC18887c {

    /* renamed from: a */
    public final boolean f44581a;

    /* renamed from: b */
    public Map f44582b;

    /* renamed from: c */
    public ArrayList f44583c;

    /* renamed from: d */
    public ArrayList f44584d;

    /* renamed from: e */
    public Map f44585e;

    /* renamed from: h8.d$b */
    public static class b {

        /* renamed from: a */
        public static C15059d f44586a = new C15059d();
    }

    /* renamed from: b */
    public static C15059d m52605b() {
        return b.f44586a;
    }

    @Override // p386l8.InterfaceC18887c
    /* renamed from: a */
    public Object mo52606a(Class cls) {
        Object obj = this.f44582b.get(cls);
        if (obj == null) {
            return null;
        }
        return cls.cast(obj);
    }

    public C15059d() {
        this.f44581a = false;
        this.f44582b = new C1377a(8);
        this.f44583c = new ArrayList();
        this.f44584d = new ArrayList();
        this.f44585e = new HashMap();
    }
}
