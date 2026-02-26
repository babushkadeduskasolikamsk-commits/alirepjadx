package com.aliexpress.aer.reviews.delivery.presentation.viewmodel;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e */
/* loaded from: classes4.dex */
public interface InterfaceC7194e {

    /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e$a */
    public static final class a implements InterfaceC7194e {

        /* renamed from: a */
        public final String f22619a;

        /* renamed from: b */
        public final String f22620b;

        /* renamed from: c */
        public final String f22621c;

        /* renamed from: d */
        public final String f22622d;

        public a(String title, String subtitle, String closeAnywayButton, String abortButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(closeAnywayButton, "closeAnywayButton");
            Intrinsics.checkNotNullParameter(abortButton, "abortButton");
            this.f22619a = title;
            this.f22620b = subtitle;
            this.f22621c = closeAnywayButton;
            this.f22622d = abortButton;
        }

        /* renamed from: a */
        public final String m27431a() {
            return this.f22622d;
        }

        /* renamed from: b */
        public final String m27432b() {
            return this.f22621c;
        }

        /* renamed from: c */
        public final String m27433c() {
            return this.f22620b;
        }

        /* renamed from: d */
        public final String m27434d() {
            return this.f22619a;
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e$b */
    public static final class b implements InterfaceC7194e {

        /* renamed from: a */
        public static final b f22623a = new b();
    }

    /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e$d */
    public static final class d implements InterfaceC7194e {

        /* renamed from: a */
        public static final d f22633a = new d();
    }

    /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e$e */
    public static final class e implements InterfaceC7194e {

        /* renamed from: a */
        public static final e f22634a = new e();
    }

    /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e$c */
    public interface c extends InterfaceC7194e {

        /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e$c$a */
        public static final class a implements c {

            /* renamed from: a */
            public final String f22624a;

            public a(String str) {
                this.f22624a = str;
            }

            /* renamed from: a */
            public final String m27435a() {
                return this.f22624a;
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e$c$b */
        public static final class b implements c {

            /* renamed from: a */
            public static final b f22625a = new b();
        }

        /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.e$c$c, reason: collision with other inner class name */
        public static final class C23663c implements c {

            /* renamed from: a */
            public final long f22626a;

            /* renamed from: b */
            public final String f22627b;

            /* renamed from: c */
            public final float f22628c;

            /* renamed from: d */
            public final String f22629d;

            /* renamed from: e */
            public final Integer f22630e;

            /* renamed from: f */
            public final Integer f22631f;

            /* renamed from: g */
            public final Integer f22632g;

            public C23663c(long j11, String message, float f11, String str, Integer num, Integer num2, Integer num3) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.f22626a = j11;
                this.f22627b = message;
                this.f22628c = f11;
                this.f22629d = str;
                this.f22630e = num;
                this.f22631f = num2;
                this.f22632g = num3;
            }

            /* renamed from: a */
            public final String m27436a() {
                return this.f22627b;
            }

            public /* synthetic */ C23663c(long j11, String str, float f11, String str2, Integer num, Integer num2, Integer num3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(j11, str, f11, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : num2, (i11 & 64) != 0 ? null : num3);
            }
        }
    }
}
