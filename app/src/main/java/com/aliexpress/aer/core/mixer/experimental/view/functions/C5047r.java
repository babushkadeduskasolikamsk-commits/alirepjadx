package com.aliexpress.aer.core.mixer.experimental.view.functions;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.fusion.functions.InterfaceC8684c;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.r */
/* loaded from: classes.dex */
public final class C5047r implements InterfaceC8684c {

    /* renamed from: c */
    public static final a f17799c = new a(null);

    /* renamed from: a */
    public final WeakReference f17800a;

    /* renamed from: b */
    public final String f17801b;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.r$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5047r(WeakReference contextWeak) {
        Intrinsics.checkNotNullParameter(contextWeak, "contextWeak");
        this.f17800a = contextWeak;
        this.f17801b = "handleExternalDeeplink";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j == null) {
            return null;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(c18800j.m60492c()));
        Context context = (Context) this.f17800a.get();
        if (context == null) {
            args.m32884c(2);
            return null;
        }
        try {
            context.startActivity(intent);
            args.m32884c(1);
        } catch (ActivityNotFoundException unused) {
            args.m32884c(2);
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17801b;
    }
}
