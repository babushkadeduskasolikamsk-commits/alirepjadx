package kotlinx.datetime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.format.C18602w;
import kotlinx.datetime.format.InterfaceC18585j;
import kotlinx.datetime.format.LocalTimeFormatKt;
import kotlinx.datetime.serializers.C18665h;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import p315j$.time.DateTimeException;
import p315j$.time.format.DateTimeParseException;
import qa0.InterfaceC20417b;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002 \u0017B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B-\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\rR\u0011\u0010\b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\rR\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\rR\u0011\u0010\n\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\r¨\u0006!"}, m57991d2 = {"Lkotlinx/datetime/LocalTime;", "", "j$/time/LocalTime", "value", "<init>", "(Lj$/time/LocalTime;)V", "", "hour", "minute", "second", "nanosecond", "(IIII)V", "k", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "a", "(Lkotlinx/datetime/LocalTime;)I", "Lj$/time/LocalTime;", "j", "()Lj$/time/LocalTime;", "b", "c", "i", "e", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable(with = C18665h.class)
/* loaded from: classes6.dex */
public final class LocalTime implements Comparable<LocalTime> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final LocalTime f53839b;

    /* renamed from: c */
    public static final LocalTime f53840c;

    /* renamed from: a, reason: from kotlin metadata */
    public final p315j$.time.LocalTime value;

    @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m57991d2 = {"Lkotlinx/datetime/LocalTime$Companion;", "", "<init>", "()V", "", "input", "Lkotlinx/datetime/format/j;", "Lkotlinx/datetime/LocalTime;", "format", "c", "(Ljava/lang/CharSequence;Lkotlinx/datetime/format/j;)Lkotlinx/datetime/LocalTime;", "", "nanosecondOfDay", "b", "(J)Lkotlinx/datetime/LocalTime;", "Lkotlin/Function1;", "Lkotlinx/datetime/format/k$d;", "", "Lkotlin/ExtensionFunctionType;", "builder", "a", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/j;", "Lqa0/b;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nLocalTime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalTime.kt\nkotlinx/datetime/LocalTime$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static /* synthetic */ LocalTime m59520d(Companion companion, CharSequence charSequence, InterfaceC18585j interfaceC18585j, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                interfaceC18585j = AbstractC18606g.m59827b();
            }
            return companion.m59523c(charSequence, interfaceC18585j);
        }

        /* renamed from: a */
        public final InterfaceC18585j m59521a(Function1 builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return C18602w.f54040b.m59825a(builder);
        }

        /* renamed from: b */
        public final LocalTime m59522b(long nanosecondOfDay) {
            try {
                return new LocalTime(p315j$.time.LocalTime.ofNanoOfDay(nanosecondOfDay));
            } catch (DateTimeException e11) {
                throw new IllegalArgumentException(e11);
            }
        }

        /* renamed from: c */
        public final LocalTime m59523c(CharSequence input, InterfaceC18585j format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            if (format != C18532a.f53842a.m59524a()) {
                return (LocalTime) format.mo59633b(input);
            }
            try {
                return new LocalTime(p315j$.time.LocalTime.parse(input));
            } catch (DateTimeParseException e11) {
                throw new DateTimeFormatException(e11);
            }
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C18665h.f54167a;
        }

        public Companion() {
        }
    }

    /* renamed from: kotlinx.datetime.LocalTime$a */
    public static final class C18532a {

        /* renamed from: a */
        public static final C18532a f53842a = new C18532a();

        /* renamed from: a */
        public final InterfaceC18585j m59524a() {
            return LocalTimeFormatKt.m59594b();
        }
    }

    static {
        p315j$.time.LocalTime MIN = p315j$.time.LocalTime.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        f53839b = new LocalTime(MIN);
        p315j$.time.LocalTime MAX = p315j$.time.LocalTime.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        f53840c = new LocalTime(MAX);
    }

    public LocalTime(p315j$.time.LocalTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(LocalTime other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo(other.value);
    }

    /* renamed from: b */
    public final int m59514b() {
        return this.value.getHour();
    }

    /* renamed from: c */
    public final int m59515c() {
        return this.value.getMinute();
    }

    /* renamed from: e */
    public final int m59516e() {
        return this.value.getNano();
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof LocalTime) && Intrinsics.areEqual(this.value, ((LocalTime) other).value);
        }
        return true;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    /* renamed from: i */
    public final int m59517i() {
        return this.value.getSecond();
    }

    /* renamed from: j, reason: from getter */
    public final p315j$.time.LocalTime getValue() {
        return this.value;
    }

    /* renamed from: k */
    public final int m59519k() {
        return this.value.toSecondOfDay();
    }

    public String toString() {
        String string = this.value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocalTime(int i11, int i12, int i13, int i14) {
        try {
            p315j$.time.LocalTime localTimeM56046of = p315j$.time.LocalTime.m56046of(i11, i12, i13, i14);
            Intrinsics.checkNotNull(localTimeM56046of);
            this(localTimeM56046of);
        } catch (DateTimeException e11) {
            throw new IllegalArgumentException(e11);
        }
    }
}
