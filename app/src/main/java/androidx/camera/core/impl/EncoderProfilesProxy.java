package androidx.camera.core.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public interface EncoderProfilesProxy {

    public static abstract class AudioProfileProxy {

        @Retention(RetentionPolicy.SOURCE)
        public @interface AudioEncoder {
        }

        /* renamed from: a */
        public static AudioProfileProxy m3925a(int i11, String str, int i12, int i13, int i14, int i15) {
            return new C1023e(i11, str, i12, i13, i14, i15);
        }

        /* renamed from: b */
        public abstract int mo3926b();

        /* renamed from: c */
        public abstract int mo3927c();

        /* renamed from: d */
        public abstract int mo3928d();

        /* renamed from: e */
        public abstract String mo3929e();

        /* renamed from: f */
        public abstract int mo3930f();

        /* renamed from: g */
        public abstract int mo3931g();
    }

    public static abstract class VideoProfileProxy {

        @Retention(RetentionPolicy.SOURCE)
        public @interface VideoEncoder {
        }

        /* renamed from: a */
        public static VideoProfileProxy m3932a(int i11, String str, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
            return new C1031g(i11, str, i12, i13, i14, i15, i16, i17, i18, i19);
        }

        /* renamed from: b */
        public abstract int mo3933b();

        /* renamed from: c */
        public abstract int mo3934c();

        /* renamed from: d */
        public abstract int mo3935d();

        /* renamed from: e */
        public abstract int mo3936e();

        /* renamed from: f */
        public abstract int mo3937f();

        /* renamed from: g */
        public abstract int mo3938g();

        /* renamed from: h */
        public abstract int mo3939h();

        /* renamed from: i */
        public abstract String mo3940i();

        /* renamed from: j */
        public abstract int mo3941j();

        /* renamed from: k */
        public abstract int mo3942k();
    }

    /* renamed from: androidx.camera.core.impl.EncoderProfilesProxy$a */
    public static abstract class AbstractC0995a implements EncoderProfilesProxy {
        /* renamed from: e */
        public static AbstractC0995a m3943e(int i11, int i12, List list, List list2) {
            return new C1027f(i11, i12, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(list2)));
        }
    }

    /* renamed from: a */
    int mo3921a();

    /* renamed from: b */
    List mo3922b();

    /* renamed from: c */
    int mo3923c();

    /* renamed from: d */
    List mo3924d();
}
