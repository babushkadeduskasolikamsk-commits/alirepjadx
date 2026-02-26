package kotlinx.datetime;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.datetime.serializers.C18659b;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import qa0.InterfaceC20417b;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 $2\u00020\u0001:\u0001$B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u000b8 X \u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00148 X \u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\rR\u0011\u0010\u001b\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\rR\u0014\u0010\u001d\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\rR\u0014\u0010\u001f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\rR\u0014\u0010!\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\rR\u0014\u0010#\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\r\u0082\u0001\u0002%&¨\u0006'"}, m57991d2 = {"Lkotlinx/datetime/DateTimePeriod;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "()Z", "h", "totalMonths", "b", "days", "", "i", "()J", "totalNanoseconds", "j", "years", "e", "months", "c", "hours", "d", "minutes", "g", "seconds", "f", "nanoseconds", "Companion", "Lkotlinx/datetime/DatePeriod;", "Lkotlinx/datetime/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable(with = C18659b.class)
@SourceDebugExtension({"SMAP\nDateTimePeriod.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimePeriod.kt\nkotlinx/datetime/DateTimePeriod\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,598:1\n1#2:599\n*E\n"})
/* loaded from: classes6.dex */
public abstract class DateTimePeriod {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m57991d2 = {"Lkotlinx/datetime/DateTimePeriod$Companion;", "", "<init>", "()V", "", "text", "Lkotlinx/datetime/DateTimePeriod;", "a", "(Ljava/lang/String;)Lkotlinx/datetime/DateTimePeriod;", "Lqa0/b;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static final Void m59457b(String str, int i11) {
            throw new DateTimeFormatException("Parse error at char " + i11 + ": " + str);
        }

        /* renamed from: c */
        public static final int m59458c(long j11, int i11, char c11) {
            if (j11 >= -2147483648L && j11 <= 2147483647L) {
                return (int) j11;
            }
            m59457b("Value " + j11 + " does not fit into an Int, which is required for component '" + c11 + '\'', i11);
            throw new KotlinNothingValueException();
        }

        /* JADX WARN: Removed duplicated region for block: B:195:0x0336 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:222:0x0194 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0163  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x01a1  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final kotlinx.datetime.DateTimePeriod m59459a(java.lang.String r23) {
            /*
                Method dump skipped, instructions count: 831
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.datetime.DateTimePeriod.Companion.m59459a(java.lang.String):kotlinx.datetime.DateTimePeriod");
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C18659b.f54157a;
        }

        public Companion() {
        }
    }

    public /* synthetic */ DateTimePeriod(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public final boolean m59454a() {
        if (mo59452h() > 0 || mo59447b() > 0 || mo59453i() > 0) {
            return false;
        }
        return ((mo59452h() | mo59447b()) == 0 && mo59453i() == 0) ? false : true;
    }

    /* renamed from: b */
    public abstract int mo59447b();

    /* renamed from: c */
    public int mo59448c() {
        return (int) (mo59453i() / 3600000000000L);
    }

    /* renamed from: d */
    public int mo59449d() {
        return (int) ((mo59453i() % 3600000000000L) / 60000000000L);
    }

    /* renamed from: e */
    public final int m59455e() {
        return mo59452h() % 12;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateTimePeriod)) {
            return false;
        }
        DateTimePeriod dateTimePeriod = (DateTimePeriod) other;
        return mo59452h() == dateTimePeriod.mo59452h() && mo59447b() == dateTimePeriod.mo59447b() && mo59453i() == dateTimePeriod.mo59453i();
    }

    /* renamed from: f */
    public int mo59450f() {
        return (int) (mo59453i() % kotlin.time.InstantKt.NANOS_PER_SECOND);
    }

    /* renamed from: g */
    public int mo59451g() {
        return (int) ((mo59453i() % 60000000000L) / kotlin.time.InstantKt.NANOS_PER_SECOND);
    }

    /* renamed from: h */
    public abstract int mo59452h();

    public int hashCode() {
        return (((mo59452h() * 31) + mo59447b()) * 31) + AbstractC0051k.m126a(mo59453i());
    }

    /* renamed from: i */
    public abstract long mo59453i();

    /* renamed from: j */
    public final int m59456j() {
        return mo59452h() / 12;
    }

    public String toString() {
        int i11;
        StringBuilder sb2 = new StringBuilder();
        if (m59454a()) {
            sb2.append('-');
            i11 = -1;
        } else {
            i11 = 1;
        }
        sb2.append('P');
        if (m59456j() != 0) {
            sb2.append(m59456j() * i11);
            sb2.append('Y');
        }
        if (m59455e() != 0) {
            sb2.append(m59455e() * i11);
            sb2.append('M');
        }
        if (mo59447b() != 0) {
            sb2.append(mo59447b() * i11);
            sb2.append('D');
        }
        String str = "";
        String str2 = "T";
        if (mo59448c() != 0) {
            sb2.append("T");
            sb2.append(mo59448c() * i11);
            sb2.append('H');
            str2 = "";
        }
        if (mo59449d() != 0) {
            sb2.append(str2);
            sb2.append(mo59449d() * i11);
            sb2.append('M');
        } else {
            str = str2;
        }
        if ((mo59451g() | mo59450f()) != 0) {
            sb2.append(str);
            sb2.append(mo59451g() != 0 ? Integer.valueOf(mo59451g() * i11) : mo59450f() * i11 < 0 ? "-0" : "0");
            if (mo59450f() != 0) {
                sb2.append('.');
                sb2.append(StringsKt.padStart(String.valueOf(Math.abs(mo59450f())), 9, '0'));
            }
            sb2.append('S');
        }
        if (sb2.length() == 1) {
            sb2.append("0D");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public DateTimePeriod() {
    }
}
