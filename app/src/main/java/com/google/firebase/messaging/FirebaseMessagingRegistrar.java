package com.google.firebase.messaging;

import android.support.v4.media.AbstractC0272a;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.C12096f;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import com.google.firebase.datatransport.TransportBackend;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import e50.AbstractC14162h;
import e50.InterfaceC14163i;
import h40.InterfaceC15043d;
import j40.InterfaceC17431a;
import java.util.Arrays;
import java.util.List;
import l40.InterfaceC18858g;
import p797yy.InterfaceC23277i;

@Keep
@KeepForSdk
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* renamed from: a */
    public static /* synthetic */ FirebaseMessaging m43657a(Qualified qualified, InterfaceC11934e interfaceC11934e) {
        C12096f c12096f = (C12096f) interfaceC11934e.mo42959a(C12096f.class);
        AbstractC0272a.m854a(interfaceC11934e.mo42959a(InterfaceC17431a.class));
        return new FirebaseMessaging(c12096f, null, interfaceC11934e.mo42965g(InterfaceC14163i.class), interfaceC11934e.mo42965g(HeartBeatInfo.class), (InterfaceC18858g) interfaceC11934e.mo42959a(InterfaceC18858g.class), interfaceC11934e.mo42960b(qualified), (InterfaceC15043d) interfaceC11934e.mo42959a(InterfaceC15043d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C11932c> getComponents() {
        final Qualified qualifiedM42953a = Qualified.m42953a(TransportBackend.class, InterfaceC23277i.class);
        return Arrays.asList(C11932c.m42972e(FirebaseMessaging.class).m42993h(LIBRARY_NAME).m42987b(C11947r.m43045l(C12096f.class)).m42987b(C11947r.m43041h(InterfaceC17431a.class)).m42987b(C11947r.m43043j(InterfaceC14163i.class)).m42987b(C11947r.m43043j(HeartBeatInfo.class)).m42987b(C11947r.m43045l(InterfaceC18858g.class)).m42987b(C11947r.m43042i(qualifiedM42953a)).m42987b(C11947r.m43045l(InterfaceC15043d.class)).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.messaging.y
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return FirebaseMessagingRegistrar.m43657a(qualifiedM42953a, interfaceC11934e);
            }
        }).m42988c().m42989d(), AbstractC14162h.m50096b(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
