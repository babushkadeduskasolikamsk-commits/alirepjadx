package io.appmetrica.analytics.impl;

import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: io.appmetrica.analytics.impl.j4 */
/* loaded from: classes6.dex */
public final class C16347j4 extends C15954T5 {

    /* renamed from: q */
    public HashMap f47946q;

    /* renamed from: r */
    public C16290gm f47947r;

    /* renamed from: s */
    public C16240em f47948s;

    /* renamed from: t */
    public C16240em f47949t;

    /* renamed from: u */
    public C16746z3 f47950u;

    /* renamed from: v */
    public C16290gm f47951v;

    @VisibleForTesting
    public C16347j4(@NonNull C16408lf c16408lf) {
        this.f47946q = new HashMap();
        m54980a(c16408lf);
    }

    /* renamed from: b */
    public static C15954T5 m54976b(String str, String str2) {
        C15954T5 c15954t5 = new C15954T5("", 0);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = 5376;
        c15954t5.m54265a(str, str2);
        return c15954t5;
    }

    /* renamed from: n */
    public static C15954T5 m54977n() {
        C15954T5 c15954t5 = new C15954T5("", 0);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = 5632;
        return c15954t5;
    }

    /* renamed from: o */
    public static C15954T5 m54978o() {
        C15954T5 c15954t5 = new C15954T5("", 0);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15954t5.f46870d = 40961;
        return c15954t5;
    }

    /* renamed from: a */
    public final void m54981a(String str, String str2, EnumC16322i4 enumC16322i4) {
        if (StringUtils.equalsNullSafety(str, str2)) {
            this.f47946q.remove(enumC16322i4);
        } else {
            this.f47946q.put(enumC16322i4, Integer.valueOf(StringUtils.getUTF8Bytes(str).length - StringUtils.getUTF8Bytes(str2).length));
        }
        Iterator it = this.f47946q.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        this.f46873g = iIntValue;
    }

    @Override // io.appmetrica.analytics.impl.C15954T5
    @NonNull
    /* renamed from: c */
    public final void mo54271c(@Nullable String str) {
        C16290gm c16290gm = this.f47951v;
        c16290gm.getClass();
        this.f46874h = c16290gm.mo53957a(str);
    }

    /* renamed from: d */
    public final String m54983d(String str) {
        C16290gm c16290gm = this.f47947r;
        c16290gm.getClass();
        String strMo53957a = c16290gm.mo53957a(str);
        m54981a(str, strMo53957a, EnumC16322i4.NAME);
        return strMo53957a;
    }

    /* renamed from: e */
    public final String m54984e(String str) throws UnsupportedEncodingException {
        C16240em c16240em = this.f47948s;
        c16240em.getClass();
        String strMo53957a = c16240em.mo53957a(str);
        m54981a(str, strMo53957a, EnumC16322i4.VALUE);
        return strMo53957a;
    }

    /* renamed from: f */
    public final C16347j4 m54985f(@NonNull String str) {
        C16240em c16240em = this.f47949t;
        c16240em.getClass();
        String strMo53957a = c16240em.mo53957a(str);
        m54981a(str, strMo53957a, EnumC16322i4.VALUE);
        this.f46868b = strMo53957a;
        return this;
    }

    @NonNull
    /* renamed from: p */
    public final HashMap<EnumC16322i4, Integer> m54986p() {
        return this.f47946q;
    }

    @Override // io.appmetrica.analytics.impl.C15954T5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setName(@Nullable String str) {
        this.f46867a = m54983d(str);
    }

    @Override // io.appmetrica.analytics.impl.C15954T5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setValue(@Nullable String str) {
        this.f46868b = m54984e(str);
    }

    @Override // io.appmetrica.analytics.impl.C15954T5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @Nullable
    public final void setValueBytes(@Nullable byte[] bArr) {
        m54982a(bArr);
    }

    public C16347j4(String str, int i11, @NonNull C16408lf c16408lf) {
        this("", str, i11, c16408lf);
    }

    public C16347j4(String str, String str2, int i11, @NonNull C16408lf c16408lf) {
        this(str, str2, i11, 0, c16408lf);
    }

    public C16347j4(String str, String str2, int i11, int i12, @NonNull C16408lf c16408lf) {
        this.f47946q = new HashMap();
        m54980a(c16408lf);
        this.f46868b = m54984e(str);
        this.f46867a = m54983d(str2);
        setType(i11);
        setCustomType(i12);
    }

    /* renamed from: a */
    public final C16347j4 m54979a(@NonNull HashMap<EnumC16322i4, Integer> map) {
        this.f47946q = map;
        return this;
    }

    /* renamed from: a */
    public final void m54980a(C16408lf c16408lf) {
        this.f47947r = new C16290gm(1000, "event name", c16408lf);
        this.f47948s = new C16240em(245760, "event value", c16408lf);
        this.f47949t = new C16240em(1024000, "event extended value", c16408lf);
        this.f47950u = new C16746z3(245760, "event value bytes", c16408lf);
        this.f47951v = new C16290gm(200, "user profile id", c16408lf);
    }

    public C16347j4(byte[] bArr, @Nullable String str, int i11, @NonNull C16408lf c16408lf) {
        this.f47946q = new HashMap();
        m54980a(c16408lf);
        m54982a(bArr);
        this.f46867a = m54983d(str);
        setType(i11);
    }

    /* renamed from: a */
    public final void m54982a(byte[] bArr) {
        C16746z3 c16746z3 = this.f47950u;
        c16746z3.getClass();
        byte[] bArrMo53957a = c16746z3.mo53957a(bArr);
        EnumC16322i4 enumC16322i4 = EnumC16322i4.VALUE;
        if (bArr.length != bArrMo53957a.length) {
            this.f47946q.put(enumC16322i4, Integer.valueOf(bArr.length - bArrMo53957a.length));
        } else {
            this.f47946q.remove(enumC16322i4);
        }
        Iterator it = this.f47946q.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        this.f46873g = iIntValue;
        super.setValueBytes(bArrMo53957a);
    }

    /* renamed from: a */
    public static C15954T5 m54973a(@NonNull C16316hn c16316hn) {
        C15954T5 c15954t5M54978o = m54978o();
        c15954t5M54978o.setValue(new String(Base64.encode(MessageNano.toByteArray(c16316hn), 0)));
        return c15954t5M54978o;
    }

    /* renamed from: a */
    public static C16347j4 m54975a(C16408lf c16408lf, C16411li c16411li) {
        int length;
        C16347j4 c16347j4 = new C16347j4(c16408lf);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c16347j4.f46870d = 40976;
        C16361ji c16361ji = new C16361ji();
        c16361ji.f48006b = c16411li.f48103a.currency.getCurrencyCode().getBytes();
        c16361ji.f48010f = c16411li.f48103a.priceMicros;
        c16361ji.f48007c = StringUtils.stringToBytesForProtobuf(new C16290gm(200, "revenue productID", c16411li.f48107e).mo53957a(c16411li.f48103a.productID));
        c16361ji.f48005a = ((Integer) WrapUtils.getOrDefault(c16411li.f48103a.quantity, 1)).intValue();
        C16240em c16240em = c16411li.f48104b;
        String str = c16411li.f48103a.payload;
        c16240em.getClass();
        c16361ji.f48008d = StringUtils.stringToBytesForProtobuf(c16240em.mo53957a(str));
        if (AbstractC16391kn.m55072a(c16411li.f48103a.receipt)) {
            C16236ei c16236ei = new C16236ei();
            String str2 = (String) c16411li.f48105c.mo53957a(c16411li.f48103a.receipt.data);
            length = !StringUtils.equalsNullSafety(c16411li.f48103a.receipt.data, str2) ? c16411li.f48103a.receipt.data.length() : 0;
            String str3 = (String) c16411li.f48106d.mo53957a(c16411li.f48103a.receipt.signature);
            c16236ei.f47615a = StringUtils.stringToBytesForProtobuf(str2);
            c16236ei.f47616b = StringUtils.stringToBytesForProtobuf(str3);
            c16361ji.f48009e = c16236ei;
        } else {
            length = 0;
        }
        Pair pair = new Pair(MessageNano.toByteArray(c16361ji), Integer.valueOf(length));
        c16347j4.f46868b = c16347j4.m54984e(new String(Base64.encode((byte[]) pair.first, 0)));
        c16347j4.f46873g = ((Integer) pair.second).intValue();
        return c16347j4;
    }

    /* renamed from: a */
    public static C16347j4 m54974a(C16408lf c16408lf, C15534C c15534c) {
        C16347j4 c16347j4 = new C16347j4(c16408lf);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c16347j4.f46870d = 40977;
        C16617u c16617u = new C16617u();
        int length = 0;
        for (kotlin.Pair pair : CollectionsKt.listOf((Object[]) new kotlin.Pair[]{TuplesKt.m57998to(c15534c.f45942a.adNetwork, new C16642v(c16617u)), TuplesKt.m57998to(c15534c.f45942a.adPlacementId, new C16667w(c16617u)), TuplesKt.m57998to(c15534c.f45942a.adPlacementName, new C16692x(c16617u)), TuplesKt.m57998to(c15534c.f45942a.adUnitId, new C16717y(c16617u)), TuplesKt.m57998to(c15534c.f45942a.adUnitName, new C16742z(c16617u)), TuplesKt.m57998to(c15534c.f45942a.precision, new C15484A(c16617u)), TuplesKt.m57998to(c15534c.f45942a.currency.getCurrencyCode(), new C15509B(c16617u))})) {
            String str = (String) pair.getFirst();
            Function1 function1 = (Function1) pair.getSecond();
            C16290gm c16290gm = c15534c.f45943b;
            c16290gm.getClass();
            String strMo53957a = c16290gm.mo53957a(str);
            byte[] bArrStringToBytesForProtobuf = StringUtils.stringToBytesForProtobuf(str);
            byte[] bArrStringToBytesForProtobuf2 = StringUtils.stringToBytesForProtobuf(strMo53957a);
            function1.invoke(bArrStringToBytesForProtobuf2);
            length += bArrStringToBytesForProtobuf.length - bArrStringToBytesForProtobuf2.length;
        }
        Integer num = (Integer) AbstractC15559D.f45977a.get(c15534c.f45942a.adType);
        c16617u.f48669d = num != null ? num.intValue() : 0;
        C16592t c16592t = new C16592t();
        BigDecimal bigDecimal = c15534c.f45942a.adRevenue;
        BigInteger bigInteger = AbstractC16725y7.f48890a;
        int i11 = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(AbstractC16725y7.f48890a) <= 0 && bigIntegerUnscaledValue.compareTo(AbstractC16725y7.f48891b) >= 0) {
                break;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i11++;
        }
        kotlin.Pair pairM57998to = TuplesKt.m57998to(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i11));
        long jLongValue = ((Number) pairM57998to.getFirst()).longValue();
        int iIntValue = ((Number) pairM57998to.getSecond()).intValue();
        c16592t.f48594a = jLongValue;
        c16592t.f48595b = iIntValue;
        c16617u.f48667b = c16592t;
        Map<String, String> map = c15534c.f45942a.payload;
        if (map != null) {
            String strM54437b = AbstractC16055Xa.m54437b(map);
            C16240em c16240em = c15534c.f45944c;
            c16240em.getClass();
            byte[] bArrStringToBytesForProtobuf3 = StringUtils.stringToBytesForProtobuf(c16240em.mo53957a(strM54437b));
            c16617u.f48676k = bArrStringToBytesForProtobuf3;
            length += StringUtils.stringToBytesForProtobuf(strM54437b).length - bArrStringToBytesForProtobuf3.length;
        }
        kotlin.Pair pairM57998to2 = TuplesKt.m57998to(MessageNano.toByteArray(c16617u), Integer.valueOf(length));
        c16347j4.f46868b = c16347j4.m54984e(new String(Base64.encode((byte[]) pairM57998to2.getFirst(), 0)));
        c16347j4.f46873g = ((Integer) pairM57998to2.getSecond()).intValue();
        return c16347j4;
    }
}
