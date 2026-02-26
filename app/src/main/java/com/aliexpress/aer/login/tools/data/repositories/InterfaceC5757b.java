package com.aliexpress.aer.login.tools.data.repositories;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.b */
/* loaded from: classes4.dex */
public interface InterfaceC5757b {

    /* renamed from: com.aliexpress.aer.login.tools.data.repositories.b$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.b$a$a, reason: collision with other inner class name */
        public static final class C23631a extends a {

            /* renamed from: a */
            public static final C23631a f19781a = new C23631a();

            public C23631a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23631a);
            }

            public int hashCode() {
                return 2087149237;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.b$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final List f19782a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19782a = data;
            }

            /* renamed from: a */
            public final List m23238a() {
                return this.f19782a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19782a, ((b) obj).f19782a);
            }

            public int hashCode() {
                return this.f19782a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f19782a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo23222a(Continuation continuation);
}
