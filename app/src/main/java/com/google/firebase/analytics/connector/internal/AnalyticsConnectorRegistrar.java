package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.C12096f;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import e50.AbstractC14162h;
import h40.InterfaceC15043d;
import java.util.Arrays;
import java.util.List;
import p30.C20049b;
import p30.InterfaceC20048a;

@Keep
@KeepForSdk
/* loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC20048a lambda$getComponents$0(InterfaceC11934e interfaceC11934e) {
        return C20049b.m64341h((C12096f) interfaceC11934e.mo42959a(C12096f.class), (Context) interfaceC11934e.mo42959a(Context.class), (InterfaceC15043d) interfaceC11934e.mo42959a(InterfaceC15043d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    @KeepForSdk
    public List<C11932c> getComponents() {
        return Arrays.asList(C11932c.m42972e(InterfaceC20048a.class).m42987b(C11947r.m43045l(C12096f.class)).m42987b(C11947r.m43045l(Context.class)).m42987b(C11947r.m43045l(InterfaceC15043d.class)).m42991f(new InterfaceC11937h() { // from class: q30.a
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final /* synthetic */ Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return AnalyticsConnectorRegistrar.lambda$getComponents$0(interfaceC11934e);
            }
        }).m42990e().m42989d(), AbstractC14162h.m50096b("fire-analytics", "22.5.0"));
    }
}
