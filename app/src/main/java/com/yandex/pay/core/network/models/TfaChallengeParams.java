package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.phone.Phone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0002\u00152BI\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0018R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b&\u0010\"\u001a\u0004\b%\u0010\u001aR \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010$\u0012\u0004\b)\u0010\"\u001a\u0004\b(\u0010\u001aR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010\u001f\u0012\u0004\b,\u0010\"\u001a\u0004\b+\u0010\u0018R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010\"\u001a\u0004\b/\u00100¨\u00063"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/TfaChallengeParams;", "", "", "seen0", "", "state", "retryBudget", "submitBudget", "Lcom/yandex/pay/core/network/models/phone/Phone;", "phone", "timeToRetry", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;IILjava/lang/String;Ljava/lang/Integer;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/TfaChallengeParams;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getState", "getState$annotations", "()V", "b", "I", "getRetryBudget", "getRetryBudget$annotations", "c", "getSubmitBudget", "getSubmitBudget$annotations", "d", "getPhone-SNQ1ZkE", "getPhone-SNQ1ZkE$annotations", "e", "Ljava/lang/Integer;", "getTimeToRetry", "()Ljava/lang/Integer;", "getTimeToRetry$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class TfaChallengeParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final String state;

    /* renamed from: b, reason: from kotlin metadata */
    public final int retryBudget;

    /* renamed from: c, reason: from kotlin metadata */
    public final int submitBudget;

    /* renamed from: d, reason: from kotlin metadata */
    public final String phone;

    /* renamed from: e, reason: from kotlin metadata */
    public final Integer timeToRetry;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/TfaChallengeParams$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/TfaChallengeParams;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13598a.f40461a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.TfaChallengeParams$a */
    public /* synthetic */ class C13598a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13598a f40461a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13598a c13598a = new C13598a();
            f40461a = c13598a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.TfaChallengeParams", c13598a, 5);
            c22109g2.m70506o("state", false);
            c22109g2.m70506o("retry_budget", false);
            c22109g2.m70506o("submit_budget", false);
            c22109g2.m70506o("phone", false);
            c22109g2.m70506o("time_to_retry", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TfaChallengeParams deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            String value;
            Integer num;
            int i11;
            int i12;
            int i13;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                int iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                int iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 2);
                Phone phone = (Phone) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, Phone.C13652a.f40667a, null);
                value = phone != null ? phone.getValue() : null;
                num = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22178v0.f65814a, null);
                i11 = iMo60356C2;
                i12 = iMo60356C;
                i13 = 31;
            } else {
                strMo60357D = null;
                String value2 = null;
                Integer num2 = null;
                int iMo60356C3 = 0;
                int iMo60356C4 = 0;
                int i14 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i14 |= 1;
                    } else if (iMo60093w == 1) {
                        iMo60356C4 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                        i14 |= 2;
                    } else if (iMo60093w == 2) {
                        iMo60356C3 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 2);
                        i14 |= 4;
                    } else if (iMo60093w == 3) {
                        Phone phone2 = (Phone) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, Phone.C13652a.f40667a, value2 != null ? Phone.m48519a(value2) : null);
                        value2 = phone2 != null ? phone2.getValue() : null;
                        i14 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        num2 = (Integer) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22178v0.f65814a, num2);
                        i14 |= 16;
                    }
                }
                value = value2;
                num = num2;
                i11 = iMo60356C3;
                i12 = iMo60356C4;
                i13 = i14;
            }
            String str = strMo60357D;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new TfaChallengeParams(i13, str, i12, i11, value, num, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, TfaChallengeParams value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            TfaChallengeParams.m48264a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22178v0 c22178v0 = C22178v0.f65814a;
            return new InterfaceC20417b[]{C22180v2.f65818a, c22178v0, c22178v0, AbstractC20722a.m66310u(Phone.C13652a.f40667a), AbstractC20722a.m66310u(c22178v0)};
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

    public /* synthetic */ TfaChallengeParams(int i11, String str, int i12, int i13, String str2, Integer num, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, i12, i13, str2, num, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48264a(TfaChallengeParams self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.state);
        output.mo69757m(serialDesc, 1, self.retryBudget);
        output.mo69757m(serialDesc, 2, self.submitBudget);
        Phone.C13652a c13652a = Phone.C13652a.f40667a;
        String str = self.phone;
        output.mo60156D(serialDesc, 3, c13652a, str != null ? Phone.m48519a(str) : null);
        output.mo60156D(serialDesc, 4, C22178v0.f65814a, self.timeToRetry);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.yandex.pay.core.network.models.TfaChallengeParams
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.yandex.pay.core.network.models.TfaChallengeParams r5 = (com.yandex.pay.core.network.models.TfaChallengeParams) r5
            java.lang.String r1 = r4.state
            java.lang.String r3 = r5.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.retryBudget
            int r3 = r5.retryBudget
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.submitBudget
            int r3 = r5.submitBudget
            if (r1 == r3) goto L25
            return r2
        L25:
            java.lang.String r1 = r4.phone
            java.lang.String r3 = r5.phone
            if (r1 != 0) goto L31
            if (r3 != 0) goto L2f
            r1 = 1
            goto L38
        L2f:
            r1 = 0
            goto L38
        L31:
            if (r3 != 0) goto L34
            goto L2f
        L34:
            boolean r1 = com.yandex.pay.core.network.models.phone.Phone.m48522d(r1, r3)
        L38:
            if (r1 != 0) goto L3b
            return r2
        L3b:
            java.lang.Integer r1 = r4.timeToRetry
            java.lang.Integer r5 = r5.timeToRetry
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L46
            return r2
        L46:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.models.TfaChallengeParams.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int iHashCode = ((((this.state.hashCode() * 31) + this.retryBudget) * 31) + this.submitBudget) * 31;
        String str = this.phone;
        int iM48523e = (iHashCode + (str == null ? 0 : Phone.m48523e(str))) * 31;
        Integer num = this.timeToRetry;
        return iM48523e + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.state;
        int i11 = this.retryBudget;
        int i12 = this.submitBudget;
        String str2 = this.phone;
        return "TfaChallengeParams(state=" + str + ", retryBudget=" + i11 + ", submitBudget=" + i12 + ", phone=" + (str2 == null ? "null" : Phone.m48524f(str2)) + ", timeToRetry=" + this.timeToRetry + ")";
    }

    public /* synthetic */ TfaChallengeParams(int i11, String str, int i12, int i13, String str2, Integer num, AbstractC22159q2 abstractC22159q2) {
        if (31 != (i11 & 31)) {
            AbstractC22084b2.m70440a(i11, 31, C13598a.f40461a.getDescriptor());
        }
        this.state = str;
        this.retryBudget = i12;
        this.submitBudget = i13;
        this.phone = str2;
        this.timeToRetry = num;
    }
}
