package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.s */
/* loaded from: classes4.dex */
public abstract class AbstractC6949s {

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.s$a */
    public static final class a extends AbstractC6949s {

        /* renamed from: a */
        public final String f21933a;

        public a(String str) {
            super(null);
            this.f21933a = str;
        }

        /* renamed from: a */
        public final String m26520a() {
            return this.f21933a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f21933a, ((a) obj).f21933a);
        }

        public int hashCode() {
            String str = this.f21933a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "FromServer(message=" + this.f21933a + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.s$b */
    public static final class b extends AbstractC6949s {

        /* renamed from: a */
        public static final b f21934a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1848245981;
        }

        public String toString() {
            return "SomethingWentWrong";
        }
    }

    public /* synthetic */ AbstractC6949s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC6949s() {
    }
}
