package kotlinx.datetime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.format.C18601v;
import kotlinx.datetime.format.InterfaceC18585j;
import kotlinx.datetime.format.LocalDateTimeFormatKt;
import kotlinx.datetime.serializers.C18664g;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import p315j$.time.DateTimeException;
import p315j$.time.chrono.ChronoLocalDateTime;
import p315j$.time.format.DateTimeParseException;
import qa0.InterfaceC20417b;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002.\u001eB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005BE\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0004\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b#\u0010\u001aR\u0011\u0010\b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b$\u0010\u001aR\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b%\u0010\u001aR\u0011\u0010\n\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b'\u0010\u001aR\u0011\u0010\f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010\u001aR\u0011\u0010\r\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b)\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010\u0012\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m57991d2 = {"Lkotlinx/datetime/LocalDateTime;", "", "j$/time/LocalDateTime", "value", "<init>", "(Lj$/time/LocalDateTime;)V", "", "year", "monthNumber", "dayOfMonth", "hour", "minute", "second", "nanosecond", "(IIIIIII)V", "Lkotlinx/datetime/LocalDate;", "date", "Lkotlinx/datetime/LocalTime;", "time", "(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalTime;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "(Lkotlinx/datetime/LocalDateTime;)I", "Lj$/time/LocalDateTime;", "n", "()Lj$/time/LocalDateTime;", "o", "j", "c", "e", "i", "l", "k", "b", "()Lkotlinx/datetime/LocalDate;", "m", "()Lkotlinx/datetime/LocalTime;", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable(with = C18664g.class)
/* loaded from: classes6.dex */
public final class LocalDateTime implements Comparable<LocalDateTime> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final LocalDateTime f53834b;

    /* renamed from: c */
    public static final LocalDateTime f53835c;

    /* renamed from: a, reason: from kotlin metadata */
    public final p315j$.time.LocalDateTime value;

    @Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ,\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m57991d2 = {"Lkotlinx/datetime/LocalDateTime$Companion;", "", "<init>", "()V", "", "input", "Lkotlinx/datetime/format/j;", "Lkotlinx/datetime/LocalDateTime;", "format", "b", "(Ljava/lang/CharSequence;Lkotlinx/datetime/format/j;)Lkotlinx/datetime/LocalDateTime;", "Lkotlin/Function1;", "Lkotlinx/datetime/format/k$b;", "", "Lkotlin/ExtensionFunctionType;", "builder", "a", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/j;", "Lqa0/b;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nLocalDateTime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalDateTime.kt\nkotlinx/datetime/LocalDateTime$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ LocalDateTime m59509c(Companion companion, CharSequence charSequence, InterfaceC18585j interfaceC18585j, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                interfaceC18585j = AbstractC18539f.m59561b();
            }
            return companion.m59511b(charSequence, interfaceC18585j);
        }

        /* renamed from: a */
        public final InterfaceC18585j m59510a(Function1 builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return C18601v.f54037b.m59819a(builder);
        }

        /* renamed from: b */
        public final LocalDateTime m59511b(CharSequence input, InterfaceC18585j format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            if (format != C18531a.f53837a.m59512a()) {
                return (LocalDateTime) format.mo59633b(input);
            }
            try {
                return new LocalDateTime(p315j$.time.LocalDateTime.parse(input));
            } catch (DateTimeParseException e11) {
                throw new DateTimeFormatException(e11);
            }
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C18664g.f54165a;
        }

        public Companion() {
        }
    }

    /* renamed from: kotlinx.datetime.LocalDateTime$a */
    public static final class C18531a {

        /* renamed from: a */
        public static final C18531a f53837a = new C18531a();

        /* renamed from: b */
        public static final InterfaceC18585j f53838b = LocalDateTimeFormatKt.m59592b();

        /* renamed from: a */
        public final InterfaceC18585j m59512a() {
            return f53838b;
        }
    }

    static {
        p315j$.time.LocalDateTime MIN = p315j$.time.LocalDateTime.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        f53834b = new LocalDateTime(MIN);
        p315j$.time.LocalDateTime MAX = p315j$.time.LocalDateTime.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        f53835c = new LocalDateTime(MAX);
    }

    public LocalDateTime(p315j$.time.LocalDateTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(LocalDateTime other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo((ChronoLocalDateTime<?>) other.value);
    }

    /* renamed from: b */
    public final LocalDate m59499b() {
        p315j$.time.LocalDate localDateMo56041e = this.value.mo56041e();
        Intrinsics.checkNotNullExpressionValue(localDateMo56041e, "toLocalDate(...)");
        return new LocalDate(localDateMo56041e);
    }

    /* renamed from: c */
    public final int m59500c() {
        return this.value.getDayOfMonth();
    }

    /* renamed from: e */
    public final int m59501e() {
        return this.value.getHour();
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof LocalDateTime) && Intrinsics.areEqual(this.value, ((LocalDateTime) other).value);
        }
        return true;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    /* renamed from: i */
    public final int m59502i() {
        return this.value.getMinute();
    }

    /* renamed from: j */
    public final int m59503j() {
        return this.value.getMonthValue();
    }

    /* renamed from: k */
    public final int m59504k() {
        return this.value.getNano();
    }

    /* renamed from: l */
    public final int m59505l() {
        return this.value.getSecond();
    }

    /* renamed from: m */
    public final LocalTime m59506m() {
        p315j$.time.LocalTime localTime = this.value.toLocalTime();
        Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
        return new LocalTime(localTime);
    }

    /* renamed from: n, reason: from getter */
    public final p315j$.time.LocalDateTime getValue() {
        return this.value;
    }

    /* renamed from: o */
    public final int m59508o() {
        return this.value.getYear();
    }

    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocalDateTime(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        try {
            p315j$.time.LocalDateTime localDateTimeM56031of = p315j$.time.LocalDateTime.m56031of(i11, i12, i13, i14, i15, i16, i17);
            Intrinsics.checkNotNull(localDateTimeM56031of);
            this(localDateTimeM56031of);
        } catch (DateTimeException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocalDateTime(LocalDate date, LocalTime time) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        p315j$.time.LocalDateTime localDateTimeM56032of = p315j$.time.LocalDateTime.m56032of(date.getValue(), time.getValue());
        Intrinsics.checkNotNullExpressionValue(localDateTimeM56032of, "of(...)");
        this(localDateTimeM56032of);
    }
}
