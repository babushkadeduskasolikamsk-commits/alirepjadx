package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j */
/* loaded from: classes4.dex */
public interface InterfaceC4696j {

    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$a */
    public static final class a implements InterfaceC4696j {

        /* renamed from: a */
        public final List f16964a;

        public a(List list) {
            this.f16964a = list;
        }

        /* renamed from: a */
        public final List m19631a() {
            return this.f16964a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f16964a, ((a) obj).f16964a);
        }

        public int hashCode() {
            List list = this.f16964a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            return "CreateVerifyFlows(flows=" + this.f16964a + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b */
    public static final class b implements InterfaceC4696j {

        /* renamed from: a */
        public final String f16965a;

        public b(String str) {
            this.f16965a = str;
        }

        /* renamed from: a */
        public final String m19632a() {
            return this.f16965a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f16965a, ((b) obj).f16965a);
        }

        public int hashCode() {
            String str = this.f16965a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.f16965a + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$c */
    public static final class c implements InterfaceC4696j {

        /* renamed from: a */
        public static final c f16966a = new c();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 1382001421;
        }

        public String toString() {
            return "Progress";
        }
    }
}
