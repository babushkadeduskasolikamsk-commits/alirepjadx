package g90;

import com.fusion.FusionContext;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import p724wx.C22840a;

/* renamed from: g90.e */
/* loaded from: classes3.dex */
public final class C14796e implements FusionFunction {

    /* renamed from: a */
    public static final C14796e f43748a = new C14796e();

    /* renamed from: b */
    public static final C22840a f43749b = C14569a.f43033d.m51179s();

    /* renamed from: c */
    public static final boolean f43750c = false;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo15831a(com.fusion.functions.FusionFunction.Args r4, com.fusion.InterfaceC8554b r5, com.fusion.nodes.FusionScope r6) {
        /*
            r3 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.lang.Object r4 = r4.m32868b(r0, r6)
            boolean r6 = r4 instanceof java.util.Map
            r0 = 0
            if (r6 == 0) goto L17
            java.util.Map r4 = (java.util.Map) r4
            goto L18
        L17:
            r4 = r0
        L18:
            if (r4 == 0) goto L57
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L27:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L50
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.String r2 = kw.AbstractC18807q.m60513h(r2)
            if (r2 != 0) goto L43
        L41:
            r1 = r0
            goto L4a
        L43:
            if (r1 != 0) goto L46
            goto L41
        L46:
            kotlin.Pair r1 = kotlin.TuplesKt.m57998to(r2, r1)
        L4a:
            if (r1 == 0) goto L27
            r6.add(r1)
            goto L27
        L50:
            java.util.Map r4 = kotlin.collections.MapsKt.toMap(r6)
            if (r4 == 0) goto L57
            goto L5b
        L57:
            java.util.Map r4 = kotlin.collections.MapsKt.emptyMap()
        L5b:
            g90.a r5 = k90.AbstractC17708a.m57665a(r5)
            r5.mo51970b(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g90.C14796e.mo15831a(com.fusion.functions.FusionFunction$Args, com.fusion.b, com.fusion.nodes.FusionScope):java.lang.Object");
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f43750c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f43749b;
    }
}
