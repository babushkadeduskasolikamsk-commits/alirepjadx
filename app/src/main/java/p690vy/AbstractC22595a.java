package p690vy;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kw.AbstractC18807q;
import p400lw.C18991e;

/* renamed from: vy.a */
/* loaded from: classes.dex */
public abstract class AbstractC22595a {
    /* renamed from: a */
    public static final List m71995a(FusionFunction.Args args, FusionScope fusionScope, int i11) {
        Intrinsics.checkNotNullParameter(args, "<this>");
        IntRange intRange = new IntRange(i11, args.m32872g());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            Object objM32868b = args.m32868b(((IntIterator) it).nextInt(), fusionScope);
            arrayList.add(objM32868b != null ? AbstractC18807q.m60518m(objM32868b) : null);
        }
        return C18991e.m60937b(arrayList);
    }
}
