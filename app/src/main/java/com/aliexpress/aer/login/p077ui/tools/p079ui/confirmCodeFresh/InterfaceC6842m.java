package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m */
/* loaded from: classes4.dex */
public interface InterfaceC6842m {

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m$a */
    public static final class a implements InterfaceC6842m {

        /* renamed from: a */
        public static final a f21720a = new a();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -2136156991;
        }

        public String toString() {
            return "ClearCodeFields";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m$b */
    public interface b extends InterfaceC6842m {

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m$b$a */
        public static final class a implements b {

            /* renamed from: a */
            public final String f21721a;

            public a(String str) {
                this.f21721a = str;
            }

            /* renamed from: a */
            public String m26223a() {
                return this.f21721a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21721a, ((a) obj).f21721a);
            }

            public int hashCode() {
                String str = this.f21721a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Input(message=" + this.f21721a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m$b$b, reason: collision with other inner class name */
        public static final class C23655b implements b {

            /* renamed from: a */
            public final String f21722a;

            public C23655b(String str) {
                this.f21722a = str;
            }

            /* renamed from: a */
            public String m26224a() {
                return this.f21722a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23655b) && Intrinsics.areEqual(this.f21722a, ((C23655b) obj).f21722a);
            }

            public int hashCode() {
                String str = this.f21722a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Toast(message=" + this.f21722a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m$c */
    public static final class c implements InterfaceC6842m {

        /* renamed from: a */
        public static final c f21723a = new c();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -184960417;
        }

        public String toString() {
            return "Progress";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m$d */
    public static final class d implements InterfaceC6842m {

        /* renamed from: a */
        public static final d f21724a = new d();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return 904688043;
        }

        public String toString() {
            return "ResetError";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m$e */
    public static final class e implements InterfaceC6842m {

        /* renamed from: a */
        public final String f21725a;

        /* renamed from: b */
        public final int f21726b;

        /* renamed from: c */
        public final VerificationChannel f21727c;

        /* renamed from: d */
        public final List f21728d;

        /* renamed from: e */
        public final long f21729e;

        public e(String credential, int i11, VerificationChannel currentVerificationChannel, List resendCodeChannels, long j11) {
            Intrinsics.checkNotNullParameter(credential, "credential");
            Intrinsics.checkNotNullParameter(currentVerificationChannel, "currentVerificationChannel");
            Intrinsics.checkNotNullParameter(resendCodeChannels, "resendCodeChannels");
            this.f21725a = credential;
            this.f21726b = i11;
            this.f21727c = currentVerificationChannel;
            this.f21728d = resendCodeChannels;
            this.f21729e = j11;
        }

        /* renamed from: a */
        public final int m26225a() {
            return this.f21726b;
        }

        /* renamed from: b */
        public final VerificationChannel m26226b() {
            return this.f21727c;
        }

        /* renamed from: c */
        public final List m26227c() {
            return this.f21728d;
        }

        /* renamed from: d */
        public final long m26228d() {
            return this.f21729e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f21725a, eVar.f21725a) && this.f21726b == eVar.f21726b && this.f21727c == eVar.f21727c && Intrinsics.areEqual(this.f21728d, eVar.f21728d) && this.f21729e == eVar.f21729e;
        }

        public int hashCode() {
            return (((((((this.f21725a.hashCode() * 31) + this.f21726b) * 31) + this.f21727c.hashCode()) * 31) + this.f21728d.hashCode()) * 31) + AbstractC0051k.m126a(this.f21729e);
        }

        public String toString() {
            return "Success(credential=" + this.f21725a + ", codeLength=" + this.f21726b + ", currentVerificationChannel=" + this.f21727c + ", resendCodeChannels=" + this.f21728d + ", resendCodeDelayInMillis=" + this.f21729e + ")";
        }
    }
}
