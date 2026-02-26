package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.n */
/* loaded from: classes.dex */
public final class C8701n implements FusionFunction {

    /* renamed from: a */
    public static final C8701n f26884a = new C8701n();

    /* renamed from: b */
    public static final C22840a f26885b = C22295a.f66207d.m71099u();

    /* renamed from: c */
    public static final boolean f26886c = false;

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
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof List) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            int size = ((List) next).size();
            do {
                Object next2 = it.next();
                int size2 = ((List) next2).size();
                if (size > size2) {
                    next = next2;
                    size = size2;
                }
            } while (it.hasNext());
        }
        int size3 = ((List) next).size();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        for (int i11 = 0; i11 < size3; i11++) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((List) it2.next()).get(i11));
            }
            listCreateListBuilder.add(AbstractC18807q.m60512g(args.m32868b(1, FusionScope.f27302j.m33137a(fusionScope, i11, arrayList2))));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26886c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26885b;
    }
}
