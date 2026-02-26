package kotlinx.datetime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.format.C18600u;
import kotlinx.datetime.format.InterfaceC18585j;
import kotlinx.datetime.format.LocalDateFormatKt;
import kotlinx.datetime.serializers.C18663f;
import kotlinx.serialization.Serializable;
import oa0.AbstractC19620f;
import org.jetbrains.annotations.NotNull;
import p315j$.time.DateTimeException;
import p315j$.time.DayOfWeek;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.format.DateTimeParseException;
import qa0.InterfaceC20417b;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002#\u0015B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0015\u0010\"\u001a\u00060\u001ej\u0002`\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, m57991d2 = {"Lkotlinx/datetime/LocalDate;", "", "j$/time/LocalDate", "value", "<init>", "(Lj$/time/LocalDate;)V", "", "year", "monthNumber", "dayOfMonth", "(III)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "(Lkotlinx/datetime/LocalDate;)I", "k", "Lj$/time/LocalDate;", "i", "()Lj$/time/LocalDate;", "j", "e", "b", "j$/time/DayOfWeek", "Lkotlinx/datetime/DayOfWeek;", "c", "()Lj$/time/DayOfWeek;", "dayOfWeek", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable(with = C18663f.class)
/* loaded from: classes6.dex */
public final class LocalDate implements Comparable<LocalDate> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final LocalDate f53829b;

    /* renamed from: c */
    public static final LocalDate f53830c;

    /* renamed from: a, reason: from kotlin metadata */
    public final p315j$.time.LocalDate value;

    @Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ,\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m57991d2 = {"Lkotlinx/datetime/LocalDate$Companion;", "", "<init>", "()V", "", "input", "Lkotlinx/datetime/format/j;", "Lkotlinx/datetime/LocalDate;", "format", "b", "(Ljava/lang/CharSequence;Lkotlinx/datetime/format/j;)Lkotlinx/datetime/LocalDate;", "Lkotlin/Function1;", "Lkotlinx/datetime/format/k$a;", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/j;", "Lqa0/b;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nLocalDate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalDate.kt\nkotlinx/datetime/LocalDate$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ LocalDate m59493c(Companion companion, CharSequence charSequence, InterfaceC18585j interfaceC18585j, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                interfaceC18585j = AbstractC18538e.m59559c();
            }
            return companion.m59495b(charSequence, interfaceC18585j);
        }

        /* renamed from: a */
        public final InterfaceC18585j m59494a(Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return C18600u.f54034b.m59813a(block);
        }

        /* renamed from: b */
        public final LocalDate m59495b(CharSequence input, InterfaceC18585j format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            if (format != C18530a.f53832a.m59496a()) {
                return (LocalDate) format.mo59633b(input);
            }
            try {
                return new LocalDate(p315j$.time.LocalDate.parse(input));
            } catch (DateTimeParseException e11) {
                throw new DateTimeFormatException(e11);
            }
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C18663f.f54163a;
        }

        public Companion() {
        }
    }

    /* renamed from: kotlinx.datetime.LocalDate$a */
    public static final class C18530a {

        /* renamed from: a */
        public static final C18530a f53832a = new C18530a();

        /* renamed from: b */
        public static final InterfaceC18585j f53833b = LocalDateFormatKt.m59587c();

        /* renamed from: a */
        public final InterfaceC18585j m59496a() {
            return LocalDateFormatKt.m59586b();
        }

        /* renamed from: b */
        public final InterfaceC18585j m59497b() {
            return f53833b;
        }
    }

    static {
        p315j$.time.LocalDate MIN = p315j$.time.LocalDate.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        f53829b = new LocalDate(MIN);
        p315j$.time.LocalDate MAX = p315j$.time.LocalDate.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        f53830c = new LocalDate(MAX);
    }

    public LocalDate(p315j$.time.LocalDate value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(LocalDate other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo((ChronoLocalDate) other.value);
    }

    /* renamed from: b */
    public final int m59487b() {
        return this.value.getDayOfMonth();
    }

    /* renamed from: c */
    public final DayOfWeek m59488c() {
        DayOfWeek dayOfWeek = this.value.getDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dayOfWeek, "getDayOfWeek(...)");
        return dayOfWeek;
    }

    /* renamed from: e */
    public final int m59489e() {
        return this.value.getMonthValue();
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof LocalDate) && Intrinsics.areEqual(this.value, ((LocalDate) other).value);
        }
        return true;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final p315j$.time.LocalDate getValue() {
        return this.value;
    }

    /* renamed from: j */
    public final int m59491j() {
        return this.value.getYear();
    }

    /* renamed from: k */
    public final int m59492k() {
        return AbstractC19620f.m62642a(this.value.toEpochDay());
    }

    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocalDate(int i11, int i12, int i13) {
        try {
            p315j$.time.LocalDate localDateM56006of = p315j$.time.LocalDate.m56006of(i11, i12, i13);
            Intrinsics.checkNotNull(localDateM56006of);
            this(localDateM56006of);
        } catch (DateTimeException e11) {
            throw new IllegalArgumentException(e11);
        }
    }
}
