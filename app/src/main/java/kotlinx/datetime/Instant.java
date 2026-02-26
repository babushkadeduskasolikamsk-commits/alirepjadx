package kotlinx.datetime;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.datetime.format.DateTimeComponents;
import kotlinx.datetime.format.InterfaceC18585j;
import kotlinx.datetime.serializers.C18662e;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import p315j$.time.Clock;
import p315j$.time.DateTimeException;
import qa0.InterfaceC20417b;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001$B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010!\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b \u0010\bR\u0011\u0010#\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, m57991d2 = {"Lkotlinx/datetime/Instant;", "", "j$/time/Instant", "value", "<init>", "(Lj$/time/Instant;)V", "", "m", "()J", "Lkotlin/time/Duration;", "duration", "l", "(J)Lkotlinx/datetime/Instant;", "other", "k", "(Lkotlinx/datetime/Instant;)J", "", "c", "(Lkotlinx/datetime/Instant;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lj$/time/Instant;", "j", "()Lj$/time/Instant;", "e", "epochSeconds", "i", "nanosecondsOfSecond", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable(with = C18662e.class)
@SourceDebugExtension({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlinx/datetime/Instant\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,186:1\n731#2,2:187\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlinx/datetime/Instant\n*L\n36#1:187,2\n*E\n"})
/* loaded from: classes6.dex */
public final class Instant implements Comparable<Instant> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final Instant f53824b;

    /* renamed from: c */
    public static final Instant f53825c;

    /* renamed from: d */
    public static final Instant f53826d;

    /* renamed from: e */
    public static final Instant f53827e;

    /* renamed from: a, reason: from kotlin metadata */
    public final p315j$.time.Instant value;

    @Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0006¨\u0006!"}, m57991d2 = {"Lkotlinx/datetime/Instant$Companion;", "", "<init>", "()V", "Lkotlinx/datetime/Instant;", "f", "()Lkotlinx/datetime/Instant;", "", "epochMilliseconds", "a", "(J)Lkotlinx/datetime/Instant;", "", "input", "Lkotlinx/datetime/format/j;", "Lkotlinx/datetime/format/DateTimeComponents;", "format", "g", "(Ljava/lang/CharSequence;Lkotlinx/datetime/format/j;)Lkotlinx/datetime/Instant;", "epochSeconds", "nanosecondAdjustment", "c", "(JJ)Lkotlinx/datetime/Instant;", "", "b", "(JI)Lkotlinx/datetime/Instant;", "Lqa0/b;", "serializer", "()Lqa0/b;", "MIN", "Lkotlinx/datetime/Instant;", "e", "MAX", "d", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: h */
        public static /* synthetic */ Instant m59477h(Companion companion, CharSequence charSequence, InterfaceC18585j interfaceC18585j, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                interfaceC18585j = DateTimeComponents.Formats.f53875a.m59576a();
            }
            return companion.m59484g(charSequence, interfaceC18585j);
        }

        /* renamed from: a */
        public final Instant m59478a(long epochMilliseconds) {
            p315j$.time.Instant instantOfEpochMilli = p315j$.time.Instant.ofEpochMilli(epochMilliseconds);
            Intrinsics.checkNotNullExpressionValue(instantOfEpochMilli, "ofEpochMilli(...)");
            return new Instant(instantOfEpochMilli);
        }

        /* renamed from: b */
        public final Instant m59479b(long epochSeconds, int nanosecondAdjustment) {
            return m59480c(epochSeconds, nanosecondAdjustment);
        }

        /* renamed from: c */
        public final Instant m59480c(long epochSeconds, long nanosecondAdjustment) throws Exception {
            try {
                p315j$.time.Instant instantOfEpochSecond = p315j$.time.Instant.ofEpochSecond(epochSeconds, nanosecondAdjustment);
                Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
                return new Instant(instantOfEpochSecond);
            } catch (Exception e11) {
                if ((e11 instanceof ArithmeticException) || (e11 instanceof DateTimeException)) {
                    return epochSeconds > 0 ? m59481d() : m59482e();
                }
                throw e11;
            }
        }

        /* renamed from: d */
        public final Instant m59481d() {
            return Instant.f53827e;
        }

        /* renamed from: e */
        public final Instant m59482e() {
            return Instant.f53826d;
        }

        /* renamed from: f */
        public final Instant m59483f() {
            p315j$.time.Instant instant = Clock.systemUTC().instant();
            Intrinsics.checkNotNullExpressionValue(instant, "instant(...)");
            return new Instant(instant);
        }

        /* renamed from: g */
        public final Instant m59484g(CharSequence input, InterfaceC18585j format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            try {
                return ((DateTimeComponents) format.mo59633b(input)).m59573h();
            } catch (IllegalArgumentException e11) {
                throw new DateTimeFormatException("Failed to parse an instant from '" + ((Object) input) + '\'', e11);
            }
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C18662e.f54161a;
        }

        public Companion() {
        }
    }

    static {
        p315j$.time.Instant instantOfEpochSecond = p315j$.time.Instant.ofEpochSecond(-3217862419201L, 999999999L);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
        f53824b = new Instant(instantOfEpochSecond);
        p315j$.time.Instant instantOfEpochSecond2 = p315j$.time.Instant.ofEpochSecond(3093527980800L, 0L);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond2, "ofEpochSecond(...)");
        f53825c = new Instant(instantOfEpochSecond2);
        p315j$.time.Instant MIN = p315j$.time.Instant.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        f53826d = new Instant(MIN);
        p315j$.time.Instant MAX = p315j$.time.Instant.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        f53827e = new Instant(MAX);
    }

    public Instant(p315j$.time.Instant value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(Instant other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo(other.value);
    }

    /* renamed from: e */
    public final long m59471e() {
        return this.value.getEpochSecond();
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof Instant) && Intrinsics.areEqual(this.value, ((Instant) other).value);
        }
        return true;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    /* renamed from: i */
    public final int m59472i() {
        return this.value.getNano();
    }

    /* renamed from: j, reason: from getter */
    public final p315j$.time.Instant getValue() {
        return this.value;
    }

    /* renamed from: k */
    public final long m59474k(Instant other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m75685plusLRDsOJo(DurationKt.toDuration(this.value.getEpochSecond() - other.value.getEpochSecond(), DurationUnit.SECONDS), DurationKt.toDuration(this.value.getNano() - other.value.getNano(), DurationUnit.NANOSECONDS));
    }

    /* renamed from: l */
    public final Instant m59475l(long duration) throws Exception {
        try {
            p315j$.time.Instant instantPlusNanos = this.value.plusSeconds(Duration.m75670getInWholeSecondsimpl(duration)).plusNanos(Duration.m75672getNanosecondsComponentimpl(duration));
            Intrinsics.checkNotNullExpressionValue(instantPlusNanos, "plusNanos(...)");
            return new Instant(instantPlusNanos);
        } catch (Exception e11) {
            if ((e11 instanceof ArithmeticException) || (e11 instanceof DateTimeException)) {
                return Duration.m75683isPositiveimpl(duration) ? f53827e : f53826d;
            }
            throw e11;
        }
    }

    /* renamed from: m */
    public final long m59476m() {
        try {
            return this.value.toEpochMilli();
        } catch (ArithmeticException unused) {
            if (this.value.isAfter(p315j$.time.Instant.EPOCH)) {
                return LongCompanionObject.MAX_VALUE;
            }
            return Long.MIN_VALUE;
        }
    }

    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
