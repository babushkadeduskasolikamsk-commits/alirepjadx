package g90;

import com.fusion.FusionContext;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import p724wx.C22840a;

/* renamed from: g90.d */
/* loaded from: classes3.dex */
public final class C14795d implements FusionFunction {

    /* renamed from: a */
    public static final C14795d f43745a = new C14795d();

    /* renamed from: b */
    public static final C22840a f43746b = C14569a.f43033d.m51178r();

    /* renamed from: c */
    public static final boolean f43747c = false;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo15831a(com.fusion.functions.FusionFunction.Args r12, com.fusion.InterfaceC8554b r13, com.fusion.nodes.FusionScope r14) {
        /*
            r11 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r0 = 3
            java.lang.Object r1 = r12.m32868b(r0, r14)
            boolean r2 = r1 instanceof java.util.Map
            r3 = 0
            if (r2 == 0) goto L18
            r4 = r1
            java.util.Map r4 = (java.util.Map) r4
            goto L19
        L18:
            r4 = r3
        L19:
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L1f
            r4 = 1
            goto L20
        L1f:
            r4 = 0
        L20:
            java.lang.Object r7 = r12.m32868b(r5, r14)
            java.lang.String r7 = kw.AbstractC18807q.m60513h(r7)
            java.lang.Object r8 = r12.m32868b(r6, r14)
            java.lang.String r8 = kw.AbstractC18807q.m60513h(r8)
            r9 = 2
            java.lang.Object r10 = r12.m32868b(r9, r14)
            java.lang.String r10 = kw.AbstractC18807q.m60513h(r10)
            if (r4 == 0) goto L42
            if (r2 == 0) goto L40
            java.util.Map r1 = (java.util.Map) r1
            goto L4e
        L40:
            r1 = r3
            goto L4e
        L42:
            r1 = 5
            java.lang.Object r12 = r12.m32868b(r1, r14)
            boolean r14 = r12 instanceof java.util.Map
            if (r14 == 0) goto L40
            r1 = r12
            java.util.Map r1 = (java.util.Map) r1
        L4e:
            if (r1 != 0) goto L54
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L54:
            if (r7 != 0) goto L58
            java.lang.String r7 = ""
        L58:
            java.lang.String r12 = "name"
            kotlin.Pair r12 = kotlin.TuplesKt.m57998to(r12, r7)
            java.lang.String r14 = "0"
            if (r8 != 0) goto L63
            r8 = r14
        L63:
            java.lang.String r2 = "spmC"
            kotlin.Pair r2 = kotlin.TuplesKt.m57998to(r2, r8)
            if (r10 != 0) goto L6c
            r10 = r14
        L6c:
            java.lang.String r14 = "spmD"
            kotlin.Pair r14 = kotlin.TuplesKt.m57998to(r14, r10)
            java.lang.String r4 = "eventType"
            java.lang.String r7 = "2201"
            kotlin.Pair r4 = kotlin.TuplesKt.m57998to(r4, r7)
            r7 = 4
            kotlin.Pair[] r7 = new kotlin.Pair[r7]
            r7[r5] = r12
            r7[r6] = r2
            r7[r9] = r14
            r7[r0] = r4
            java.util.Map r12 = kotlin.collections.MapsKt.mutableMapOf(r7)
            kw.l r14 = kw.C18802l.f54433a
            kw.h r14 = r14.m60498f(r1)
            java.util.Map r14 = r14.m60488d()
            java.util.Set r14 = r14.entrySet()
            java.util.Iterator r14 = r14.iterator()
        L9b:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r14.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r12.put(r1, r0)
            goto L9b
        Lb3:
            g90.AbstractC14797f.m51971a(r12, r13)
            g90.a r13 = k90.AbstractC17708a.m57665a(r13)
            r13.mo51969a(r12)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: g90.C14795d.mo15831a(com.fusion.functions.FusionFunction$Args, com.fusion.b, com.fusion.nodes.FusionScope):java.lang.Object");
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f43747c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f43746b;
    }
}
