package com.google.firebase.sessions.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface SessionSubscriber {

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/google/firebase/sessions/api/SessionSubscriber$Name;", "", "(Ljava/lang/String;I)V", "CRASHLYTICS", "PERFORMANCE", "MATT_SAYS_HI", "com.google.firebase-firebase-sessions"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
    public enum Name {
        CRASHLYTICS,
        PERFORMANCE,
        MATT_SAYS_HI
    }

    /* renamed from: com.google.firebase.sessions.api.SessionSubscriber$a */
    public static final class C12289a {

        /* renamed from: a */
        public final String f36932a;

        public C12289a(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.f36932a = sessionId;
        }

        /* renamed from: a */
        public final String m44416a() {
            return this.f36932a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C12289a) && Intrinsics.areEqual(this.f36932a, ((C12289a) obj).f36932a);
        }

        public int hashCode() {
            return this.f36932a.hashCode();
        }

        public String toString() {
            return "SessionDetails(sessionId=" + this.f36932a + ')';
        }
    }

    /* renamed from: a */
    boolean mo43246a();

    /* renamed from: b */
    Name mo43247b();

    /* renamed from: c */
    void mo43248c(C12289a c12289a);
}
