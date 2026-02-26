package p180e7;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.aliexpress.service.utils.Pack;
import p473ou.AbstractC19971a;
import p473ou.InterfaceC19972b;
import p498pu.C20288a;
import p498pu.InterfaceC20289b;

/* renamed from: e7.e */
/* loaded from: classes3.dex */
public class C14178e extends AbstractC19971a {

    /* renamed from: g */
    public GdmOceanNetScene f41920g;

    /* renamed from: h */
    public C20288a f41921h;

    public C14178e(int i11) {
        super(i11);
    }

    /* renamed from: d */
    public static C14178e m50145d() {
        return new C14178e(-1);
    }

    /* renamed from: e */
    public static C14178e m50146e(int i11) {
        return new C14178e(i11);
    }

    /* renamed from: f */
    public C14177d mo50147f() {
        C14177d c14177d = new C14177d(this.f41921h, this.f58653a, this.f41920g, this.f58655c, this.f58656d);
        c14177d.m64236q(this.f58654b);
        if (this.f58658f != null) {
            c14177d.m64217u().putAll(this.f58658f);
        }
        c14177d.m64222z(this.f58657e);
        return c14177d;
    }

    /* renamed from: g */
    public C14178e m50148g(InterfaceC19972b interfaceC19972b) {
        return m50149h(interfaceC19972b, false);
    }

    /* renamed from: h */
    public C14178e m50149h(InterfaceC19972b interfaceC19972b, boolean z11) {
        C20288a c20288aMo29831j1;
        super.m64212a(interfaceC19972b, z11);
        if ((interfaceC19972b instanceof InterfaceC20289b) && (c20288aMo29831j1 = ((InterfaceC20289b) interfaceC19972b).mo29831j1()) != null) {
            m50153l(c20288aMo29831j1);
        }
        return this;
    }

    /* renamed from: i */
    public C14178e m50150i(Pack pack) {
        super.m64213b(pack);
        return this;
    }

    /* renamed from: j */
    public C14178e m50151j(boolean z11) {
        super.m64214c(z11);
        return this;
    }

    /* renamed from: k */
    public C14178e m50152k(GdmOceanNetScene gdmOceanNetScene) {
        this.f41920g = gdmOceanNetScene;
        return this;
    }

    /* renamed from: l */
    public C14178e m50153l(C20288a c20288a) {
        this.f41921h = c20288a;
        return this;
    }
}
