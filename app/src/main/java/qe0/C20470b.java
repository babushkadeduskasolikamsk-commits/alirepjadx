package qe0;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kw.AbstractC18807q;
import ne0.AbstractC19437f;
import ne0.C19441j;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: qe0.b */
/* loaded from: classes3.dex */
public final class C20470b implements FusionFunction {

    /* renamed from: a */
    public static final C20470b f60197a = new C20470b();

    /* renamed from: b */
    public static final C22840a f60198b = C22296b.f66285d.m71136p();

    /* renamed from: c */
    public static final boolean f60199c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Object objM60518m;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        String str = objM32868b instanceof String ? (String) objM32868b : null;
        if (str == null) {
            return null;
        }
        Object objM32868b2 = args.m32868b(1, fusionScope);
        String str2 = objM32868b2 instanceof String ? (String) objM32868b2 : null;
        if (str2 == null) {
            return null;
        }
        Object objM32868b3 = args.m32868b(2, fusionScope);
        IntRange intRange = new IntRange(3, args.m32872g());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            Object objM32868b4 = args.m32868b(((IntIterator) it).nextInt(), fusionScope);
            if (objM32868b4 == null || (objM60518m = AbstractC18807q.m60518m(objM32868b4)) == null) {
                return null;
            }
            arrayList.add(objM60518m);
        }
        AbstractC19437f.m62344b(context).m62339b().m62359d(context, C19441j.m62350b(str2), str, arrayList, objM32868b3);
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f60199c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f60198b;
    }
}
