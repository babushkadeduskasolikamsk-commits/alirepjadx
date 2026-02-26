package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import oa0.AbstractC19622h;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class NumberSpanParserOperation implements InterfaceC18641k {

    /* renamed from: a */
    public final List f54092a;

    /* renamed from: b */
    public final int f54093b;

    /* renamed from: c */
    public final boolean f54094c;

    public NumberSpanParserOperation(List consumers) {
        boolean z11;
        boolean z12;
        int i11;
        Intrinsics.checkNotNullParameter(consumers, "consumers");
        this.f54092a = consumers;
        Iterator it = consumers.iterator();
        int i12 = 0;
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                break;
            }
            Integer numMo59895b = ((AbstractC18635e) it.next()).mo59895b();
            if (numMo59895b != null) {
                iIntValue = numMo59895b.intValue();
            }
            i12 += iIntValue;
        }
        this.f54093b = i12;
        List list = this.f54092a;
        if ((list instanceof Collection) && list.isEmpty()) {
            z11 = false;
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((AbstractC18635e) it2.next()).mo59895b() == null) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        this.f54094c = z11;
        List list2 = this.f54092a;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z12 = true;
        } else {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Integer numMo59895b2 = ((AbstractC18635e) it3.next()).mo59895b();
                if (!((numMo59895b2 != null ? numMo59895b2.intValue() : Integer.MAX_VALUE) > 0)) {
                    z12 = false;
                    break;
                }
            }
            z12 = true;
        }
        if (!z12) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        List list3 = this.f54092a;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            i11 = 0;
        } else {
            Iterator it4 = list3.iterator();
            i11 = 0;
            while (it4.hasNext()) {
                if ((((AbstractC18635e) it4.next()).mo59895b() == null) && (i11 = i11 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i11 <= 1) {
            return;
        }
        List list4 = this.f54092a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list4) {
            if (((AbstractC18635e) obj).mo59895b() == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((AbstractC18635e) it5.next()).m59896c());
        }
        throw new IllegalArgumentException(("At most one variable-length numeric field in a row is allowed, but got several: " + arrayList2 + ". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.").toString());
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18641k
    /* renamed from: a */
    public Object mo59872a(Object obj, CharSequence input, int i11) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.f54093b + i11 > input.length()) {
            return AbstractC18639i.f54119a.m59908a(i11, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Unexpected end of input: yet to parse " + this.this$0.m59874d();
                }
            });
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        while (intRef.element + i11 < input.length() && AbstractC19622h.m62647b(input.charAt(intRef.element + i11))) {
            intRef.element++;
        }
        if (intRef.element < this.f54093b) {
            return AbstractC18639i.f54119a.m59908a(i11, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Only found " + intRef.element + " digits in a row, but need to parse " + this.m59874d();
                }
            });
        }
        int size = this.f54092a.size();
        final int i12 = 0;
        while (i12 < size) {
            Integer numMo59895b = ((AbstractC18635e) this.f54092a.get(i12)).mo59895b();
            int iIntValue = (numMo59895b != null ? numMo59895b.intValue() : (intRef.element - this.f54093b) + 1) + i11;
            final InterfaceC18637g interfaceC18637gMo59894a = ((AbstractC18635e) this.f54092a.get(i12)).mo59894a(obj, input, i11, iIntValue);
            if (interfaceC18637gMo59894a != null) {
                final String string = input.subSequence(i11, iIntValue).toString();
                return AbstractC18639i.f54119a.m59908a(i11, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Can not interpret the string '" + string + "' as " + ((AbstractC18635e) this.m59873c().get(i12)).m59896c() + ": " + interfaceC18637gMo59894a.mo59903a();
                    }
                });
            }
            i12++;
            i11 = iIntValue;
        }
        return AbstractC18639i.f54119a.m59909b(i11);
    }

    /* renamed from: c */
    public final List m59873c() {
        return this.f54092a;
    }

    /* renamed from: d */
    public final String m59874d() {
        List<AbstractC18635e> list = this.f54092a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AbstractC18635e abstractC18635e : list) {
            StringBuilder sb2 = new StringBuilder();
            Integer numMo59895b = abstractC18635e.mo59895b();
            sb2.append(numMo59895b == null ? "at least one digit" : numMo59895b + " digits");
            sb2.append(" for ");
            sb2.append(abstractC18635e.m59896c());
            arrayList.add(sb2.toString());
        }
        if (this.f54094c) {
            return "a number with at least " + this.f54093b + " digits: " + arrayList;
        }
        return "a number with exactly " + this.f54093b + " digits: " + arrayList;
    }

    public String toString() {
        return m59874d();
    }
}
