package com.fusion.functions.standard.string;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.string.k */
/* loaded from: classes.dex */
public final class C8766k implements FusionFunction {

    /* renamed from: a */
    public static final C8766k f27082a = new C8766k();

    /* renamed from: b */
    public static final C22840a f27083b = C22295a.f66207d.m71065i1();

    /* renamed from: c */
    public static final boolean f27084c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b == null || (strM60513h = AbstractC18807q.m60513h(objM32868b)) == null) {
            return CollectionsKt.emptyList();
        }
        Object objM32868b2 = args.m32868b(1, fusionScope);
        boolean zM60508c = objM32868b2 != null ? AbstractC18807q.m60508c(objM32868b2) : false;
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(2, fusionScope));
        int iLongValue = lM60512g != null ? (int) lM60512g.longValue() : 0;
        IntRange intRange = new IntRange(3, args.m32872g());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            Object objM32868b3 = args.m32868b(((IntIterator) it).nextInt(), fusionScope);
            arrayList.add(objM32868b3 != null ? AbstractC18807q.m60513h(objM32868b3) : null);
        }
        String[] strArr = (String[]) CollectionsKt.filterNotNull(arrayList).toArray(new String[0]);
        List<String> listSplit = StringsKt.split(strM60513h, (String[]) Arrays.copyOf(strArr, strArr.length), zM60508c, iLongValue);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = listSplit.iterator();
        while (it2.hasNext()) {
            arrayList2.add((String) it2.next());
        }
        return arrayList2;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27084c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27083b;
    }
}
