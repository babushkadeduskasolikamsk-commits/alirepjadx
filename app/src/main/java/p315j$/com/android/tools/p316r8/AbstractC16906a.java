package p315j$.com.android.tools.p316r8;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.AbstractC16909b;
import p315j$.time.DateTimeException;
import p315j$.time.ZoneOffset;
import p315j$.time.chrono.AbstractC16918a;
import p315j$.time.chrono.AbstractC16924g;
import p315j$.time.chrono.C16914D;
import p315j$.time.chrono.C16930m;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.C16936s;
import p315j$.time.chrono.C16941x;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.chrono.ChronoLocalDateTime;
import p315j$.time.chrono.ChronoZonedDateTime;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.chrono.InterfaceC16928k;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.AbstractC17051b0;
import p315j$.util.C17092l;
import p315j$.util.C17093m;
import p315j$.util.C17094n;
import p315j$.util.C17095o;
import p315j$.util.C17098r;
import p315j$.util.C17361u;
import p315j$.util.C17365y;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.List;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.Spliterators;
import p315j$.util.concurrent.C17064l;
import p315j$.util.concurrent.C17072t;
import p315j$.util.concurrent.ConcurrentHashMap;
import p315j$.util.function.C17081b;
import p315j$.util.function.C17083d;
import p315j$.util.function.C17084e;
import p315j$.util.function.C17085f;
import sun.misc.Unsafe;

/* renamed from: j$.com.android.tools.r8.a */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16906a {
    /* renamed from: O */
    public static /* synthetic */ int m55932O(long j11) {
        int i11 = (int) j11;
        if (j11 == i11) {
            return i11;
        }
        throw new ArithmeticException();
    }

    /* renamed from: P */
    public static /* synthetic */ long m55933P(long j11, long j12) {
        long j13 = j11 + j12;
        if (((j12 ^ j11) < 0) || ((j11 ^ j13) >= 0)) {
            return j13;
        }
        throw new ArithmeticException();
    }

    /* renamed from: Q */
    public static /* synthetic */ List m55934Q(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(Objects.requireNonNull(obj));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: R */
    public static /* synthetic */ Map.Entry m55935R(Object obj, Object obj2) {
        return new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull(obj), Objects.requireNonNull(obj2));
    }

    /* renamed from: S */
    public static /* synthetic */ boolean m55936S(Unsafe unsafe, Object obj, long j11, C17064l c17064l) {
        while (true) {
            Unsafe unsafe2 = unsafe;
            Object obj2 = obj;
            long j12 = j11;
            C17064l c17064l2 = c17064l;
            if (unsafe2.compareAndSwapObject(obj2, j12, (Object) null, c17064l2)) {
                return true;
            }
            if (unsafe2.getObject(obj2, j12) != null) {
                return false;
            }
            unsafe = unsafe2;
            obj = obj2;
            j11 = j12;
            c17064l = c17064l2;
        }
    }

    /* renamed from: T */
    public static /* synthetic */ long m55937T(long j11, long j12) {
        long j13 = j11 % j12;
        if (j13 == 0) {
            return 0L;
        }
        return (((j11 ^ j12) >> 63) | 1) > 0 ? j13 : j13 + j12;
    }

    /* renamed from: U */
    public static /* synthetic */ long m55938U(long j11, long j12) {
        long j13 = j11 / j12;
        return (j11 - (j12 * j13) != 0 && (((j11 ^ j12) >> 63) | 1) < 0) ? j13 - 1 : j13;
    }

    /* renamed from: V */
    public static /* synthetic */ long m55939V(long j11, long j12) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j12) + Long.numberOfLeadingZeros(j12) + Long.numberOfLeadingZeros(~j11) + Long.numberOfLeadingZeros(j11);
        if (iNumberOfLeadingZeros > 65) {
            return j11 * j12;
        }
        if (iNumberOfLeadingZeros >= 64) {
            if ((j11 >= 0) | (j12 != Long.MIN_VALUE)) {
                long j13 = j11 * j12;
                if (j11 == 0 || j13 / j11 == j12) {
                    return j13;
                }
            }
        }
        throw new ArithmeticException();
    }

    /* renamed from: W */
    public static /* synthetic */ long m55940W(long j11, long j12) {
        long j13 = j11 - j12;
        if (((j12 ^ j11) >= 0) || ((j11 ^ j13) >= 0)) {
            return j13;
        }
        throw new ArithmeticException();
    }

    /* renamed from: I */
    public static Optional m55926I(p315j$.util.Optional optional) {
        if (optional == null) {
            return null;
        }
        if (optional.isPresent()) {
            return Optional.of(optional.get());
        }
        return Optional.empty();
    }

    /* renamed from: E */
    public static p315j$.util.Optional m55922E(Optional optional) {
        if (optional == null) {
            return null;
        }
        if (!optional.isPresent()) {
            return p315j$.util.Optional.f49731b;
        }
        return new p315j$.util.Optional(optional.get());
    }

    /* renamed from: F */
    public static C17092l m55923F(OptionalDouble optionalDouble) {
        if (optionalDouble == null) {
            return null;
        }
        if (!optionalDouble.isPresent()) {
            return C17092l.f49877c;
        }
        return new C17092l(optionalDouble.getAsDouble());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.b] */
    /* renamed from: e */
    public static C17081b m55948e(final DoubleConsumer doubleConsumer, final DoubleConsumer doubleConsumer2) {
        Objects.requireNonNull(doubleConsumer2);
        return new DoubleConsumer() { // from class: j$.util.function.b
            public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer3) {
                return AbstractC16906a.m55948e(this, doubleConsumer3);
            }

            @Override // java.util.function.DoubleConsumer
            public final void accept(double d11) {
                doubleConsumer.accept(d11);
                doubleConsumer2.accept(d11);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.d] */
    /* renamed from: f */
    public static C17083d m55949f(final IntConsumer intConsumer, final IntConsumer intConsumer2) {
        Objects.requireNonNull(intConsumer2);
        return new IntConsumer() { // from class: j$.util.function.d
            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer3) {
                return AbstractC16906a.m55949f(this, intConsumer3);
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i11) {
                intConsumer.accept(i11);
                intConsumer2.accept(i11);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.e] */
    /* renamed from: g */
    public static C17084e m55950g(final LongConsumer longConsumer, final LongConsumer longConsumer2) {
        Objects.requireNonNull(longConsumer2);
        return new LongConsumer() { // from class: j$.util.function.e
            public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer3) {
                return AbstractC16906a.m55950g(this, longConsumer3);
            }

            @Override // java.util.function.LongConsumer
            public final void accept(long j11) {
                longConsumer.accept(j11);
                longConsumer2.accept(j11);
            }
        };
    }

    /* renamed from: H */
    public static C17094n m55925H(OptionalLong optionalLong) {
        if (optionalLong == null) {
            return null;
        }
        if (!optionalLong.isPresent()) {
            return C17094n.f49883c;
        }
        return new C17094n(optionalLong.getAsLong());
    }

    /* renamed from: b */
    public static C17085f m55945b(Predicate predicate, Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new C17085f(predicate, predicate2, 0);
    }

    /* renamed from: c */
    public static C17072t m55946c(BiConsumer biConsumer, BiConsumer biConsumer2) {
        Objects.requireNonNull(biConsumer2);
        return new C17072t(1, biConsumer, biConsumer2);
    }

    /* renamed from: d */
    public static C17072t m55947d(BiFunction biFunction, Function function) {
        Objects.requireNonNull(function);
        return new C17072t(biFunction, function);
    }

    /* renamed from: G */
    public static C17093m m55924G(OptionalInt optionalInt) {
        if (optionalInt == null) {
            return null;
        }
        if (!optionalInt.isPresent()) {
            return C17093m.f49880c;
        }
        return new C17093m(optionalInt.getAsInt());
    }

    /* renamed from: u */
    public static C17085f m55964u(Predicate predicate, Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new C17085f(predicate, predicate2, 1);
    }

    /* renamed from: X */
    public static String m55941X(Object obj, Object obj2) {
        String string;
        String string2;
        String str = "null";
        if (obj == null || (string = obj.toString()) == null) {
            string = "null";
        }
        int length = string.length();
        if (obj2 != null && (string2 = obj2.toString()) != null) {
            str = string2;
        }
        int length2 = str.length();
        char[] cArr = new char[length + length2 + 1];
        string.getChars(0, length, cArr, 0);
        cArr[length] = '=';
        str.getChars(0, length2, cArr, length + 1);
        return new String(cArr);
    }

    /* renamed from: J */
    public static OptionalDouble m55927J(C17092l c17092l) {
        if (c17092l == null) {
            return null;
        }
        boolean z11 = c17092l.f49878a;
        if (!z11) {
            return OptionalDouble.empty();
        }
        if (z11) {
            return OptionalDouble.of(c17092l.f49879b);
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: K */
    public static OptionalInt m55928K(C17093m c17093m) {
        if (c17093m == null) {
            return null;
        }
        boolean z11 = c17093m.f49881a;
        if (!z11) {
            return OptionalInt.empty();
        }
        if (z11) {
            return OptionalInt.of(c17093m.f49882b);
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: L */
    public static OptionalLong m55929L(C17094n c17094n) {
        if (c17094n == null) {
            return null;
        }
        boolean z11 = c17094n.f49884a;
        if (!z11) {
            return OptionalLong.empty();
        }
        if (z11) {
            return OptionalLong.of(c17094n.f49885b);
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: t */
    public static boolean m55963t(InterfaceC16928k interfaceC16928k, TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.ERA : temporalField != null && temporalField.mo56224h(interfaceC16928k);
    }

    /* renamed from: N */
    public static InterfaceC16927j m55931N(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        return (InterfaceC16927j) Objects.requireNonNullElse((InterfaceC16927j) temporalAccessor.mo55984D(AbstractC17008p.f49646b), C16934q.f49465c);
    }

    /* renamed from: Z */
    public static Spliterator m55943Z(Collection collection) {
        if (collection instanceof p315j$.util.Collection) {
            return ((p315j$.util.Collection) collection).spliterator();
        }
        if (collection instanceof LinkedHashSet) {
            return Spliterators.spliterator((LinkedHashSet) collection, 17);
        }
        if (!(collection instanceof SortedSet)) {
            return collection instanceof Set ? Spliterators.spliterator((Set) collection, 1) : collection instanceof List ? List.CC.$default$spliterator((java.util.List) collection) : Spliterators.spliterator(collection, 0);
        }
        SortedSet sortedSet = (SortedSet) collection;
        return new C17365y(sortedSet, sortedSet);
    }

    /* renamed from: n */
    public static int m55957n(ChronoZonedDateTime chronoZonedDateTime, TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            int i11 = AbstractC16924g.f49442a[((ChronoField) temporalField).ordinal()];
            if (i11 == 1) {
                throw new C17010r("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i11 == 2) {
                return chronoZonedDateTime.mo56076f().getTotalSeconds();
            }
            return chronoZonedDateTime.mo56077n().mo55986h(temporalField);
        }
        return AbstractC17008p.m56234a(chronoZonedDateTime, temporalField);
    }

    /* renamed from: o */
    public static int m55958o(InterfaceC16928k interfaceC16928k, TemporalField temporalField) {
        if (temporalField == ChronoField.ERA) {
            return interfaceC16928k.getValue();
        }
        return AbstractC17008p.m56234a(interfaceC16928k, temporalField);
    }

    /* renamed from: q */
    public static long m55960q(InterfaceC16928k interfaceC16928k, TemporalField temporalField) {
        if (temporalField == ChronoField.ERA) {
            return interfaceC16928k.getValue();
        }
        if (temporalField instanceof ChronoField) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        return temporalField.mo56228w(interfaceC16928k);
    }

    /* renamed from: Y */
    public static InterfaceC16927j m55942Y(String str) {
        ConcurrentHashMap concurrentHashMap = AbstractC16918a.f49431a;
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = AbstractC16918a.f49431a;
            InterfaceC16927j interfaceC16927j = (InterfaceC16927j) concurrentHashMap2.get(str);
            if (interfaceC16927j == null) {
                interfaceC16927j = (InterfaceC16927j) AbstractC16918a.f49432b.get(str);
            }
            if (interfaceC16927j != null) {
                return interfaceC16927j;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                Iterator it = ServiceLoader.load(InterfaceC16927j.class).iterator();
                while (it.hasNext()) {
                    InterfaceC16927j interfaceC16927j2 = (InterfaceC16927j) it.next();
                    if (str.equals(interfaceC16927j2.getId()) || str.equals(interfaceC16927j2.mo56086k())) {
                        return interfaceC16927j2;
                    }
                }
                throw new DateTimeException("Unknown chronology: " + str);
            }
            C16930m c16930m = C16930m.f49448l;
            c16930m.getClass();
            AbstractC16918a.m56100j(c16930m, "Hijrah-umalqura");
            C16936s c16936s = C16936s.f49467c;
            c16936s.getClass();
            AbstractC16918a.m56100j(c16936s, "Japanese");
            C16941x c16941x = C16941x.f49479c;
            c16941x.getClass();
            AbstractC16918a.m56100j(c16941x, "Minguo");
            C16914D c16914d = C16914D.f49424c;
            c16914d.getClass();
            AbstractC16918a.m56100j(c16914d, "ThaiBuddhist");
            try {
                for (AbstractC16918a abstractC16918a : Arrays.asList(new AbstractC16918a[0])) {
                    if (!abstractC16918a.getId().equals("ISO")) {
                        AbstractC16918a.m56100j(abstractC16918a, abstractC16918a.getId());
                    }
                }
                C16934q c16934q = C16934q.f49465c;
                c16934q.getClass();
                AbstractC16918a.m56100j(c16934q, "ISO");
            } catch (Throwable th2) {
                throw new ServiceConfigurationError(th2.getMessage(), th2);
            }
        }
    }

    /* renamed from: y */
    public static Object m55968y(InterfaceC16928k interfaceC16928k, TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.ERAS;
        }
        return AbstractC17008p.m56236c(interfaceC16928k, temporalQuery);
    }

    /* renamed from: w */
    public static Object m55966w(ChronoLocalDateTime chronoLocalDateTime, TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49645a || temporalQuery == AbstractC17008p.f49649e || temporalQuery == AbstractC17008p.f49648d) {
            return null;
        }
        if (temporalQuery == AbstractC17008p.f49651g) {
            return chronoLocalDateTime.toLocalTime();
        }
        if (temporalQuery == AbstractC17008p.f49646b) {
            return chronoLocalDateTime.mo56040a();
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.NANOS;
        }
        return temporalQuery.queryFrom(chronoLocalDateTime);
    }

    /* renamed from: s */
    public static boolean m55962s(ChronoLocalDate chronoLocalDate, TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).isDateBased();
        }
        return temporalField != null && temporalField.mo56224h(chronoLocalDate);
    }

    /* renamed from: p */
    public static long m55959p(Spliterator spliterator) {
        if ((spliterator.characteristics() & 64) == 0) {
            return -1L;
        }
        return spliterator.estimateSize();
    }

    /* renamed from: r */
    public static boolean m55961r(Spliterator spliterator, int i11) {
        return (spliterator.characteristics() & i11) == i11;
    }

    /* renamed from: z */
    public static long m55969z(ChronoLocalDateTime chronoLocalDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((chronoLocalDateTime.mo56041e().toEpochDay() * 86400) + chronoLocalDateTime.toLocalTime().toSecondOfDay()) - zoneOffset.getTotalSeconds();
    }

    /* renamed from: x */
    public static Object m55967x(ChronoZonedDateTime chronoZonedDateTime, TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49649e || temporalQuery == AbstractC17008p.f49645a) {
            return chronoZonedDateTime.mo56071A();
        }
        if (temporalQuery == AbstractC17008p.f49648d) {
            return chronoZonedDateTime.mo56076f();
        }
        if (temporalQuery == AbstractC17008p.f49651g) {
            return chronoZonedDateTime.toLocalTime();
        }
        if (temporalQuery == AbstractC17008p.f49646b) {
            return chronoZonedDateTime.mo56074a();
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.NANOS;
        }
        return temporalQuery.queryFrom(chronoZonedDateTime);
    }

    /* renamed from: i */
    public static int m55952i(ChronoLocalDateTime chronoLocalDateTime, ChronoLocalDateTime chronoLocalDateTime2) {
        int iCompareTo = chronoLocalDateTime.mo56041e().compareTo(chronoLocalDateTime2.mo56041e());
        return (iCompareTo == 0 && (iCompareTo = chronoLocalDateTime.toLocalTime().compareTo(chronoLocalDateTime2.toLocalTime())) == 0) ? ((AbstractC16918a) chronoLocalDateTime.mo56040a()).getId().compareTo(chronoLocalDateTime2.mo56040a().getId()) : iCompareTo;
    }

    /* renamed from: v */
    public static Object m55965v(ChronoLocalDate chronoLocalDate, TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49645a || temporalQuery == AbstractC17008p.f49649e || temporalQuery == AbstractC17008p.f49648d || temporalQuery == AbstractC17008p.f49651g) {
            return null;
        }
        if (temporalQuery == AbstractC17008p.f49646b) {
            return chronoLocalDate.mo56020a();
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.DAYS;
        }
        return temporalQuery.queryFrom(chronoLocalDate);
    }

    /* renamed from: a */
    public static InterfaceC17004l m55944a(ChronoLocalDate chronoLocalDate, InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.EPOCH_DAY, chronoLocalDate.toEpochDay());
    }

    /* renamed from: A */
    public static long m55918A(ChronoZonedDateTime chronoZonedDateTime) {
        return ((chronoZonedDateTime.mo56075e().toEpochDay() * 86400) + chronoZonedDateTime.toLocalTime().toSecondOfDay()) - chronoZonedDateTime.mo56076f().getTotalSeconds();
    }

    /* renamed from: j */
    public static int m55953j(ChronoZonedDateTime chronoZonedDateTime, ChronoZonedDateTime chronoZonedDateTime2) {
        int iCompare = Long.compare(chronoZonedDateTime.mo56072L(), chronoZonedDateTime2.mo56072L());
        return (iCompare == 0 && (iCompare = chronoZonedDateTime.toLocalTime().getNano() - chronoZonedDateTime2.toLocalTime().getNano()) == 0 && (iCompare = chronoZonedDateTime.mo56077n().compareTo(chronoZonedDateTime2.mo56077n())) == 0 && (iCompare = chronoZonedDateTime.mo56071A().getId().compareTo(chronoZonedDateTime2.mo56071A().getId())) == 0) ? ((AbstractC16918a) chronoZonedDateTime.mo56074a()).getId().compareTo(chronoZonedDateTime2.mo56074a().getId()) : iCompare;
    }

    /* renamed from: M */
    public static void m55930M(Collection collection, Consumer consumer) {
        if (collection instanceof p315j$.util.Collection) {
            ((p315j$.util.Collection) collection).forEach(consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }

    /* renamed from: C */
    public static boolean m55920C(InterfaceC17027E interfaceC17027E, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            return interfaceC17027E.tryAdvance((IntConsumer) consumer);
        }
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(interfaceC17027E.getClass(), "{0} calling Spliterator.OfInt.tryAdvance((IntConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return interfaceC17027E.tryAdvance((IntConsumer) new C17098r(consumer, 0));
    }

    /* renamed from: l */
    public static void m55955l(InterfaceC17027E interfaceC17027E, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            interfaceC17027E.forEachRemaining((IntConsumer) consumer);
        } else {
            if (AbstractC17051b0.f49772a) {
                AbstractC17051b0.m56284a(interfaceC17027E.getClass(), "{0} calling Spliterator.OfInt.forEachRemaining((IntConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            interfaceC17027E.forEachRemaining((IntConsumer) new C17098r(consumer, 0));
        }
    }

    /* renamed from: h */
    public static int m55951h(ChronoLocalDate chronoLocalDate, ChronoLocalDate chronoLocalDate2) {
        int iCompare = Long.compare(chronoLocalDate.toEpochDay(), chronoLocalDate2.toEpochDay());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((AbstractC16918a) chronoLocalDate.mo56020a()).getId().compareTo(chronoLocalDate2.mo56020a().getId());
    }

    /* renamed from: D */
    public static boolean m55921D(InterfaceC17030H interfaceC17030H, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            return interfaceC17030H.tryAdvance((LongConsumer) consumer);
        }
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(interfaceC17030H.getClass(), "{0} calling Spliterator.OfLong.tryAdvance((LongConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return interfaceC17030H.tryAdvance((LongConsumer) new C17361u(consumer, 0));
    }

    /* renamed from: m */
    public static void m55956m(InterfaceC17030H interfaceC17030H, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            interfaceC17030H.forEachRemaining((LongConsumer) consumer);
        } else {
            if (AbstractC17051b0.f49772a) {
                AbstractC17051b0.m56284a(interfaceC17030H.getClass(), "{0} calling Spliterator.OfLong.forEachRemaining((LongConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            interfaceC17030H.forEachRemaining((LongConsumer) new C17361u(consumer, 0));
        }
    }

    /* renamed from: B */
    public static boolean m55919B(InterfaceC17024B interfaceC17024B, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            return interfaceC17024B.tryAdvance((DoubleConsumer) consumer);
        }
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(interfaceC17024B.getClass(), "{0} calling Spliterator.OfDouble.tryAdvance((DoubleConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return interfaceC17024B.tryAdvance((DoubleConsumer) new C17095o(consumer, 0));
    }

    /* renamed from: k */
    public static void m55954k(InterfaceC17024B interfaceC17024B, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            interfaceC17024B.forEachRemaining((DoubleConsumer) consumer);
        } else {
            if (AbstractC17051b0.f49772a) {
                AbstractC17051b0.m56284a(interfaceC17024B.getClass(), "{0} calling Spliterator.OfDouble.forEachRemaining((DoubleConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            interfaceC17024B.forEachRemaining((DoubleConsumer) new C17095o(consumer, 0));
        }
    }

    public Spliterator trySplit() {
        return null;
    }

    public boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        return false;
    }

    public void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
    }

    public long estimateSize() {
        return 0L;
    }

    public int characteristics() {
        return 16448;
    }
}
