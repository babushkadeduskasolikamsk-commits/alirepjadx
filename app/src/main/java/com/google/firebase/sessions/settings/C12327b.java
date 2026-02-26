package com.google.firebase.sessions.settings;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.sessions.settings.InterfaceC12334i;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* renamed from: com.google.firebase.sessions.settings.b */
/* loaded from: classes5.dex */
public final class C12327b implements InterfaceC12334i {

    /* renamed from: b */
    public static final a f37071b = new a(null);

    /* renamed from: a */
    public final Bundle f37072a;

    /* renamed from: com.google.firebase.sessions.settings.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C12327b(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Bundle bundle = appContext.getPackageManager().getApplicationInfo(appContext.getPackageName(), 128).metaData;
        this.f37072a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // com.google.firebase.sessions.settings.InterfaceC12334i
    /* renamed from: a */
    public Boolean mo44493a() {
        if (this.f37072a.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(this.f37072a.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // com.google.firebase.sessions.settings.InterfaceC12334i
    /* renamed from: b */
    public Duration mo44494b() {
        if (this.f37072a.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return Duration.m75654boximpl(DurationKt.toDuration(this.f37072a.getInt("firebase_sessions_sessions_restart_timeout"), DurationUnit.SECONDS));
        }
        return null;
    }

    @Override // com.google.firebase.sessions.settings.InterfaceC12334i
    /* renamed from: c */
    public Double mo44495c() {
        if (this.f37072a.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(this.f37072a.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }

    @Override // com.google.firebase.sessions.settings.InterfaceC12334i
    /* renamed from: d */
    public Object mo44496d(Continuation continuation) {
        return InterfaceC12334i.a.m44544a(this, continuation);
    }
}
