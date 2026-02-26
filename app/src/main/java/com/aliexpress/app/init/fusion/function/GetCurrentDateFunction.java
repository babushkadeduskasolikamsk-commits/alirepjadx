package com.aliexpress.app.init.fusion.function;

import com.fusion.functions.InterfaceC8684c;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kw.AbstractC18803m;
import kw.C18800j;
import kw.InterfaceC18801k;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import p315j$.util.DesugarTimeZone;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22108g1;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;
import va0.AbstractC22443a;

/* loaded from: classes.dex */
public final class GetCurrentDateFunction implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23744a = "getCurrentDate";

    @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0083\b\u0018\u0000 92\u00020\u0001:\u0002\u001a9BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBe\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b%\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001d¨\u0006:"}, m57991d2 = {"Lcom/aliexpress/app/init/fusion/function/GetCurrentDateFunction$Date;", "", "", "year", "month", "day", "hour", "minute", "second", "millisecond", "", IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, "", "timezone", "<init>", "(IIIIIIIJLjava/lang/String;)V", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(IIIIIIIIJLjava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/aliexpress/app/init/fusion/function/GetCurrentDateFunction$Date;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getYear", "b", "getMonth", "c", "getDay", "d", "getHour", "e", "getMinute", "f", "getSecond", "g", "getMillisecond", "h", "J", "getTimestamp", "()J", "i", "Ljava/lang/String;", "getTimezone", "Companion", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class Date {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int year;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int month;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int day;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int hour;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int minute;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int second;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int millisecond;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final long timestamp;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final String timezone;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/app/init/fusion/function/GetCurrentDateFunction$Date$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/app/init/fusion/function/GetCurrentDateFunction$Date;", "serializer", "()Lqa0/b;", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C7698a.f23754a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: com.aliexpress.app.init.fusion.function.GetCurrentDateFunction$Date$a */
        public /* synthetic */ class C7698a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C7698a f23754a;

            @NotNull
            private static final InterfaceC21492f descriptor;

            static {
                C7698a c7698a = new C7698a();
                f23754a = c7698a;
                C22109g2 c22109g2 = new C22109g2("com.aliexpress.app.init.fusion.function.GetCurrentDateFunction.Date", c7698a, 9);
                c22109g2.m70506o("year", false);
                c22109g2.m70506o("month", false);
                c22109g2.m70506o("day", false);
                c22109g2.m70506o("hour", false);
                c22109g2.m70506o("minute", false);
                c22109g2.m70506o("second", false);
                c22109g2.m70506o("millisecond", false);
                c22109g2.m70506o(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, false);
                c22109g2.m70506o("timezone", false);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Date deserialize(InterfaceC21831e decoder) {
                int iMo60356C;
                int i11;
                String strMo60357D;
                int i12;
                int i13;
                int i14;
                int i15;
                int i16;
                int i17;
                long j11;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                int i18 = 0;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                    int iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                    int iMo60356C3 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 2);
                    int iMo60356C4 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                    int iMo60356C5 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 4);
                    int iMo60356C6 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 5);
                    int iMo60356C7 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 6);
                    long jMo60365o = interfaceC21829cMo60071b.mo60365o(interfaceC21492f, 7);
                    strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 8);
                    i12 = iMo60356C7;
                    i13 = iMo60356C6;
                    i14 = iMo60356C4;
                    i15 = iMo60356C5;
                    i16 = iMo60356C3;
                    i17 = iMo60356C2;
                    j11 = jMo60365o;
                    i11 = 511;
                } else {
                    long jMo60365o2 = 0;
                    int iMo60356C8 = 0;
                    int iMo60356C9 = 0;
                    int iMo60356C10 = 0;
                    int iMo60356C11 = 0;
                    int iMo60356C12 = 0;
                    int iMo60356C13 = 0;
                    boolean z11 = true;
                    String strMo60357D2 = null;
                    iMo60356C = 0;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                        switch (iMo60093w) {
                            case -1:
                                z11 = false;
                                break;
                            case 0:
                                i18 |= 1;
                                iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                                continue;
                            case 1:
                                iMo60356C13 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                                i18 |= 2;
                                continue;
                            case 2:
                                iMo60356C12 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 2);
                                i18 |= 4;
                                break;
                            case 3:
                                iMo60356C10 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                                i18 |= 8;
                                break;
                            case 4:
                                iMo60356C11 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 4);
                                i18 |= 16;
                                break;
                            case 5:
                                iMo60356C9 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 5);
                                i18 |= 32;
                                break;
                            case 6:
                                iMo60356C8 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 6);
                                i18 |= 64;
                                break;
                            case 7:
                                jMo60365o2 = interfaceC21829cMo60071b.mo60365o(interfaceC21492f, 7);
                                i18 |= 128;
                                break;
                            case 8:
                                strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 8);
                                i18 |= 256;
                                break;
                            default:
                                throw new UnknownFieldException(iMo60093w);
                        }
                    }
                    i11 = i18;
                    strMo60357D = strMo60357D2;
                    i12 = iMo60356C8;
                    i13 = iMo60356C9;
                    i14 = iMo60356C10;
                    i15 = iMo60356C11;
                    i16 = iMo60356C12;
                    i17 = iMo60356C13;
                    j11 = jMo60365o2;
                }
                int i19 = iMo60356C;
                interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                return new Date(i11, i19, i17, i16, i14, i15, i13, i12, j11, strMo60357D, null);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC21832f encoder, Date value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                Date.m29156a(value, interfaceC21830dMo60114b, interfaceC21492f);
                interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
            }

            @Override // ua0.InterfaceC22137m0
            public final InterfaceC20417b[] childSerializers() {
                C22178v0 c22178v0 = C22178v0.f65814a;
                return new InterfaceC20417b[]{c22178v0, c22178v0, c22178v0, c22178v0, c22178v0, c22178v0, c22178v0, C22108g1.f65701a, C22180v2.f65818a};
            }

            @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
            public final InterfaceC21492f getDescriptor() {
                return descriptor;
            }

            @Override // ua0.InterfaceC22137m0
            public InterfaceC20417b[] typeParametersSerializers() {
                return InterfaceC22137m0.a.m70582a(this);
            }
        }

        public /* synthetic */ Date(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, long j11, String str, AbstractC22159q2 abstractC22159q2) {
            if (511 != (i11 & 511)) {
                AbstractC22084b2.m70440a(i11, 511, C7698a.f23754a.getDescriptor());
            }
            this.year = i12;
            this.month = i13;
            this.day = i14;
            this.hour = i15;
            this.minute = i16;
            this.second = i17;
            this.millisecond = i18;
            this.timestamp = j11;
            this.timezone = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ void m29156a(Date self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            output.mo69757m(serialDesc, 0, self.year);
            output.mo69757m(serialDesc, 1, self.month);
            output.mo69757m(serialDesc, 2, self.day);
            output.mo69757m(serialDesc, 3, self.hour);
            output.mo69757m(serialDesc, 4, self.minute);
            output.mo69757m(serialDesc, 5, self.second);
            output.mo69757m(serialDesc, 6, self.millisecond);
            output.mo69753i(serialDesc, 7, self.timestamp);
            output.mo69759s(serialDesc, 8, self.timezone);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Date)) {
                return false;
            }
            Date date = (Date) other;
            return this.year == date.year && this.month == date.month && this.day == date.day && this.hour == date.hour && this.minute == date.minute && this.second == date.second && this.millisecond == date.millisecond && this.timestamp == date.timestamp && Intrinsics.areEqual(this.timezone, date.timezone);
        }

        public int hashCode() {
            return (((((((((((((((this.year * 31) + this.month) * 31) + this.day) * 31) + this.hour) * 31) + this.minute) * 31) + this.second) * 31) + this.millisecond) * 31) + AbstractC0051k.m126a(this.timestamp)) * 31) + this.timezone.hashCode();
        }

        public String toString() {
            return "Date(year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", hour=" + this.hour + ", minute=" + this.minute + ", second=" + this.second + ", millisecond=" + this.millisecond + ", timestamp=" + this.timestamp + ", timezone=" + this.timezone + ")";
        }

        public Date(int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, String timezone) {
            Intrinsics.checkNotNullParameter(timezone, "timezone");
            this.year = i11;
            this.month = i12;
            this.day = i13;
            this.hour = i14;
            this.minute = i15;
            this.second = i16;
            this.millisecond = i17;
            this.timestamp = j11;
            this.timezone = timezone;
        }
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        TimeZone timeZone;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        String strM60492c = c18800j != null ? c18800j.m60492c() : null;
        if (strM60492c == null || (timeZone = DesugarTimeZone.getTimeZone(strM60492c)) == null) {
            timeZone = TimeZone.getDefault();
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        int i11 = calendar.get(1);
        int i12 = 1 + calendar.get(2);
        int i13 = calendar.get(5);
        int i14 = calendar.get(11);
        int i15 = calendar.get(12);
        int i16 = calendar.get(13);
        int i17 = calendar.get(14);
        long timeInMillis = calendar.getTimeInMillis();
        String displayName = calendar.getTimeZone().getDisplayName(false, 0);
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        Date date = new Date(i11, i12, i13, i14, i15, i16, i17, timeInMillis, displayName);
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        aVar.mo65355a();
        return AbstractC18803m.m60501b(aVar.m71658e(Date.INSTANCE.serializer(), date));
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23744a;
    }
}
