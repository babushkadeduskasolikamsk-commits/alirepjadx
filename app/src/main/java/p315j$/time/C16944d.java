package p315j$.time;

import io.appmetrica.analytics.impl.C16177c9;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.format.DateTimeFormatterBuilder;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.C17088h;
import p315j$.util.C17089i;
import p315j$.util.C17091k;
import p315j$.util.function.Function$CC;
import p315j$.util.stream.Collectors;

/* renamed from: j$.time.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C16944d implements TemporalQuery, InterfaceC17005m, IntFunction, Supplier, BiConsumer, BinaryOperator, Function, DoubleBinaryOperator, ObjDoubleConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f49482a;

    public /* synthetic */ C16944d(int i11) {
        this.f49482a = i11;
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f49482a) {
            case 15:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case C16177c9.f47433J /* 27 */:
                break;
        }
        return AbstractC16906a.m55946c(this, biConsumer);
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        return AbstractC16906a.m55947d(this, function);
    }

    /* renamed from: andThen, reason: collision with other method in class */
    public /* synthetic */ Function m74304andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Set set = Collectors.f49916a;
        return obj;
    }

    @Override // java.util.function.DoubleBinaryOperator
    public double applyAsDouble(double d11, double d12) {
        return Math.min(d11, d12);
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        ChronoField chronoField = ChronoField.DAY_OF_MONTH;
        return interfaceC17004l.mo55996b(chronoField, interfaceC17004l.mo55987j(chronoField).f49655d);
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        List list = (List) obj;
        Set set = Collectors.f49916a;
        list.addAll((List) obj2);
        return list;
    }

    @Override // p315j$.time.temporal.TemporalQuery
    public Object queryFrom(TemporalAccessor temporalAccessor) {
        int i11 = this.f49482a;
        C16944d c16944d = AbstractC17008p.f49645a;
        switch (i11) {
            case 0:
                return LocalDate.m56001O(temporalAccessor);
            case 1:
                return LocalDateTime.m56029N(temporalAccessor);
            case 2:
                return LocalTime.m56044N(temporalAccessor);
            case 3:
                C16944d c16944d2 = DateTimeFormatterBuilder.f49507h;
                ZoneId zoneId = (ZoneId) temporalAccessor.mo55984D(c16944d);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 4:
            default:
                ChronoField chronoField = ChronoField.NANO_OF_DAY;
                if (temporalAccessor.mo55985d(chronoField)) {
                    return LocalTime.ofNanoOfDay(temporalAccessor.mo55983B(chronoField));
                }
                return null;
            case 5:
                return (ZoneId) temporalAccessor.mo55984D(c16944d);
            case 6:
                return (InterfaceC16927j) temporalAccessor.mo55984D(AbstractC17008p.f49646b);
            case 7:
                return (InterfaceC17009q) temporalAccessor.mo55984D(AbstractC17008p.f49647c);
            case 8:
                ChronoField chronoField2 = ChronoField.OFFSET_SECONDS;
                if (temporalAccessor.mo55985d(chronoField2)) {
                    return ZoneOffset.ofTotalSeconds(temporalAccessor.mo55986h(chronoField2));
                }
                return null;
            case 9:
                ZoneId zoneId2 = (ZoneId) temporalAccessor.mo55984D(c16944d);
                return zoneId2 != null ? zoneId2 : (ZoneId) temporalAccessor.mo55984D(AbstractC17008p.f49648d);
            case 10:
                ChronoField chronoField3 = ChronoField.EPOCH_DAY;
                if (temporalAccessor.mo55985d(chronoField3)) {
                    return LocalDate.m56003V(temporalAccessor.mo55983B(chronoField3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f49482a) {
            case 5:
                return "ZoneId";
            case 6:
                return "Chronology";
            case 7:
                return "Precision";
            case 8:
                return "ZoneOffset";
            case 9:
                return "Zone";
            case 10:
                return "LocalDate";
            case 11:
                return "LocalTime";
            default:
                return super.toString();
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f49482a) {
            case 13:
                return new C17088h();
            case 14:
                return new ArrayList();
            case 15:
            case 18:
            case 19:
            default:
                return new double[4];
            case 16:
                return new C17089i();
            case 17:
                return new C17091k();
            case 20:
                return new LinkedHashSet();
        }
    }

    @Override // java.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d11) {
        switch (this.f49482a) {
            case 26:
                double[] dArr = (double[]) obj;
                dArr[2] = dArr[2] + 1.0d;
                Collectors.m56359a(dArr, d11);
                dArr[3] = dArr[3] + d11;
                break;
            default:
                ((C17088h) obj).accept(d11);
                break;
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f49482a) {
            case 15:
                ((List) obj).add(obj2);
                break;
            case 21:
                ((LinkedHashSet) obj).add(obj2);
                break;
            case 22:
                ((LinkedHashSet) obj).addAll((LinkedHashSet) obj2);
                break;
            case 23:
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                Collectors.m56359a(dArr, dArr2[0]);
                Collectors.m56359a(dArr, dArr2[1]);
                dArr[2] = dArr[2] + dArr2[2];
                break;
            case C16177c9.f47433J /* 27 */:
                double[] dArr3 = (double[]) obj;
                double[] dArr4 = (double[]) obj2;
                Collectors.m56359a(dArr3, dArr4[0]);
                Collectors.m56359a(dArr3, dArr4[1]);
                dArr3[2] = dArr3[2] + dArr4[2];
                dArr3[3] = dArr3[3] + dArr4[3];
                break;
            default:
                ((C17088h) obj).m56330a((C17088h) obj2);
                break;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i11) {
        return new Object[i11];
    }
}
