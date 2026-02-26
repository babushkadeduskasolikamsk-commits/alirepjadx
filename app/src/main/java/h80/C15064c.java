package h80;

import com.yandex.pay.base.api.MerchantData;
import f70.C14451a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import n70.AbstractC19398a;

/* renamed from: h80.c */
/* loaded from: classes4.dex */
public final class C15064c {

    /* renamed from: b */
    public static final a f44590b = new a(null);

    /* renamed from: a */
    public final MerchantData f44591a;

    /* renamed from: h80.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C15064c(MerchantData merchantData) {
        Intrinsics.checkNotNullParameter(merchantData, "merchantData");
        this.f44591a = merchantData;
    }

    /* renamed from: a */
    public final String m52621a() {
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) new CharRange('0', '9'));
        IntRange intRange = new IntRange(1, 8);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            Character ch2 = (Character) CollectionsKt.random(listPlus, Random.INSTANCE);
            ch2.charValue();
            arrayList.add(ch2);
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    /* renamed from: b */
    public final C14451a m52622b() {
        return new C14451a(this.f44591a.getId().getValue() + "." + m52621a() + "." + AbstractC19398a.m62160a().m51940b());
    }
}
