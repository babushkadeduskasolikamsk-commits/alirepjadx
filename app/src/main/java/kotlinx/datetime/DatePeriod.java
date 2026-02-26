package kotlinx.datetime;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.datetime.serializers.C18658a;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0017\u001a\u00020\u00148PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m57991d2 = {"Lkotlinx/datetime/DatePeriod;", "Lkotlinx/datetime/DateTimePeriod;", "", "totalMonths", "days", "<init>", "(II)V", "a", "I", "h", "()I", "b", "c", "hours", "d", "minutes", "g", "seconds", "f", "nanoseconds", "", "i", "()J", "totalNanoseconds", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable(with = C18658a.class)
/* loaded from: classes6.dex */
public final class DatePeriod extends DateTimePeriod {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int totalMonths;

    /* renamed from: b, reason: from kotlin metadata */
    public final int days;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lkotlinx/datetime/DatePeriod$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lkotlinx/datetime/DatePeriod;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C18658a.f54155a;
        }

        public Companion() {
        }
    }

    public DatePeriod(int i11, int i12) {
        super(null);
        this.totalMonths = i11;
        this.days = i12;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* renamed from: b, reason: from getter */
    public int getDays() {
        return this.days;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* renamed from: c */
    public int mo59448c() {
        return 0;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* renamed from: d */
    public int mo59449d() {
        return 0;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* renamed from: f */
    public int mo59450f() {
        return 0;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* renamed from: g */
    public int mo59451g() {
        return 0;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* renamed from: h, reason: from getter */
    public int getTotalMonths() {
        return this.totalMonths;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* renamed from: i */
    public long mo59453i() {
        return 0L;
    }
}
