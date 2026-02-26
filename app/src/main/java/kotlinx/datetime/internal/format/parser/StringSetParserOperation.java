package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.StringSetParserOperation;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class StringSetParserOperation implements InterfaceC18641k {

    /* renamed from: a */
    public final InterfaceC18631a f54101a;

    /* renamed from: b */
    public final String f54102b;

    /* renamed from: c */
    public final C18629a f54103c;

    /* renamed from: kotlinx.datetime.internal.format.parser.StringSetParserOperation$b */
    public static final class C18630b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((String) ((Pair) obj).getFirst(), (String) ((Pair) obj2).getFirst());
        }
    }

    public StringSetParserOperation(Collection strings, InterfaceC18631a setter, String whatThisExpects) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(whatThisExpects, "whatThisExpects");
        this.f54101a = setter;
        this.f54102b = whatThisExpects;
        byte b11 = 0;
        byte b12 = 0;
        boolean z11 = false;
        int i11 = 3;
        this.f54103c = new C18629a(null, z11, i11, 0 == true ? 1 : 0);
        Iterator it = strings.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() <= 0) {
                throw new IllegalArgumentException(("Found an empty string in " + this.f54102b).toString());
            }
            C18629a c18629a = this.f54103c;
            int length = str.length();
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = str.charAt(i12);
                List listM59891a = c18629a.m59891a();
                final String strValueOf = String.valueOf(cCharAt);
                int iBinarySearch = CollectionsKt.binarySearch(listM59891a, 0, listM59891a.size(), new Function1<Pair<? extends String, ? extends C18629a>, Integer>() { // from class: kotlinx.datetime.internal.format.parser.StringSetParserOperation$special$$inlined$binarySearchBy$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Integer invoke(Pair<? extends String, ? extends StringSetParserOperation.C18629a> pair) {
                        return Integer.valueOf(ComparisonsKt.compareValues(pair.getFirst(), strValueOf));
                    }
                });
                if (iBinarySearch < 0) {
                    C18629a c18629a2 = new C18629a(b12 == true ? 1 : 0, z11, i11, b11 == true ? 1 : 0);
                    c18629a.m59891a().add((-iBinarySearch) - 1, TuplesKt.m57998to(String.valueOf(cCharAt), c18629a2));
                    c18629a = c18629a2;
                } else {
                    c18629a = (C18629a) ((Pair) c18629a.m59891a().get(iBinarySearch)).getSecond();
                }
            }
            if (c18629a.m59892b()) {
                throw new IllegalArgumentException(("The string '" + str + "' was passed several times").toString());
            }
            c18629a.m59893c(true);
        }
        m59889b(this.f54103c);
    }

    /* renamed from: b */
    public static final void m59889b(C18629a c18629a) {
        Iterator it = c18629a.m59891a().iterator();
        while (it.hasNext()) {
            m59889b((C18629a) ((Pair) it.next()).component2());
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : c18629a.m59891a()) {
            String str = (String) pair.component1();
            C18629a c18629a2 = (C18629a) pair.component2();
            if (c18629a2.m59892b() || c18629a2.m59891a().size() != 1) {
                arrayList.add(TuplesKt.m57998to(str, c18629a2));
            } else {
                Pair pair2 = (Pair) CollectionsKt.single(c18629a2.m59891a());
                String str2 = (String) pair2.component1();
                arrayList.add(TuplesKt.m57998to(str + str2, (C18629a) pair2.component2()));
            }
        }
        c18629a.m59891a().clear();
        c18629a.m59891a().addAll(CollectionsKt.sortedWith(arrayList, new C18630b()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        r1.element += r6.length();
        r0 = r3;
        r13 = r5;
     */
    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18641k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo59872a(java.lang.Object r12, java.lang.CharSequence r13, final int r14) {
        /*
            r11 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            kotlinx.datetime.internal.format.parser.StringSetParserOperation$a r0 = r11.f54103c
            kotlin.jvm.internal.Ref$IntRef r1 = new kotlin.jvm.internal.Ref$IntRef
            r1.<init>()
            r1.element = r14
            r2 = 0
        Lf:
            int r3 = r1.element
            int r4 = r13.length()
            if (r3 > r4) goto L5e
            boolean r3 = r0.m59892b()
            if (r3 == 0) goto L23
            int r2 = r1.element
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L23:
            java.util.List r0 = r0.m59891a()
            java.util.Iterator r0 = r0.iterator()
        L2b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L5e
            java.lang.Object r3 = r0.next()
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r4 = r3.component1()
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r3 = r3.component2()
            kotlinx.datetime.internal.format.parser.StringSetParserOperation$a r3 = (kotlinx.datetime.internal.format.parser.StringSetParserOperation.C18629a) r3
            int r7 = r1.element
            r9 = 4
            r10 = 0
            r8 = 0
            r5 = r13
            boolean r13 = kotlin.text.StringsKt.startsWith$default(r5, r6, r7, r8, r9, r10)
            if (r13 == 0) goto L5c
            int r13 = r1.element
            int r0 = r6.length()
            int r13 = r13 + r0
            r1.element = r13
            r0 = r3
            r13 = r5
            goto Lf
        L5c:
            r13 = r5
            goto L2b
        L5e:
            r5 = r13
            if (r2 == 0) goto L78
            kotlinx.datetime.internal.format.parser.a r13 = r11.f54101a
            int r0 = r2.intValue()
            java.lang.CharSequence r0 = r5.subSequence(r14, r0)
            java.lang.String r0 = r0.toString()
            int r1 = r2.intValue()
            java.lang.Object r12 = kotlinx.datetime.internal.format.parser.ParserOperationKt.m59882c(r13, r12, r0, r14, r1)
            return r12
        L78:
            kotlinx.datetime.internal.format.parser.i$a r12 = kotlinx.datetime.internal.format.parser.AbstractC18639i.f54119a
            kotlinx.datetime.internal.format.parser.StringSetParserOperation$consume$1 r13 = new kotlinx.datetime.internal.format.parser.StringSetParserOperation$consume$1
            r13.<init>()
            java.lang.Object r12 = r12.m59908a(r14, r13)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.datetime.internal.format.parser.StringSetParserOperation.mo59872a(java.lang.Object, java.lang.CharSequence, int):java.lang.Object");
    }

    /* renamed from: kotlinx.datetime.internal.format.parser.StringSetParserOperation$a */
    public static final class C18629a {

        /* renamed from: a */
        public final List f54104a;

        /* renamed from: b */
        public boolean f54105b;

        public C18629a(List children, boolean z11) {
            Intrinsics.checkNotNullParameter(children, "children");
            this.f54104a = children;
            this.f54105b = z11;
        }

        /* renamed from: a */
        public final List m59891a() {
            return this.f54104a;
        }

        /* renamed from: b */
        public final boolean m59892b() {
            return this.f54105b;
        }

        /* renamed from: c */
        public final void m59893c(boolean z11) {
            this.f54105b = z11;
        }

        public /* synthetic */ C18629a(List list, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? new ArrayList() : list, (i11 & 2) != 0 ? false : z11);
        }
    }
}
