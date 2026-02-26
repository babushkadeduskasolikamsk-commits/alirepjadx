package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.m */
/* loaded from: classes.dex */
public final class C8700m implements FusionFunction {

    /* renamed from: a */
    public static final C8700m f26881a = new C8700m();

    /* renamed from: b */
    public static final C22840a f26882b = C22295a.f66207d.m71096t();

    /* renamed from: c */
    public static final boolean f26883c = false;

    /* renamed from: com.fusion.functions.standard.array.m$a */
    /* loaded from: classes4.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((C8703p) obj).m32896b()), Integer.valueOf(((C8703p) obj2).m32896b()));
        }
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        List list = objM32870e instanceof List ? (List) objM32870e : null;
        if (list == null) {
            return null;
        }
        int size = list.size();
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i11 = 0;
        for (Object obj : list2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new C8703p(i11 * size, obj, args, fusionScope));
            i11 = i12;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        for (int i13 = 0; i13 < size; i13++) {
            C8703p c8703p = (C8703p) mutableList.get(i13);
            int iLastIndexOf = mutableList.lastIndexOf(c8703p);
            if (iLastIndexOf >= 0) {
                C8703p c8703p2 = (C8703p) mutableList.get(iLastIndexOf);
                if (c8703p.m32896b() != c8703p2.m32896b()) {
                    mutableList.set(i13, new C8703p(c8703p2.m32896b() + 1, c8703p.m32895a(), args, fusionScope));
                }
            }
        }
        List listDistinct = CollectionsKt.distinct(CollectionsKt.sortedWith(mutableList, new a()));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
        Iterator it = listDistinct.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C8703p) it.next()).m32895a());
        }
        return CollectionsKt.toMutableList((Collection) arrayList2);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26883c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26882b;
    }
}
