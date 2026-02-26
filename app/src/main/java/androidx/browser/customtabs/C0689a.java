package androidx.browser.customtabs;

import android.os.Bundle;
import com.p125uc.webview.export.extension.UCExtension;

/* renamed from: androidx.browser.customtabs.a */
/* loaded from: classes3.dex */
public final class C0689a {

    /* renamed from: a */
    public final Integer f2547a;

    /* renamed from: b */
    public final Integer f2548b;

    /* renamed from: c */
    public final Integer f2549c;

    /* renamed from: d */
    public final Integer f2550d;

    /* renamed from: androidx.browser.customtabs.a$a */
    public static final class a {

        /* renamed from: a */
        public Integer f2551a;

        /* renamed from: b */
        public Integer f2552b;

        /* renamed from: c */
        public Integer f2553c;

        /* renamed from: d */
        public Integer f2554d;

        /* renamed from: a */
        public C0689a m2543a() {
            return new C0689a(this.f2551a, this.f2552b, this.f2553c, this.f2554d);
        }

        /* renamed from: b */
        public a m2544b(int i11) {
            this.f2553c = Integer.valueOf(i11 | UCExtension.EXTEND_INPUT_TYPE_MASK);
            return this;
        }

        /* renamed from: c */
        public a m2545c(int i11) {
            this.f2554d = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: d */
        public a m2546d(int i11) {
            this.f2552b = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: e */
        public a m2547e(int i11) {
            this.f2551a = Integer.valueOf(i11 | UCExtension.EXTEND_INPUT_TYPE_MASK);
            return this;
        }
    }

    public C0689a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f2547a = num;
        this.f2548b = num2;
        this.f2549c = num3;
        this.f2550d = num4;
    }

    /* renamed from: a */
    public Bundle m2542a() {
        Bundle bundle = new Bundle();
        Integer num = this.f2547a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f2548b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f2549c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f2550d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
