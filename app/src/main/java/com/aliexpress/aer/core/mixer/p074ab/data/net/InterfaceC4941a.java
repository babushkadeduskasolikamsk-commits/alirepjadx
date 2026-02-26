package com.aliexpress.aer.core.mixer.p074ab.data.net;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.ab.data.net.a */
/* loaded from: classes.dex */
public interface InterfaceC4941a {

    /* renamed from: com.aliexpress.aer.core.mixer.ab.data.net.a$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.core.mixer.ab.data.net.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C23549a extends a {

            /* renamed from: a */
            public final Exception f17504a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C23549a(Exception exception) {
                super(null);
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f17504a = exception;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23549a) && Intrinsics.areEqual(this.f17504a, ((C23549a) obj).f17504a);
            }

            public int hashCode() {
                return this.f17504a.hashCode();
            }

            public String toString() {
                return "RequestFailed(exception=" + this.f17504a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.core.mixer.ab.data.net.a$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final List f17505a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List abs) {
                super(null);
                Intrinsics.checkNotNullParameter(abs, "abs");
                this.f17505a = abs;
            }

            /* renamed from: a */
            public final List m20466a() {
                return this.f17505a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f17505a, ((b) obj).f17505a);
            }

            public int hashCode() {
                return this.f17505a.hashCode();
            }

            public String toString() {
                return "Success(abs=" + this.f17505a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo20456a(Continuation continuation);
}
