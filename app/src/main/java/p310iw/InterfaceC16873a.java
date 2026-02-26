package p310iw;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: iw.a */
/* loaded from: classes.dex */
public interface InterfaceC16873a {

    /* renamed from: iw.a$a */
    public static final class a {
        /* renamed from: a */
        public static Object m55867a(InterfaceC16873a interfaceC16873a, long j11, FusionScope fusionScope, FusionFunction.Args args) {
            Intrinsics.checkNotNullParameter(args, "args");
            IntRange intRange = new IntRange(0, args.m32872g());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                arrayList.add(args.m32868b(((IntIterator) it).nextInt(), fusionScope));
            }
            return interfaceC16873a.mo51186b(j11, arrayList);
        }
    }

    /* renamed from: a */
    Object mo51185a(long j11, FusionScope fusionScope, FusionFunction.Args args);

    /* renamed from: b */
    Object mo51186b(long j11, List list);
}
