package m90;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: m90.b */
/* loaded from: classes3.dex */
public final class C19063b implements FusionFunction {

    /* renamed from: a */
    public static final C19063b f55529a = new C19063b();

    /* renamed from: b */
    public static final C22840a f55530b = C14569a.f43033d.m51182v();

    /* renamed from: c */
    public static final boolean f55531c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        C19064c c19064cM61151d;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        List listM61152e = m61152e(args, fusionScope);
        Object obj = null;
        if (listM61152e == null || (c19064cM61151d = m61151d(args, fusionScope)) == null) {
            return null;
        }
        Iterator it = listM61152e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (c19064cM61151d.m61153a((List) next)) {
                obj = next;
                break;
            }
        }
        return Boolean.valueOf(obj != null);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f55531c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final C19064c m61151d(FusionFunction.Args args, FusionScope fusionScope) {
        Long lM60512g;
        Object objM32870e = args.m32870e(1, fusionScope);
        Object objM60518m = objM32870e != null ? AbstractC18807q.m60518m(objM32870e) : null;
        List list = objM60518m instanceof List ? (List) objM60518m : null;
        if (list == null || (lM60512g = AbstractC18807q.m60512g(args.m32868b(2, fusionScope))) == null) {
            return null;
        }
        long jLongValue = lM60512g.longValue();
        Long lM60512g2 = AbstractC18807q.m60512g(args.m32868b(3, fusionScope));
        if (lM60512g2 != null) {
            return new C19064c(list, (int) jLongValue, lM60512g2.longValue());
        }
        return null;
    }

    /* renamed from: e */
    public final List m61152e(FusionFunction.Args args, FusionScope fusionScope) {
        Object objM32868b = args.m32868b(0, fusionScope);
        Map map = objM32868b instanceof Map ? (Map) objM32868b : null;
        if (map == null) {
            return null;
        }
        Set setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            String strM60513h = AbstractC18807q.m60513h(it.next());
            List listSplit$default = strM60513h != null ? StringsKt.split$default((CharSequence) strM60513h, new String[]{","}, false, 0, 6, (Object) null) : null;
            if (listSplit$default != null) {
                arrayList.add(listSplit$default);
            }
        }
        return arrayList;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f55530b;
    }
}
