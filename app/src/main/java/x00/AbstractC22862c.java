package x00;

import com.google.android.gms.common.Feature;

/* renamed from: x00.c */
/* loaded from: classes5.dex */
public abstract class AbstractC22862c {

    /* renamed from: a */
    public static final Feature f67781a;

    /* renamed from: b */
    public static final Feature f67782b;

    /* renamed from: c */
    public static final Feature f67783c;

    /* renamed from: d */
    public static final Feature f67784d;

    /* renamed from: e */
    public static final Feature[] f67785e;

    static {
        Feature feature = new Feature("sms_code_autofill", 2L);
        f67781a = feature;
        Feature feature2 = new Feature("sms_code_browser", 2L);
        f67782b = feature2;
        Feature feature3 = new Feature("sms_retrieve", 1L);
        f67783c = feature3;
        Feature feature4 = new Feature("user_consent", 3L);
        f67784d = feature4;
        f67785e = new Feature[]{feature, feature2, feature3, feature4};
    }
}
