package kotlinx.datetime.internal.format.parser;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public abstract class ParserOperationKt {
    /* renamed from: a */
    public static final C18642l m59880a(int i11, int i12, InterfaceC18631a setter, String name) {
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        return new C18642l(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new C18642l[]{new C18642l(CollectionsKt.listOf(new NumberSpanParserOperation(CollectionsKt.listOf(new C18643m(i11, setter, name, i12)))), CollectionsKt.emptyList()), new C18642l(CollectionsKt.listOf((Object[]) new InterfaceC18641k[]{new PlainStringParserOperation("+"), new NumberSpanParserOperation(CollectionsKt.listOf(new C18645o(null, null, setter, name, false)))}), CollectionsKt.emptyList()), new C18642l(CollectionsKt.listOf((Object[]) new InterfaceC18641k[]{new PlainStringParserOperation("-"), new NumberSpanParserOperation(CollectionsKt.listOf(new C18645o(null, null, setter, name, true)))}), CollectionsKt.emptyList())}));
    }

    /* renamed from: b */
    public static final C18642l m59881b(Integer num, Integer num2, Integer num3, InterfaceC18631a setter, String name, Integer num4) {
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        List listMutableListOf = CollectionsKt.mutableListOf(m59884e(num, num2, num3, setter, name, true));
        if (num4 != null) {
            listMutableListOf.add(m59885f(num, num4, num3, setter, name, false, 32, null));
            listMutableListOf.add(new C18642l(CollectionsKt.listOf((Object[]) new InterfaceC18641k[]{new PlainStringParserOperation("+"), new NumberSpanParserOperation(CollectionsKt.listOf(new C18645o(Integer.valueOf(num4.intValue() + 1), num2, setter, name, false)))}), CollectionsKt.emptyList()));
        } else {
            listMutableListOf.add(m59885f(num, num2, num3, setter, name, false, 32, null));
        }
        return new C18642l(CollectionsKt.emptyList(), listMutableListOf);
    }

    /* renamed from: d */
    public static final Object m59883d(final InterfaceC18631a interfaceC18631a, Object obj, final Object obj2, int i11, int i12) {
        final Object objMo59844c = interfaceC18631a.mo59844c(obj, obj2);
        return objMo59844c == null ? AbstractC18639i.f54119a.m59909b(i12) : AbstractC18639i.f54119a.m59908a(i11, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.ParserOperationKt$setWithoutReassigning$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Attempting to assign conflicting values '" + objMo59844c + "' and '" + obj2 + "' to field '" + interfaceC18631a.getName() + '\'';
            }
        });
    }

    /* renamed from: e */
    public static final C18642l m59884e(Integer num, Integer num2, Integer num3, InterfaceC18631a setter, String name, boolean z11) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        int iIntValue2 = (num != null ? num.intValue() : 1) + (z11 ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z11) {
                iIntValue++;
            }
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        int iMin = Math.min(iIntValue, iIntValue3);
        if (iIntValue2 >= iMin) {
            return m59886g(z11, setter, name, iIntValue2, iIntValue);
        }
        C18642l c18642lM59886g = m59886g(z11, setter, name, iIntValue2, iIntValue2);
        while (iIntValue2 < iMin) {
            iIntValue2++;
            c18642lM59886g = new C18642l(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new C18642l[]{m59886g(z11, setter, name, iIntValue2, iIntValue2), ParserKt.m59876b(CollectionsKt.listOf((Object[]) new C18642l[]{new C18642l(CollectionsKt.listOf(new PlainStringParserOperation(" ")), CollectionsKt.emptyList()), c18642lM59886g}))}));
        }
        return iIntValue3 > iIntValue ? ParserKt.m59876b(CollectionsKt.listOf((Object[]) new C18642l[]{new C18642l(CollectionsKt.listOf(new PlainStringParserOperation(StringsKt.repeat(" ", iIntValue3 - iIntValue))), CollectionsKt.emptyList()), c18642lM59886g})) : iIntValue3 == iIntValue ? c18642lM59886g : new C18642l(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new C18642l[]{m59886g(z11, setter, name, iIntValue3 + 1, iIntValue), c18642lM59886g}));
    }

    /* renamed from: f */
    public static /* synthetic */ C18642l m59885f(Integer num, Integer num2, Integer num3, InterfaceC18631a interfaceC18631a, String str, boolean z11, int i11, Object obj) {
        return m59884e(num, num2, num3, interfaceC18631a, str, (i11 & 32) != 0 ? false : z11);
    }

    /* renamed from: g */
    public static final C18642l m59886g(boolean z11, InterfaceC18631a interfaceC18631a, String str, int i11, int i12) {
        if (i12 < (z11 ? 1 : 0) + 1) {
            throw new IllegalStateException("Check failed.");
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (z11) {
            listCreateListBuilder.add(new PlainStringParserOperation("-"));
        }
        listCreateListBuilder.add(new NumberSpanParserOperation(CollectionsKt.listOf(new C18645o(Integer.valueOf(i11 - (z11 ? 1 : 0)), Integer.valueOf(i12 - (z11 ? 1 : 0)), interfaceC18631a, str, z11))));
        return new C18642l(CollectionsKt.build(listCreateListBuilder), CollectionsKt.emptyList());
    }
}
