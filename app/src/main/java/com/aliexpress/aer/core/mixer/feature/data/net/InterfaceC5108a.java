package com.aliexpress.aer.core.mixer.feature.data.net;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.feature.data.net.a */
/* loaded from: classes4.dex */
public interface InterfaceC5108a {

    /* renamed from: com.aliexpress.aer.core.mixer.feature.data.net.a$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.core.mixer.feature.data.net.a$a$a, reason: collision with other inner class name */
        public static final class C23552a extends a {

            /* renamed from: a */
            public final Exception f17860a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C23552a(Exception exception) {
                super(null);
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f17860a = exception;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23552a) && Intrinsics.areEqual(this.f17860a, ((C23552a) obj).f17860a);
            }

            public int hashCode() {
                return this.f17860a.hashCode();
            }

            public String toString() {
                return "RequestFailed(exception=" + this.f17860a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.core.mixer.feature.data.net.a$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final Map f17861a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Map features) {
                super(null);
                Intrinsics.checkNotNullParameter(features, "features");
                this.f17861a = features;
            }

            /* renamed from: a */
            public final Map m20926a() {
                return this.f17861a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f17861a, ((b) obj).f17861a);
            }

            public int hashCode() {
                return this.f17861a.hashCode();
            }

            public String toString() {
                return "Success(features=" + this.f17861a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo20921a(Continuation continuation);
}
