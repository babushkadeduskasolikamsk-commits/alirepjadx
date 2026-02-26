package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlinx.datetime.internal.format.parser.j */
/* loaded from: classes6.dex */
public abstract class AbstractC18640j {

    /* renamed from: kotlinx.datetime.internal.format.parser.j$a */
    public static final class a {

        /* renamed from: a */
        public final Object f54120a;

        /* renamed from: b */
        public final C18642l f54121b;

        /* renamed from: c */
        public final int f54122c;

        public a(Object obj, C18642l parserStructure, int i11) {
            Intrinsics.checkNotNullParameter(parserStructure, "parserStructure");
            this.f54120a = obj;
            this.f54121b = parserStructure;
            this.f54122c = i11;
        }

        /* renamed from: a */
        public final int m59913a() {
            return this.f54122c;
        }

        /* renamed from: b */
        public final Object m59914b() {
            return this.f54120a;
        }

        /* renamed from: c */
        public final C18642l m59915c() {
            return this.f54121b;
        }
    }

    /* renamed from: kotlinx.datetime.internal.format.parser.j$b */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((C18638h) obj2).m59905b()), Integer.valueOf(((C18638h) obj).m59905b()));
        }
    }

    /* renamed from: a */
    public static C18642l m59910a(C18642l commands) {
        Intrinsics.checkNotNullParameter(commands, "commands");
        return commands;
    }

    /* renamed from: b */
    public static final InterfaceC18633c m59911b(C18642l c18642l, CharSequence input, InterfaceC18633c initialContainer, int i11) throws ParseException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(initialContainer, "initialContainer");
        ArrayList arrayList = new ArrayList();
        List listMutableListOf = CollectionsKt.mutableListOf(new a(initialContainer, c18642l, i11));
        while (true) {
            a aVar = (a) CollectionsKt.removeLastOrNull(listMutableListOf);
            if (aVar == null) {
                if (arrayList.size() > 1) {
                    CollectionsKt.sortWith(arrayList, new b());
                }
                throw new ParseException(arrayList);
            }
            InterfaceC18633c interfaceC18633c = (InterfaceC18633c) ((InterfaceC18633c) aVar.m59914b()).copy();
            int iM59913a = aVar.m59913a();
            C18642l c18642lM59915c = aVar.m59915c();
            int size = c18642lM59915c.m59917b().size();
            int i12 = 0;
            while (true) {
                if (i12 < size) {
                    Object objMo59872a = ((InterfaceC18641k) c18642lM59915c.m59917b().get(i12)).mo59872a(interfaceC18633c, input, iM59913a);
                    if (objMo59872a instanceof Integer) {
                        iM59913a = ((Number) objMo59872a).intValue();
                        i12++;
                    } else {
                        if (!(objMo59872a instanceof C18638h)) {
                            throw new IllegalStateException(("Unexpected parse result: " + objMo59872a).toString());
                        }
                        arrayList.add((C18638h) objMo59872a);
                    }
                } else if (!c18642lM59915c.m59916a().isEmpty()) {
                    int size2 = c18642lM59915c.m59916a().size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i13 = size2 - 1;
                            listMutableListOf.add(new a(interfaceC18633c, (C18642l) c18642lM59915c.m59916a().get(size2), iM59913a));
                            if (i13 < 0) {
                                break;
                            }
                            size2 = i13;
                        }
                    }
                } else {
                    if (iM59913a == input.length()) {
                        return interfaceC18633c;
                    }
                    arrayList.add(new C18638h(iM59913a, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.Parser$parse$1$3
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "There is more input to consume";
                        }
                    }));
                }
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC18633c m59912c(C18642l c18642l, CharSequence charSequence, InterfaceC18633c interfaceC18633c, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m59911b(c18642l, charSequence, interfaceC18633c, i11);
    }
}
