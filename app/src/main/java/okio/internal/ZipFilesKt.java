package okio.internal;

import com.alibaba.wireless.security.SecExceptionCode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.p369io.CloseableKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okio.AbstractC19789i;
import okio.AbstractC19801k;
import okio.AbstractC19818x;
import okio.C19778c0;
import okio.C19799j;
import okio.C19806m0;
import okio.InterfaceC19785g;

/* loaded from: classes6.dex */
public abstract class ZipFilesKt {

    /* renamed from: okio.internal.ZipFilesKt$a */
    public static final class C19791a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((C19798g) obj).m63949a(), ((C19798g) obj2).m63949a());
        }
    }

    /* renamed from: a */
    public static final Map m63902a(List list) {
        C19778c0 c19778c0M63770e = C19778c0.a.m63770e(C19778c0.f58428b, "/", false, 1, null);
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to(c19778c0M63770e, new C19798g(c19778c0M63770e, true, null, 0L, 0L, 0L, 0, null, 0L, SecExceptionCode.SEC_ERROR_DYN_STORE_DDPEX_KEY_VALUE_NOT_EXSIT, null)));
        for (C19798g c19798g : CollectionsKt.sortedWith(list, new C19791a())) {
            if (((C19798g) mapMutableMapOf.put(c19798g.m63949a(), c19798g)) == null) {
                while (true) {
                    C19778c0 c19778c0M63762l = c19798g.m63949a().m63762l();
                    if (c19778c0M63762l != null) {
                        C19798g c19798g2 = (C19798g) mapMutableMapOf.get(c19778c0M63762l);
                        if (c19798g2 != null) {
                            c19798g2.m63950b().add(c19798g.m63949a());
                            break;
                        }
                        C19798g c19798g3 = new C19798g(c19778c0M63762l, true, null, 0L, 0L, 0L, 0, null, 0L, SecExceptionCode.SEC_ERROR_DYN_STORE_DDPEX_KEY_VALUE_NOT_EXSIT, null);
                        mapMutableMapOf.put(c19778c0M63762l, c19798g3);
                        c19798g3.m63950b().add(c19798g.m63949a());
                        c19798g = c19798g3;
                    }
                }
            }
        }
        return mapMutableMapOf;
    }

    /* renamed from: b */
    public static final Long m63903b(int i11, int i12) {
        if (i12 == -1) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(((i11 >> 9) & 127) + 1980, ((i11 >> 5) & 15) - 1, i11 & 31, (i12 >> 11) & 31, (i12 >> 5) & 63, (i12 & 31) << 1);
        return Long.valueOf(gregorianCalendar.getTime().getTime());
    }

    /* renamed from: c */
    public static final String m63904c(int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i11, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        sb2.append(string);
        return sb2.toString();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: d */
    public static final C19806m0 m63905d(C19778c0 zipPath, AbstractC19801k fileSystem, Function1 predicate) {
        InterfaceC19785g interfaceC19785gM64009d;
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        AbstractC19789i abstractC19789iMo63890o = fileSystem.mo63890o(zipPath);
        try {
            long size = abstractC19789iMo63890o.size() - 22;
            if (size < 0) {
                throw new IOException("not a zip: size=" + abstractC19789iMo63890o.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                InterfaceC19785g interfaceC19785gM64009d2 = AbstractC19818x.m64009d(abstractC19789iMo63890o.m63865G(size));
                try {
                    if (interfaceC19785gM64009d2.mo63782F1() == 101010256) {
                        C19796e c19796eM63907f = m63907f(interfaceC19785gM64009d2);
                        String strMo63791M0 = interfaceC19785gM64009d2.mo63791M0(c19796eM63907f.m63946b());
                        interfaceC19785gM64009d2.close();
                        long j11 = size - 20;
                        if (j11 > 0) {
                            interfaceC19785gM64009d = AbstractC19818x.m64009d(abstractC19789iMo63890o.m63865G(j11));
                            try {
                                if (interfaceC19785gM64009d.mo63782F1() == 117853008) {
                                    int iMo63782F1 = interfaceC19785gM64009d.mo63782F1();
                                    long jMo63780E0 = interfaceC19785gM64009d.mo63780E0();
                                    if (interfaceC19785gM64009d.mo63782F1() != 1 || iMo63782F1 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    interfaceC19785gM64009d = AbstractC19818x.m64009d(abstractC19789iMo63890o.m63865G(jMo63780E0));
                                    try {
                                        int iMo63782F12 = interfaceC19785gM64009d.mo63782F1();
                                        if (iMo63782F12 != 101075792) {
                                            throw new IOException("bad zip: expected " + m63904c(101075792) + " but was " + m63904c(iMo63782F12));
                                        }
                                        c19796eM63907f = m63911j(interfaceC19785gM64009d, c19796eM63907f);
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(interfaceC19785gM64009d, null);
                                    } finally {
                                    }
                                }
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(interfaceC19785gM64009d, null);
                            } finally {
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        interfaceC19785gM64009d = AbstractC19818x.m64009d(abstractC19789iMo63890o.m63865G(c19796eM63907f.m63945a()));
                        try {
                            long jM63947c = c19796eM63907f.m63947c();
                            for (long j12 = 0; j12 < jM63947c; j12++) {
                                C19798g c19798gM63906e = m63906e(interfaceC19785gM64009d);
                                if (c19798gM63906e.m63954f() >= c19796eM63907f.m63945a()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (((Boolean) predicate.invoke(c19798gM63906e)).booleanValue()) {
                                    arrayList.add(c19798gM63906e);
                                }
                            }
                            Unit unit3 = Unit.INSTANCE;
                            CloseableKt.closeFinally(interfaceC19785gM64009d, null);
                            C19806m0 c19806m0 = new C19806m0(zipPath, fileSystem, m63902a(arrayList), strMo63791M0);
                            CloseableKt.closeFinally(abstractC19789iMo63890o, null);
                            return c19806m0;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } finally {
                            }
                        }
                    }
                    interfaceC19785gM64009d2.close();
                    size--;
                } finally {
                    interfaceC19785gM64009d2.close();
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } finally {
        }
    }

    /* renamed from: e */
    public static final C19798g m63906e(final InterfaceC19785g interfaceC19785g) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC19785g, "<this>");
        int iMo63782F1 = interfaceC19785g.mo63782F1();
        if (iMo63782F1 != 33639248) {
            throw new IOException("bad zip: expected " + m63904c(33639248) + " but was " + m63904c(iMo63782F1));
        }
        interfaceC19785g.skip(4L);
        short sMo63776C0 = interfaceC19785g.mo63776C0();
        int i11 = sMo63776C0 & UShort.MAX_VALUE;
        if ((sMo63776C0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m63904c(i11));
        }
        int iMo63776C0 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
        Long lM63903b = m63903b(interfaceC19785g.mo63776C0() & UShort.MAX_VALUE, interfaceC19785g.mo63776C0() & UShort.MAX_VALUE);
        long jMo63782F1 = interfaceC19785g.mo63782F1() & 4294967295L;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = interfaceC19785g.mo63782F1() & 4294967295L;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = interfaceC19785g.mo63782F1() & 4294967295L;
        int iMo63776C02 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
        int iMo63776C03 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
        int iMo63776C04 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
        interfaceC19785g.skip(8L);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.element = interfaceC19785g.mo63782F1() & 4294967295L;
        String strMo63791M0 = interfaceC19785g.mo63791M0(iMo63776C02);
        if (StringsKt.contains$default((CharSequence) strMo63791M0, (char) 0, false, 2, (Object) null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j11 = longRef2.element == 4294967295L ? 8 : 0L;
        if (longRef.element == 4294967295L) {
            j11 += 8;
        }
        if (longRef3.element == 4294967295L) {
            j11 += 8;
        }
        final long j12 = j11;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        m63908g(interfaceC19785g, iMo63776C03, new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt$readEntry$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l11) throws IOException {
                invoke(num.intValue(), l11.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i12, long j13) throws IOException {
                if (i12 == 1) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        throw new IOException("bad zip: zip64 extra repeated");
                    }
                    booleanRef2.element = true;
                    if (j13 < j12) {
                        throw new IOException("bad zip: zip64 extra too short");
                    }
                    Ref.LongRef longRef4 = longRef2;
                    long jMo63780E0 = longRef4.element;
                    if (jMo63780E0 == 4294967295L) {
                        jMo63780E0 = interfaceC19785g.mo63780E0();
                    }
                    longRef4.element = jMo63780E0;
                    Ref.LongRef longRef5 = longRef;
                    longRef5.element = longRef5.element == 4294967295L ? interfaceC19785g.mo63780E0() : 0L;
                    Ref.LongRef longRef6 = longRef3;
                    longRef6.element = longRef6.element == 4294967295L ? interfaceC19785g.mo63780E0() : 0L;
                }
            }
        });
        if (j12 <= 0 || booleanRef.element) {
            return new C19798g(C19778c0.a.m63770e(C19778c0.f58428b, "/", false, 1, null).m63764n(strMo63791M0), StringsKt.endsWith$default(strMo63791M0, "/", false, 2, (Object) null), interfaceC19785g.mo63791M0(iMo63776C04), jMo63782F1, longRef.element, longRef2.element, iMo63776C0, lM63903b, longRef3.element);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    /* renamed from: f */
    public static final C19796e m63907f(InterfaceC19785g interfaceC19785g) throws IOException {
        int iMo63776C0 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
        int iMo63776C02 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
        long jMo63776C0 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
        if (jMo63776C0 != (interfaceC19785g.mo63776C0() & UShort.MAX_VALUE) || iMo63776C0 != 0 || iMo63776C02 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC19785g.skip(4L);
        return new C19796e(jMo63776C0, 4294967295L & interfaceC19785g.mo63782F1(), interfaceC19785g.mo63776C0() & UShort.MAX_VALUE);
    }

    /* renamed from: g */
    public static final void m63908g(InterfaceC19785g interfaceC19785g, int i11, Function2 function2) throws IOException {
        long j11 = i11;
        while (j11 != 0) {
            if (j11 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iMo63776C0 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
            long jMo63776C0 = interfaceC19785g.mo63776C0() & 65535;
            long j12 = j11 - 4;
            if (j12 < jMo63776C0) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            interfaceC19785g.mo63786I0(jMo63776C0);
            long size = interfaceC19785g.mo63815f().size();
            function2.invoke(Integer.valueOf(iMo63776C0), Long.valueOf(jMo63776C0));
            long size2 = (interfaceC19785g.mo63815f().size() + jMo63776C0) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iMo63776C0);
            }
            if (size2 > 0) {
                interfaceC19785g.mo63815f().skip(size2);
            }
            j11 = j12 - jMo63776C0;
        }
    }

    /* renamed from: h */
    public static final C19799j m63909h(InterfaceC19785g interfaceC19785g, C19799j basicMetadata) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC19785g, "<this>");
        Intrinsics.checkNotNullParameter(basicMetadata, "basicMetadata");
        C19799j c19799jM63910i = m63910i(interfaceC19785g, basicMetadata);
        Intrinsics.checkNotNull(c19799jM63910i);
        return c19799jM63910i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static final C19799j m63910i(final InterfaceC19785g interfaceC19785g, C19799j c19799j) throws IOException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c19799j != null ? c19799j.m63959c() : 0;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        int iMo63782F1 = interfaceC19785g.mo63782F1();
        if (iMo63782F1 != 67324752) {
            throw new IOException("bad zip: expected " + m63904c(67324752) + " but was " + m63904c(iMo63782F1));
        }
        interfaceC19785g.skip(2L);
        short sMo63776C0 = interfaceC19785g.mo63776C0();
        int i11 = sMo63776C0 & UShort.MAX_VALUE;
        if ((sMo63776C0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m63904c(i11));
        }
        interfaceC19785g.skip(18L);
        int iMo63776C0 = interfaceC19785g.mo63776C0() & UShort.MAX_VALUE;
        interfaceC19785g.skip(interfaceC19785g.mo63776C0() & 65535);
        if (c19799j == null) {
            interfaceC19785g.skip(iMo63776C0);
            return null;
        }
        m63908g(interfaceC19785g, iMo63776C0, new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt$readOrSkipLocalHeader$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l11) throws IOException {
                invoke(num.intValue(), l11.longValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r10v3, types: [T, java.lang.Long] */
            public final void invoke(int i12, long j11) throws IOException {
                if (i12 == 21589) {
                    if (j11 < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    byte b11 = interfaceC19785g.readByte();
                    boolean z11 = (b11 & 1) == 1;
                    boolean z12 = (b11 & 2) == 2;
                    boolean z13 = (b11 & 4) == 4;
                    InterfaceC19785g interfaceC19785g2 = interfaceC19785g;
                    long j12 = z11 ? 5L : 1L;
                    if (z12) {
                        j12 += 4;
                    }
                    if (z13) {
                        j12 += 4;
                    }
                    if (j11 < j12) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z11) {
                        objectRef.element = Long.valueOf(interfaceC19785g2.mo63782F1() * 1000);
                    }
                    if (z12) {
                        objectRef2.element = Long.valueOf(interfaceC19785g.mo63782F1() * 1000);
                    }
                    if (z13) {
                        objectRef3.element = Long.valueOf(interfaceC19785g.mo63782F1() * 1000);
                    }
                }
            }
        });
        return new C19799j(c19799j.m63963g(), c19799j.m63962f(), null, c19799j.m63960d(), (Long) objectRef3.element, (Long) objectRef.element, (Long) objectRef2.element, null, 128, null);
    }

    /* renamed from: j */
    public static final C19796e m63911j(InterfaceC19785g interfaceC19785g, C19796e c19796e) throws IOException {
        interfaceC19785g.skip(12L);
        int iMo63782F1 = interfaceC19785g.mo63782F1();
        int iMo63782F12 = interfaceC19785g.mo63782F1();
        long jMo63780E0 = interfaceC19785g.mo63780E0();
        if (jMo63780E0 != interfaceC19785g.mo63780E0() || iMo63782F1 != 0 || iMo63782F12 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC19785g.skip(8L);
        return new C19796e(jMo63780E0, interfaceC19785g.mo63780E0(), c19796e.m63946b());
    }

    /* renamed from: k */
    public static final void m63912k(InterfaceC19785g interfaceC19785g) {
        Intrinsics.checkNotNullParameter(interfaceC19785g, "<this>");
        m63910i(interfaceC19785g, null);
    }
}
