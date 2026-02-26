package com.aliexpress.android.aerPaymentService.fusionFunctions;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.fusion.functions.InterfaceC8684c;
import com.yandex.pay.C13440b;
import com.yandex.pay.C13452c;
import com.yandex.pay.C13712d;
import com.yandex.pay.C13748e;
import com.yandex.pay.C13778o;
import com.yandex.pay.C13779p;
import com.yandex.pay.C13781r;
import com.yandex.pay.InterfaceC13784u;
import com.yandex.pay.PaymentData;
import com.yandex.pay.PaymentSessionKey;
import com.yandex.pay.YPayApiEnvironment;
import com.yandex.pay.YPayLauncher;
import com.yandex.pay.YPayResult;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.C18798h;
import kw.C18800j;
import kw.InterfaceC18801k;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class PaymentStartYandexPayFunction implements InterfaceC8684c {

    /* renamed from: e */
    public static final C7646b f23662e = new C7646b(null);

    /* renamed from: a */
    public final WeakReference f23663a;

    /* renamed from: b */
    public final String f23664b;

    /* renamed from: c */
    public C7645a f23665c;

    /* renamed from: d */
    public final YPayLauncher f23666d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/android/aerPaymentService/fusionFunctions/PaymentStartYandexPayFunction$Environment;", "", "<init>", "(Ljava/lang/String;I)V", "Sandbox", "Prod", "module-aer-payment-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class Environment {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Environment[] $VALUES;
        public static final Environment Sandbox = new Environment("Sandbox", 0);
        public static final Environment Prod = new Environment("Prod", 1);

        private static final /* synthetic */ Environment[] $values() {
            return new Environment[]{Sandbox, Prod};
        }

        static {
            Environment[] environmentArr$values = $values();
            $VALUES = environmentArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(environmentArr$values);
        }

        private Environment(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Environment> getEntries() {
            return $ENTRIES;
        }

        public static Environment valueOf(String str) {
            return (Environment) Enum.valueOf(Environment.class, str);
        }

        public static Environment[] values() {
            return (Environment[]) $VALUES.clone();
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/android/aerPaymentService/fusionFunctions/PaymentStartYandexPayFunction$InvalidArgumentException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "module-aer-payment-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class InvalidArgumentException extends Exception {
        public InvalidArgumentException() {
            super("Cannot parse parameter");
        }
    }

    /* renamed from: com.aliexpress.android.aerPaymentService.fusionFunctions.PaymentStartYandexPayFunction$a */
    /* loaded from: classes4.dex */
    public static final class C7645a {

        /* renamed from: a */
        public final Function2 f23667a;

        /* renamed from: b */
        public final Function0 f23668b;

        /* renamed from: c */
        public final Function2 f23669c;

        public C7645a(Function2 success, Function0 cancelled, Function2 failure) {
            Intrinsics.checkNotNullParameter(success, "success");
            Intrinsics.checkNotNullParameter(cancelled, "cancelled");
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.f23667a = success;
            this.f23668b = cancelled;
            this.f23669c = failure;
        }

        /* renamed from: a */
        public final Function0 m29015a() {
            return this.f23668b;
        }

        /* renamed from: b */
        public final Function2 m29016b() {
            return this.f23669c;
        }

        /* renamed from: c */
        public final Function2 m29017c() {
            return this.f23667a;
        }
    }

    /* renamed from: com.aliexpress.android.aerPaymentService.fusionFunctions.PaymentStartYandexPayFunction$b */
    public static final class C7646b {
        public /* synthetic */ C7646b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7646b() {
        }
    }

    public PaymentStartYandexPayFunction(WeakReference weakFragment) {
        Intrinsics.checkNotNullParameter(weakFragment, "weakFragment");
        this.f23663a = weakFragment;
        this.f23664b = "payment.startYandexPay";
        Fragment fragment = (Fragment) weakFragment.get();
        YPayLauncher yPayLauncher = null;
        if (fragment != null && C13778o.f41077a.m48996e()) {
            yPayLauncher = new YPayLauncher(fragment, new InterfaceC13784u() { // from class: com.aliexpress.android.aerPaymentService.fusionFunctions.i
                @Override // com.yandex.pay.InterfaceC13784u
                /* renamed from: a */
                public final void mo29022a(YPayResult yPayResult) {
                    PaymentStartYandexPayFunction.m29013j(this.f23680a, yPayResult);
                }
            });
        }
        this.f23666d = yPayLauncher;
    }

    /* renamed from: f */
    public static final Unit m29010f(InterfaceC8684c.a aVar, String orderId, String str) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        aVar.m32885d(1, AbstractC18803m.m60500a(orderId));
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public static final Unit m29011g(InterfaceC8684c.a aVar) {
        aVar.m32884c(2);
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static final Unit m29012h(InterfaceC8684c.a aVar, String errorMessage, String str) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        aVar.m32885d(3, AbstractC18803m.m60500a(errorMessage));
        return Unit.INSTANCE;
    }

    /* renamed from: j */
    public static final void m29013j(PaymentStartYandexPayFunction paymentStartYandexPayFunction, YPayResult result) {
        Function2 function2M29016b;
        Function0 function0M29015a;
        Function2 function2M29017c;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof YPayResult.Success) {
            C7645a c7645a = paymentStartYandexPayFunction.f23665c;
            if (c7645a != null && (function2M29017c = c7645a.m29017c()) != null) {
                YPayResult.Success success = (YPayResult.Success) result;
                String strM47868a = success.getOrderId().getValue();
                com.yandex.pay.Metadata metadataM47913a = success.getMetadata();
                function2M29017c.invoke(strM47868a, metadataM47913a != null ? metadataM47913a.getValue() : null);
            }
        } else if (result instanceof YPayResult.Cancelled) {
            C7645a c7645a2 = paymentStartYandexPayFunction.f23665c;
            if (c7645a2 != null && (function0M29015a = c7645a2.m29015a()) != null) {
                function0M29015a.invoke();
            }
        } else {
            if (!(result instanceof YPayResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            C7645a c7645a3 = paymentStartYandexPayFunction.f23665c;
            if (c7645a3 != null && (function2M29016b = c7645a3.m29016b()) != null) {
                YPayResult.Failure failure = (YPayResult.Failure) result;
                String strM47909a = failure.getErrorMsg();
                com.yandex.pay.Metadata metadataM47910b = failure.getMetadata();
                function2M29016b.invoke(strM47909a, metadataM47910b != null ? metadataM47910b.getValue() : null);
            }
        }
        paymentStartYandexPayFunction.f23665c = null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(final InterfaceC8684c.a args, InterfaceC8684c.b uiController) throws InvalidArgumentException {
        C18798h c18798h;
        Map mapM60487c;
        String lowerCase;
        YPayApiEnvironment yPayApiEnvironment;
        String strM60492c;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        C13778o c13778o = C13778o.f41077a;
        com.yandex.pay.Metadata metadata = null;
        byte b11 = 0;
        if (!c13778o.m48996e()) {
            args.m32885d(3, AbstractC18803m.m60500a("NotSupported"));
            return null;
        }
        Fragment fragment = (Fragment) this.f23663a.get();
        if (fragment == null) {
            return null;
        }
        try {
            InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
            c18798h = interfaceC18801kM32886e instanceof C18798h ? (C18798h) interfaceC18801kM32886e : null;
        } catch (InvalidArgumentException unused) {
            args.m32885d(3, AbstractC18803m.m60500a("InvalidArguments"));
        }
        if (c18798h == null || (mapM60487c = c18798h.m60487c()) == null) {
            throw new InvalidArgumentException();
        }
        C18800j c18800jM29014i = m29014i(mapM60487c, "merchantId");
        C18800j c18800jM29014i2 = m29014i(mapM60487c, "merchantName");
        C18800j c18800jM29014i3 = m29014i(mapM60487c, "merchantUrl");
        Object obj = mapM60487c.get("environment");
        C18800j c18800j = obj instanceof C18800j ? (C18800j) obj : null;
        C18800j c18800jM29014i4 = m29014i(mapM60487c, "paymentSession");
        C18800j c18800jM29014i5 = m29014i(mapM60487c, "paymentUrl");
        this.f23665c = new C7645a(new Function2() { // from class: com.aliexpress.android.aerPaymentService.fusionFunctions.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return PaymentStartYandexPayFunction.m29010f(args, (String) obj2, (String) obj3);
            }
        }, new Function0() { // from class: com.aliexpress.android.aerPaymentService.fusionFunctions.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaymentStartYandexPayFunction.m29011g(args);
            }
        }, new Function2() { // from class: com.aliexpress.android.aerPaymentService.fusionFunctions.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return PaymentStartYandexPayFunction.m29012h(args, (String) obj2, (String) obj3);
            }
        });
        if (c18800j == null || (strM60492c = c18800j.m60492c()) == null) {
            lowerCase = null;
        } else {
            lowerCase = strM60492c.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        Locale locale = Locale.ROOT;
        String lowerCase2 = "Sandbox".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
            yPayApiEnvironment = YPayApiEnvironment.SANDBOX;
        } else {
            String lowerCase3 = "Prod".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            yPayApiEnvironment = Intrinsics.areEqual(lowerCase, lowerCase3) ? YPayApiEnvironment.PROD : YPayApiEnvironment.PROD;
        }
        C13779p c13779p = new C13779p(new C13440b(new C13452c(c18800jM29014i.m60492c()), new C13712d(c18800jM29014i2.m60492c()), new C13748e(c18800jM29014i3.m60492c())), yPayApiEnvironment);
        PaymentSessionKey paymentSessionKey = new PaymentSessionKey(c18800jM29014i4.m60492c());
        Context contextM9619r4 = fragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        C13781r c13781r = new C13781r(c13778o.m48994c(contextM9619r4, c13779p, paymentSessionKey), new PaymentData.PaymentUrlFlowData(c18800jM29014i5.m60492c(), metadata, 2, b11 == true ? 1 : 0));
        YPayLauncher yPayLauncher = this.f23666d;
        if (yPayLauncher != null) {
            yPayLauncher.m47905e(c13781r);
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23664b;
    }

    /* renamed from: i */
    public final C18800j m29014i(Map map, String str) throws InvalidArgumentException {
        Object obj = map.get(str);
        C18800j c18800j = obj instanceof C18800j ? (C18800j) obj : null;
        if (c18800j != null) {
            return c18800j;
        }
        throw new InvalidArgumentException();
    }
}
