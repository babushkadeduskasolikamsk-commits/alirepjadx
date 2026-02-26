package kotlinx.datetime.internal.format;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.OptionalFormatStructure;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.C18644n;
import kotlinx.datetime.internal.format.parser.ParserKt;
import pa0.C20116b;
import pa0.C20117c;
import pa0.InterfaceC20119e;

/* loaded from: classes6.dex */
public final class OptionalFormatStructure implements InterfaceC18647r {

    /* renamed from: a */
    public final String f54054a;

    /* renamed from: b */
    public final InterfaceC18625n f54055b;

    /* renamed from: c */
    public final List f54056c;

    /* renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure$a */
    public static final class C18611a {

        /* renamed from: c */
        public static final a f54057c = new a(null);

        /* renamed from: a */
        public final InterfaceC18613b f54058a;

        /* renamed from: b */
        public final Object f54059b;

        /* renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final C18611a m59852a(InterfaceC18624m field) {
                Intrinsics.checkNotNullParameter(field, "field");
                Object defaultValue = field.getDefaultValue();
                if (defaultValue != null) {
                    return new C18611a(field.mo59866a(), defaultValue, null);
                }
                throw new IllegalArgumentException(("The field '" + field.getName() + "' does not define a default value").toString());
            }

            public a() {
            }
        }

        public /* synthetic */ C18611a(InterfaceC18613b interfaceC18613b, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC18613b, obj);
        }

        public C18611a(InterfaceC18613b interfaceC18613b, Object obj) {
            this.f54058a = interfaceC18613b;
            this.f54059b = obj;
        }
    }

    public OptionalFormatStructure(String onZero, InterfaceC18625n format) {
        Intrinsics.checkNotNullParameter(onZero, "onZero");
        Intrinsics.checkNotNullParameter(format, "format");
        this.f54054a = onZero;
        this.f54055b = format;
        List listM59869b = AbstractC18626o.m59869b(format);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM59869b, 10));
        Iterator it = listM59869b.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC18622k) it.next()).mo59838c());
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
        Iterator it2 = listDistinct.iterator();
        while (it2.hasNext()) {
            arrayList2.add(C18611a.f54057c.m59852a((InterfaceC18624m) it2.next()));
        }
        this.f54056c = arrayList2;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: a */
    public InterfaceC20119e mo59847a() {
        InterfaceC20119e interfaceC20119eMo59847a = this.f54055b.mo59847a();
        List<C18611a> list = this.f54056c;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (C18611a c18611a : list) {
            arrayList.add(new C18618g(c18611a.f54059b, new C18610x66a7504a(c18611a.f54058a)));
        }
        InterfaceC18648s interfaceC18648sM59919a = AbstractC18649t.m59919a(arrayList);
        return interfaceC18648sM59919a instanceof C18651v ? new C20117c(this.f54054a) : new C20116b(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m57998to(new OptionalFormatStructure$formatter$1(interfaceC18648sM59919a), new C20117c(this.f54054a)), TuplesKt.m57998to(new OptionalFormatStructure$formatter$2(C18651v.f54137a), interfaceC20119eMo59847a)}));
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: b */
    public C18642l mo59848b() {
        return new C18642l(CollectionsKt.emptyList(), CollectionsKt.listOf((Object[]) new C18642l[]{this.f54055b.mo59848b(), ParserKt.m59876b(CollectionsKt.listOf((Object[]) new C18642l[]{new C18621j(this.f54054a).mo59848b(), new C18642l(this.f54056c.isEmpty() ? CollectionsKt.emptyList() : CollectionsKt.listOf(new C18644n(new Function1<Object, Unit>() { // from class: kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object obj) {
                for (OptionalFormatStructure.C18611a c18611a : this.this$0.f54056c) {
                    c18611a.f54058a.mo59844c(obj, c18611a.f54059b);
                }
            }
        })), CollectionsKt.emptyList())}))}));
    }

    /* renamed from: d */
    public final InterfaceC18625n m59849d() {
        return this.f54055b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof OptionalFormatStructure)) {
            return false;
        }
        OptionalFormatStructure optionalFormatStructure = (OptionalFormatStructure) obj;
        return Intrinsics.areEqual(this.f54054a, optionalFormatStructure.f54054a) && Intrinsics.areEqual(this.f54055b, optionalFormatStructure.f54055b);
    }

    public int hashCode() {
        return (this.f54054a.hashCode() * 31) + this.f54055b.hashCode();
    }

    public String toString() {
        return "Optional(" + this.f54054a + AVFSCacheConstants.COMMA_SEP + this.f54055b + ')';
    }
}
