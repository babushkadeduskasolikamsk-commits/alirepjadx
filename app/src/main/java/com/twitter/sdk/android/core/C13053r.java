package com.twitter.sdk.android.core;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* renamed from: com.twitter.sdk.android.core.r */
/* loaded from: classes5.dex */
public class C13053r {

    /* renamed from: a */
    public final Context f38700a;

    /* renamed from: b */
    public final InterfaceC13019f f38701b;

    /* renamed from: c */
    public final TwitterAuthConfig f38702c;

    /* renamed from: d */
    public final ExecutorService f38703d;

    /* renamed from: e */
    public final Boolean f38704e;

    /* renamed from: com.twitter.sdk.android.core.r$b */
    public static class b {

        /* renamed from: a */
        public final Context f38705a;

        /* renamed from: b */
        public InterfaceC13019f f38706b;

        /* renamed from: c */
        public TwitterAuthConfig f38707c;

        /* renamed from: d */
        public ExecutorService f38708d;

        /* renamed from: e */
        public Boolean f38709e;

        public b(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.f38705a = context.getApplicationContext();
        }

        /* renamed from: a */
        public C13053r m46788a() {
            return new C13053r(this.f38705a, this.f38706b, this.f38707c, this.f38708d, this.f38709e);
        }

        /* renamed from: b */
        public b m46789b(TwitterAuthConfig twitterAuthConfig) {
            if (twitterAuthConfig == null) {
                throw new IllegalArgumentException("TwitterAuthConfig must not be null.");
            }
            this.f38707c = twitterAuthConfig;
            return this;
        }
    }

    public C13053r(Context context, InterfaceC13019f interfaceC13019f, TwitterAuthConfig twitterAuthConfig, ExecutorService executorService, Boolean bool) {
        this.f38700a = context;
        this.f38701b = interfaceC13019f;
        this.f38702c = twitterAuthConfig;
        this.f38703d = executorService;
        this.f38704e = bool;
    }
}
