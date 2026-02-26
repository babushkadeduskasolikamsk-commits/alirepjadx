package com.aliexpress.aer.core.analytics.aer;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p364kf.C17759a;

/* renamed from: com.aliexpress.aer.core.analytics.aer.g */
/* loaded from: classes.dex */
public abstract class AbstractC4733g {

    /* renamed from: a */
    public final String f17056a;

    /* renamed from: com.aliexpress.aer.core.analytics.aer.g$a */
    public static final class a extends AbstractC4733g {

        /* renamed from: b */
        public static final a f17057b = new a();

        public a() {
            super("aer", null);
        }

        @Override // com.aliexpress.aer.core.analytics.aer.AbstractC4733g
        /* renamed from: b */
        public boolean mo19776b() {
            return C17759a.m57866u();
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -186805294;
        }

        public String toString() {
            return "AER";
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.g$b */
    public static final class b extends AbstractC4733g {

        /* renamed from: b */
        public static final b f17058b = new b();

        public b() {
            super("monetization", null);
        }

        @Override // com.aliexpress.aer.core.analytics.aer.AbstractC4733g
        /* renamed from: b */
        public boolean mo19776b() {
            return C17759a.m57871x();
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -547453787;
        }

        public String toString() {
            return "MONETIZATION";
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.g$c */
    /* loaded from: classes4.dex */
    public static final class c extends AbstractC4733g {

        /* renamed from: b */
        public static final c f17059b = new c();

        public c() {
            super("temporary", null);
        }

        @Override // com.aliexpress.aer.core.analytics.aer.AbstractC4733g
        /* renamed from: b */
        public boolean mo19776b() {
            return true;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 966277717;
        }

        public String toString() {
            return "TEMPORARY";
        }
    }

    public /* synthetic */ AbstractC4733g(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* renamed from: a */
    public final String m19775a() {
        return this.f17056a;
    }

    /* renamed from: b */
    public abstract boolean mo19776b();

    public AbstractC4733g(String str) {
        this.f17056a = str;
    }
}
