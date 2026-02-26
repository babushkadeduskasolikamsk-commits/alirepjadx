package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.r */
/* loaded from: classes4.dex */
public abstract class AbstractC6948r {

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.r$a */
    public static final class a extends AbstractC6948r {

        /* renamed from: a */
        public final String f21931a;

        public a(String str) {
            super(null);
            this.f21931a = str;
        }

        /* renamed from: a */
        public final String m26519a() {
            return this.f21931a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f21931a, ((a) obj).f21931a);
        }

        public int hashCode() {
            String str = this.f21931a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "FromServer(message=" + this.f21931a + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.r$b */
    public static final class b extends AbstractC6948r {

        /* renamed from: a */
        public static final b f21932a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1772038836;
        }

        public String toString() {
            return "InvalidEmail";
        }
    }

    public /* synthetic */ AbstractC6948r(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC6948r() {
    }
}
