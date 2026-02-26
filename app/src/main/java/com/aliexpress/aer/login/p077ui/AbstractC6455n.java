package com.aliexpress.aer.login.p077ui;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.n */
/* loaded from: classes4.dex */
public abstract class AbstractC6455n {

    /* renamed from: a */
    public final String f21073a;

    /* renamed from: com.aliexpress.aer.login.ui.n$a */
    public static final class a extends AbstractC6455n {

        /* renamed from: b */
        public static final a f21074b = new a();

        public a() {
            super("email_flow", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -1976900545;
        }

        public String toString() {
            return "Email";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.n$b */
    public static final class b extends AbstractC6455n {

        /* renamed from: b */
        public static final b f21075b = new b();

        public b() {
            super("phone_flow", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1966877167;
        }

        public String toString() {
            return "Phone";
        }
    }

    public /* synthetic */ AbstractC6455n(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* renamed from: a */
    public final String m25207a() {
        return this.f21073a;
    }

    public AbstractC6455n(String str) {
        this.f21073a = str;
    }
}
