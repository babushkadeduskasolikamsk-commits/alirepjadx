package p682vp;

import android.content.SharedPreferences;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p364kf.C17759a;
import p682vp.C22568b;

/* renamed from: vp.b */
/* loaded from: classes.dex */
public final class C22568b implements InterfaceC22569c {

    /* renamed from: a */
    public static final C22568b f67111a = new C22568b();

    /* renamed from: vp.b$a */
    public static final class a {

        /* renamed from: a */
        public static final a f67112a = new a();

        /* renamed from: b */
        public static final Lazy f67113b = LazyKt.lazy(new Function0() { // from class: vp.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22568b.a.m71949f();
            }
        });

        /* renamed from: f */
        public static final SharedPreferences m71949f() {
            return AbstractC8160a.m30717b().getSharedPreferences("com.alibaba.aliexpresshd", 0);
        }

        /* renamed from: b */
        public final String m71950b(String defaultValue) {
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            String string = m71951c().getString("currency_code_key", defaultValue);
            Intrinsics.checkNotNull(string);
            String strM71952d = m71952d(string);
            if (strM71952d != null && !Intrinsics.areEqual(strM71952d, string)) {
                m71953e(strM71952d);
            }
            return strM71952d;
        }

        /* renamed from: c */
        public final SharedPreferences m71951c() {
            Object value = f67113b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (SharedPreferences) value;
        }

        /* renamed from: d */
        public final String m71952d(String currencyCode) {
            Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
            if (currencyCode.length() == 0) {
                return null;
            }
            return StringsKt.equals(currencyCode, "BYR", true) ? "BYN" : currencyCode;
        }

        /* renamed from: e */
        public final void m71953e(String currencyCode) {
            Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
            SharedPreferences.Editor editorEdit = m71951c().edit();
            editorEdit.putString("currency_code_key", currencyCode);
            editorEdit.apply();
        }
    }

    @Override // p682vp.InterfaceC22569c
    /* renamed from: a */
    public synchronized void mo71946a(String currencyCode) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        a.f67112a.m71953e(currencyCode);
    }

    @Override // p682vp.InterfaceC22569c
    /* renamed from: b */
    public String mo71947b() {
        ShipTo shipToMo29931b = C7940a.f24493a.mo29931b();
        a aVar = a.f67112a;
        String str = "RUB";
        String strM71950b = aVar.m71950b("RUB");
        if (!shipToMo29931b.m29914i()) {
            if (shipToMo29931b.m29915j() && !C17759a.m57829Y()) {
                str = "UZS";
            } else if (shipToMo29931b.m29913h() && C17759a.m57855n()) {
                str = "BYN";
            } else if (strM71950b != null) {
                str = strM71950b;
            }
        }
        if (!Intrinsics.areEqual(strM71950b, str)) {
            aVar.m71953e(str);
        }
        return str;
    }
}
