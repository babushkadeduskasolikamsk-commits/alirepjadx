package com.yandex.pay.internal.strategy.chrome.presentation;

import com.yandex.pay.YPayResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.b */
/* loaded from: classes4.dex */
public interface InterfaceC13764b {

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.b$a */
    public static final class a implements InterfaceC13764b {

        /* renamed from: a */
        public final YPayResult f41044a;

        public /* synthetic */ a(YPayResult yPayResult) {
            this.f41044a = yPayResult;
        }

        /* renamed from: a */
        public static final /* synthetic */ a m48968a(YPayResult yPayResult) {
            return new a(yPayResult);
        }

        /* renamed from: b */
        public static YPayResult m48969b(YPayResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return result;
        }

        /* renamed from: c */
        public static boolean m48970c(YPayResult yPayResult, Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(yPayResult, ((a) obj).m48973f());
        }

        /* renamed from: d */
        public static int m48971d(YPayResult yPayResult) {
            return yPayResult.hashCode();
        }

        /* renamed from: e */
        public static String m48972e(YPayResult yPayResult) {
            return "ReturnResult(result=" + yPayResult + ")";
        }

        public boolean equals(Object obj) {
            return m48970c(this.f41044a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ YPayResult m48973f() {
            return this.f41044a;
        }

        public int hashCode() {
            return m48971d(this.f41044a);
        }

        public String toString() {
            return m48972e(this.f41044a);
        }
    }

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.b$b */
    public static final class b implements InterfaceC13764b {

        /* renamed from: a */
        public static final b f41045a = new b();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 822983399;
        }

        public String toString() {
            return "WaitPaymentResult";
        }
    }

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.b$c */
    public static final class c implements InterfaceC13764b {

        /* renamed from: a */
        public static final c f41046a = new c();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 642356937;
        }

        public String toString() {
            return "WaitRedirectApp";
        }
    }

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.b$d */
    public static final class d implements InterfaceC13764b {

        /* renamed from: a */
        public static final d f41047a = new d();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return -949109901;
        }

        public String toString() {
            return "WaitRedirectId";
        }
    }
}
