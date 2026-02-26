package p180e7;

import com.alibaba.aliexpress.gundam.ocean.netscene.C4074b;
import com.alibaba.aliexpress.gundam.ocean.netscene.C4075c;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.aliexpress.service.task.task.BusinessResult;
import p210f7.C14450a;
import p473ou.InterfaceC19972b;
import p498pu.C20288a;

/* renamed from: e7.d */
/* loaded from: classes.dex */
public class C14177d extends AbstractC14176c {

    /* renamed from: x */
    public GdmOceanNetScene f41919x;

    public C14177d(int i11, GdmOceanNetScene gdmOceanNetScene, InterfaceC19972b interfaceC19972b) {
        this(null, i11, gdmOceanNetScene, interfaceC19972b);
    }

    /* renamed from: B */
    public final boolean m50142B() {
        C14450a.a aVarM50873d = C14450a.m50870c().m50873d();
        if (aVarM50873d != null) {
            return aVarM50873d.mo50878a();
        }
        return false;
    }

    /* renamed from: C */
    public void m50143C() {
        GdmOceanNetScene gdmOceanNetScene;
        C4074b c4074b;
        C4075c c4075c;
        BusinessResult businessResultM64218v = m64218v();
        if (businessResultM64218v == null || (gdmOceanNetScene = this.f41919x) == null || (c4074b = gdmOceanNetScene.f13900rr) == null || (c4075c = c4074b.f13893a) == null) {
            return;
        }
        businessResultM64218v.setRequestParams(c4075c.m17133c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [e7.d, java.lang.Object, ou.d] */
    /* JADX WARN: Type inference failed for: r8v5, types: [e7.b, java.lang.Object] */
    @Override // p473ou.AbstractC19974d
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo50144k(p532qu.AbstractC20524f.b r8) {
        /*
            r7 = this;
            java.lang.String r8 = "GdmOceanRequestTask"
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene r0 = r7.f41919x
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L93
            java.lang.Object r8 = r0.request()     // Catch: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L10
            r0 = r2
            r2 = r8
            goto L94
        L10:
            r0 = move-exception
            boolean r3 = r0.isNeedRefreshToken()
            if (r3 == 0) goto L94
            boolean r3 = r7.m50142B()
            if (r3 == 0) goto L94
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            r0.<init>()     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            r0.append(r7)     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            java.lang.String r3 = " 401 retry request begin"
            r0.append(r3)     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            com.aliexpress.service.utils.AbstractC8190i.m30867e(r8, r0, r3)     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene r0 = r7.f41919x     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            java.lang.Object r0 = r0.request()     // Catch: java.lang.Exception -> L57 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L5a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L53 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L55
            r3.<init>()     // Catch: java.lang.Exception -> L53 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L55
            r3.append(r7)     // Catch: java.lang.Exception -> L53 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L55
            java.lang.String r4 = " 401 retry request success"
            r3.append(r4)     // Catch: java.lang.Exception -> L53 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L55
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L53 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L55
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L53 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L55
            com.aliexpress.service.utils.AbstractC8190i.m30867e(r8, r3, r4)     // Catch: java.lang.Exception -> L53 com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException -> L55
        L4f:
            r6 = r2
            r2 = r0
            r0 = r6
            goto L94
        L53:
            r3 = move-exception
            goto L5f
        L55:
            r2 = move-exception
            goto L79
        L57:
            r3 = move-exception
            r0 = r2
            goto L5f
        L5a:
            r0 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
            goto L79
        L5f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r7)
            java.lang.String r5 = " 401 retry request failed Exception: "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.Object[] r4 = new java.lang.Object[r1]
            com.aliexpress.service.utils.AbstractC8190i.m30865c(r8, r3, r4)
            goto L4f
        L79:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r7)
            java.lang.String r4 = " 401 retry request failed GdmBaseException: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r4 = new java.lang.Object[r1]
            com.aliexpress.service.utils.AbstractC8190i.m30865c(r8, r3, r4)
            goto L4f
        L93:
            r0 = r2
        L94:
            if (r2 == 0) goto Lb7
            e7.b r8 = new e7.b
            r8.<init>()
            r8.m50139g(r2)
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene r0 = r7.f41919x
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result$Head r0 = r0.getResponseHeader()
            r8.m50140h(r0)
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene r0 = r7.f41919x
            com.alibaba.aliexpress.gundam.ocean.netscene.b r0 = r0.f13900rr
            com.alibaba.aliexpress.gundam.ocean.netscene.d r0 = r0.f13894b
            b7.l r0 = r0.f13898b
            r8.m50138f(r0)
            r0 = 1
            r7.m64234o(r0, r8)
            goto Ldd
        Lb7:
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene r8 = r7.f41919x
            if (r8 == 0) goto Lbe
            r8.getDataVerifier()
        Lbe:
            e7.b r8 = new e7.b
            r8.<init>()
            r8.m50137e(r0)
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene r0 = r7.f41919x
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result$Head r0 = r0.getResponseHeader()
            r8.m50140h(r0)
            com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene r0 = r7.f41919x
            com.alibaba.aliexpress.gundam.ocean.netscene.b r0 = r0.f13900rr
            com.alibaba.aliexpress.gundam.ocean.netscene.d r0 = r0.f13894b
            b7.l r0 = r0.f13898b
            r8.m50138f(r0)
            r7.m64234o(r1, r8)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p180e7.C14177d.mo50144k(qu.f$b):void");
    }

    public C14177d(C20288a c20288a, int i11, GdmOceanNetScene gdmOceanNetScene, InterfaceC19972b interfaceC19972b) {
        super(c20288a, i11, interfaceC19972b);
        this.f41919x = gdmOceanNetScene;
        m50143C();
    }

    public C14177d(C20288a c20288a, int i11, GdmOceanNetScene gdmOceanNetScene, InterfaceC19972b interfaceC19972b, boolean z11) {
        super(c20288a, i11, interfaceC19972b, z11);
        this.f41919x = gdmOceanNetScene;
        m50143C();
    }
}
