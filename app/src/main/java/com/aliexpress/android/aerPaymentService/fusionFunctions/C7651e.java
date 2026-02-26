package com.aliexpress.android.aerPaymentService.fusionFunctions;

import android.content.Context;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.fusion.functions.InterfaceC8684c;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.C18800j;
import kw.InterfaceC18801k;
import p546r7.AbstractC20679a;

/* renamed from: com.aliexpress.android.aerPaymentService.fusionFunctions.e */
/* loaded from: classes.dex */
public final class C7651e implements InterfaceC8684c {

    /* renamed from: c */
    public static final a f23674c = new a(null);

    /* renamed from: a */
    public final Context f23675a;

    /* renamed from: b */
    public final String f23676b;

    /* renamed from: com.aliexpress.android.aerPaymentService.fusionFunctions.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7651e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23675a = context;
        this.f23676b = "getAliPayNativeParams";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        String strM17068k = AbstractC4064f.m17068k(this.f23675a);
        Intrinsics.checkNotNullExpressionValue(strM17068k, "getUmidToken(...)");
        String strM66168b = AbstractC20679a.m66168b(this.f23675a);
        Intrinsics.checkNotNullExpressionValue(strM66168b, "getUuid(...)");
        String apdidToken = APSecuritySdk.getInstance(this.f23675a).getApdidToken();
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to(DictionaryKeys.V2_UMID, new C18800j(strM17068k)), TuplesKt.m57998to("wdmDeviceId", new C18800j(strM66168b)));
        if (apdidToken != null) {
        }
        return AbstractC18803m.m60500a(mapMutableMapOf);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23676b;
    }
}
