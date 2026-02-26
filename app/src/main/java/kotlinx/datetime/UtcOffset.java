package kotlinx.datetime;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.InterfaceC18585j;
import kotlinx.datetime.format.UtcOffsetFormatKt;
import kotlinx.datetime.serializers.C18667j;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import p315j$.time.ZoneOffset;
import p315j$.time.format.DateTimeFormatter;
import qa0.InterfaceC20417b;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0016"}, m57991d2 = {"Lkotlinx/datetime/UtcOffset;", "", "j$/time/ZoneOffset", "zoneOffset", "<init>", "(Lj$/time/ZoneOffset;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "a", "Lj$/time/ZoneOffset;", "b", "()Lj$/time/ZoneOffset;", "totalSeconds", "Companion", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable(with = C18667j.class)
/* loaded from: classes6.dex */
public final class UtcOffset {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final UtcOffset f53845b;

    /* renamed from: a, reason: from kotlin metadata */
    public final ZoneOffset zoneOffset;

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m57991d2 = {"Lkotlinx/datetime/UtcOffset$Companion;", "", "<init>", "()V", "", "input", "Lkotlinx/datetime/format/j;", "Lkotlinx/datetime/UtcOffset;", "format", "a", "(Ljava/lang/CharSequence;Lkotlinx/datetime/format/j;)Lkotlinx/datetime/UtcOffset;", "Lqa0/b;", "serializer", "()Lqa0/b;", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ UtcOffset m59535b(Companion companion, CharSequence charSequence, InterfaceC18585j interfaceC18585j, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                interfaceC18585j = AbstractC18654k.m59925b();
            }
            return companion.m59536a(charSequence, interfaceC18585j);
        }

        /* renamed from: a */
        public final UtcOffset m59536a(CharSequence input, InterfaceC18585j format) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(format, "format");
            C18533a c18533a = C18533a.f53847a;
            if (format == c18533a.m59538b()) {
                DateTimeFormatter dateTimeFormatterM59548i = UtcOffsetJvmKt.m59548i();
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatterM59548i, "access$getIsoFormat(...)");
                return UtcOffsetJvmKt.m59549j(input, dateTimeFormatterM59548i);
            }
            if (format == c18533a.m59539c()) {
                DateTimeFormatter dateTimeFormatterM59547h = UtcOffsetJvmKt.m59547h();
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatterM59547h, "access$getIsoBasicFormat(...)");
                return UtcOffsetJvmKt.m59549j(input, dateTimeFormatterM59547h);
            }
            if (format != c18533a.m59537a()) {
                return (UtcOffset) format.mo59633b(input);
            }
            DateTimeFormatter dateTimeFormatterM59546g = UtcOffsetJvmKt.m59546g();
            Intrinsics.checkNotNullExpressionValue(dateTimeFormatterM59546g, "access$getFourDigitsFormat(...)");
            return UtcOffsetJvmKt.m59549j(input, dateTimeFormatterM59546g);
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C18667j.f54171a;
        }

        public Companion() {
        }
    }

    /* renamed from: kotlinx.datetime.UtcOffset$a */
    public static final class C18533a {

        /* renamed from: a */
        public static final C18533a f53847a = new C18533a();

        /* renamed from: a */
        public final InterfaceC18585j m59537a() {
            return UtcOffsetFormatKt.m59626c();
        }

        /* renamed from: b */
        public final InterfaceC18585j m59538b() {
            return UtcOffsetFormatKt.m59627d();
        }

        /* renamed from: c */
        public final InterfaceC18585j m59539c() {
            return UtcOffsetFormatKt.m59628e();
        }
    }

    static {
        ZoneOffset UTC = ZoneOffset.UTC;
        Intrinsics.checkNotNullExpressionValue(UTC, "UTC");
        f53845b = new UtcOffset(UTC);
    }

    public UtcOffset(ZoneOffset zoneOffset) {
        Intrinsics.checkNotNullParameter(zoneOffset, "zoneOffset");
        this.zoneOffset = zoneOffset;
    }

    /* renamed from: a */
    public final int m59533a() {
        return this.zoneOffset.getTotalSeconds();
    }

    /* renamed from: b, reason: from getter */
    public final ZoneOffset getZoneOffset() {
        return this.zoneOffset;
    }

    public boolean equals(Object other) {
        return (other instanceof UtcOffset) && Intrinsics.areEqual(this.zoneOffset, ((UtcOffset) other).zoneOffset);
    }

    public int hashCode() {
        return this.zoneOffset.hashCode();
    }

    public String toString() {
        String string = this.zoneOffset.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
