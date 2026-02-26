package kotlinx.datetime;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.DurationKt;
import kotlinx.datetime.serializers.DateBasedDateTimeUnitSerializer;
import kotlinx.datetime.serializers.DateTimeUnitSerializer;
import kotlinx.datetime.serializers.DayBasedDateTimeUnitSerializer;
import kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer;
import kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer;
import kotlinx.serialization.Serializable;
import oa0.AbstractC19619e;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \r2\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit;", "", "<init>", "()V", "", "value", "", "unit", "a", "(ILjava/lang/String;)Ljava/lang/String;", "", "b", "(JLjava/lang/String;)Ljava/lang/String;", "Companion", "DateBased", "DayBased", "MonthBased", "TimeBased", "Lkotlinx/datetime/DateTimeUnit$DateBased;", "Lkotlinx/datetime/DateTimeUnit$TimeBased;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable(with = DateTimeUnitSerializer.class)
/* loaded from: classes6.dex */
public abstract class DateTimeUnit {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a */
    public static final TimeBased f53806a;

    /* renamed from: b */
    public static final TimeBased f53807b;

    /* renamed from: c */
    public static final TimeBased f53808c;

    /* renamed from: d */
    public static final TimeBased f53809d;

    /* renamed from: e */
    public static final TimeBased f53810e;

    /* renamed from: f */
    public static final TimeBased f53811f;

    /* renamed from: g */
    public static final DayBased f53812g;

    /* renamed from: h */
    public static final DayBased f53813h;

    /* renamed from: i */
    public static final MonthBased f53814i;

    /* renamed from: j */
    public static final MonthBased f53815j;

    /* renamed from: k */
    public static final MonthBased f53816k;

    /* renamed from: l */
    public static final MonthBased f53817l;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lkotlinx/datetime/DateTimeUnit;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return DateTimeUnitSerializer.f54147a;
        }

        public Companion() {
        }
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b7\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0002Z>\b\u0007\u0010\u0004\"\u00020\u00052\u00020\u0005B0\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\"\b\t\u0012\u001e\b\u000bB\u001a\b\n\u0012\f\b\u000b\u0012\b\b\fJ\u0004\b\b(\f\u0012\b\b\r\u0012\u0004\b\b(\u000eZ>\b\u0007\u0010\u000f\"\u00020\u00102\u00020\u0010B0\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\"\b\t\u0012\u001e\b\u000bB\u001a\b\n\u0012\f\b\u000b\u0012\b\b\fJ\u0004\b\b(\f\u0012\b\b\r\u0012\u0004\b\b(\u0012\u0082\u0001\u0002\u0005\u0010¨\u0006\u0013"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$DateBased;", "Lkotlinx/datetime/DateTimeUnit;", "()V", "Companion", "DayBased", "Lkotlinx/datetime/DateTimeUnit$DayBased;", "Lkotlin/Deprecated;", "message", "Use DateTimeUnit.DayBased", "replaceWith", "Lkotlin/ReplaceWith;", "imports", "kotlinx.datetime.DateTimeUnit", "expression", "DateTimeUnit.DayBased", "MonthBased", "Lkotlinx/datetime/DateTimeUnit$MonthBased;", "Use DateTimeUnit.MonthBased", "DateTimeUnit.MonthBased", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @Serializable(with = DateBasedDateTimeUnitSerializer.class)
    public static abstract class DateBased extends DateTimeUnit {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$DateBased$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lkotlinx/datetime/DateTimeUnit$DateBased;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return DateBasedDateTimeUnitSerializer.f54145a;
            }

            public Companion() {
            }
        }

        public /* synthetic */ DateBased(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public DateBased() {
            super(null);
        }
    }

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$DayBased;", "Lkotlinx/datetime/DateTimeUnit$DateBased;", "", "days", "<init>", "(I)V", "scalar", "d", "(I)Lkotlinx/datetime/DateTimeUnit$DayBased;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "m", "I", "c", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @Serializable(with = DayBasedDateTimeUnitSerializer.class)
    @SourceDebugExtension({"SMAP\nDateTimeUnit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimeUnit.kt\nkotlinx/datetime/DateTimeUnit$DayBased\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
    public static final class DayBased extends DateBased {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: m, reason: from kotlin metadata */
        public final int days;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$DayBased$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lkotlinx/datetime/DateTimeUnit$DayBased;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return DayBasedDateTimeUnitSerializer.f54149a;
            }

            public Companion() {
            }
        }

        public DayBased(int i11) {
            super(null);
            this.days = i11;
            if (i11 > 0) {
                return;
            }
            throw new IllegalArgumentException(("Unit duration must be positive, but was " + i11 + " days.").toString());
        }

        /* renamed from: c, reason: from getter */
        public final int getDays() {
            return this.days;
        }

        /* renamed from: d */
        public DayBased m59463d(int scalar) {
            return new DayBased(AbstractC19619e.m62640b(this.days, scalar));
        }

        public boolean equals(Object other) {
            if (this != other) {
                return (other instanceof DayBased) && this.days == ((DayBased) other).days;
            }
            return true;
        }

        public int hashCode() {
            return this.days ^ 65536;
        }

        public String toString() {
            int i11 = this.days;
            return i11 % 7 == 0 ? m59460a(i11 / 7, "WEEK") : m59460a(i11, "DAY");
        }
    }

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$MonthBased;", "Lkotlinx/datetime/DateTimeUnit$DateBased;", "", "months", "<init>", "(I)V", "scalar", "d", "(I)Lkotlinx/datetime/DateTimeUnit$MonthBased;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "m", "I", "c", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @Serializable(with = MonthBasedDateTimeUnitSerializer.class)
    @SourceDebugExtension({"SMAP\nDateTimeUnit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimeUnit.kt\nkotlinx/datetime/DateTimeUnit$MonthBased\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
    public static final class MonthBased extends DateBased {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: m, reason: from kotlin metadata */
        public final int months;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$MonthBased$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lkotlinx/datetime/DateTimeUnit$MonthBased;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return MonthBasedDateTimeUnitSerializer.f54151a;
            }

            public Companion() {
            }
        }

        public MonthBased(int i11) {
            super(null);
            this.months = i11;
            if (i11 > 0) {
                return;
            }
            throw new IllegalArgumentException(("Unit duration must be positive, but was " + i11 + " months.").toString());
        }

        /* renamed from: c, reason: from getter */
        public final int getMonths() {
            return this.months;
        }

        /* renamed from: d */
        public MonthBased m59465d(int scalar) {
            return new MonthBased(AbstractC19619e.m62640b(this.months, scalar));
        }

        public boolean equals(Object other) {
            if (this != other) {
                return (other instanceof MonthBased) && this.months == ((MonthBased) other).months;
            }
            return true;
        }

        public int hashCode() {
            return this.months ^ 131072;
        }

        public String toString() {
            int i11 = this.months;
            return i11 % 1200 == 0 ? m59460a(i11 / 1200, "CENTURY") : i11 % 12 == 0 ? m59460a(i11 / 12, "YEAR") : i11 % 3 == 0 ? m59460a(i11 / 3, "QUARTER") : m59460a(i11, "MONTH");
        }
    }

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001e"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$TimeBased;", "Lkotlinx/datetime/DateTimeUnit;", "", "nanoseconds", "<init>", "(J)V", "", "scalar", "d", "(I)Lkotlinx/datetime/DateTimeUnit$TimeBased;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "m", "J", "c", "()J", "n", "Ljava/lang/String;", "unitName", "o", "unitScale", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @Serializable(with = TimeBasedDateTimeUnitSerializer.class)
    @SourceDebugExtension({"SMAP\nDateTimeUnit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimeUnit.kt\nkotlinx/datetime/DateTimeUnit$TimeBased\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
    public static final class TimeBased extends DateTimeUnit {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: m, reason: from kotlin metadata */
        public final long nanoseconds;

        /* renamed from: n, reason: from kotlin metadata */
        public final String unitName;

        /* renamed from: o, reason: from kotlin metadata */
        public final long unitScale;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lkotlinx/datetime/DateTimeUnit$TimeBased$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lkotlinx/datetime/DateTimeUnit$TimeBased;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return TimeBasedDateTimeUnitSerializer.f54153a;
            }

            public Companion() {
            }
        }

        public TimeBased(long j11) {
            super(null);
            this.nanoseconds = j11;
            if (j11 <= 0) {
                throw new IllegalArgumentException(("Unit duration must be positive, but was " + j11 + " ns.").toString());
            }
            if (j11 % 3600000000000L == 0) {
                this.unitName = "HOUR";
                this.unitScale = j11 / 3600000000000L;
                return;
            }
            if (j11 % 60000000000L == 0) {
                this.unitName = "MINUTE";
                this.unitScale = j11 / 60000000000L;
                return;
            }
            long j12 = kotlin.time.InstantKt.NANOS_PER_SECOND;
            if (j11 % j12 == 0) {
                this.unitName = "SECOND";
                this.unitScale = j11 / j12;
                return;
            }
            long j13 = DurationKt.NANOS_IN_MILLIS;
            if (j11 % j13 == 0) {
                this.unitName = "MILLISECOND";
                this.unitScale = j11 / j13;
                return;
            }
            long j14 = 1000;
            if (j11 % j14 == 0) {
                this.unitName = "MICROSECOND";
                this.unitScale = j11 / j14;
            } else {
                this.unitName = "NANOSECOND";
                this.unitScale = j11;
            }
        }

        /* renamed from: c, reason: from getter */
        public final long getNanoseconds() {
            return this.nanoseconds;
        }

        /* renamed from: d */
        public TimeBased m59467d(int scalar) {
            return new TimeBased(AbstractC19619e.m62641c(this.nanoseconds, scalar));
        }

        public boolean equals(Object other) {
            if (this != other) {
                return (other instanceof TimeBased) && this.nanoseconds == ((TimeBased) other).nanoseconds;
            }
            return true;
        }

        public int hashCode() {
            long j11 = this.nanoseconds;
            return ((int) j11) ^ ((int) (j11 >> 32));
        }

        public String toString() {
            return m59461b(this.unitScale, this.unitName);
        }
    }

    static {
        TimeBased timeBased = new TimeBased(1L);
        f53806a = timeBased;
        TimeBased timeBasedM59467d = timeBased.m59467d(1000);
        f53807b = timeBasedM59467d;
        TimeBased timeBasedM59467d2 = timeBasedM59467d.m59467d(1000);
        f53808c = timeBasedM59467d2;
        TimeBased timeBasedM59467d3 = timeBasedM59467d2.m59467d(1000);
        f53809d = timeBasedM59467d3;
        TimeBased timeBasedM59467d4 = timeBasedM59467d3.m59467d(60);
        f53810e = timeBasedM59467d4;
        f53811f = timeBasedM59467d4.m59467d(60);
        DayBased dayBased = new DayBased(1);
        f53812g = dayBased;
        f53813h = dayBased.m59463d(7);
        MonthBased monthBased = new MonthBased(1);
        f53814i = monthBased;
        f53815j = monthBased.m59465d(3);
        MonthBased monthBasedM59465d = monthBased.m59465d(12);
        f53816k = monthBasedM59465d;
        f53817l = monthBasedM59465d.m59465d(100);
    }

    public /* synthetic */ DateTimeUnit(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public final String m59460a(int value, String unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (value == 1) {
            return unit;
        }
        return value + '-' + unit;
    }

    /* renamed from: b */
    public final String m59461b(long value, String unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (value == 1) {
            return unit;
        }
        return value + '-' + unit;
    }

    public DateTimeUnit() {
    }
}
