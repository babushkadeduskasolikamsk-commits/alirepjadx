package androidx.camera.video;

import android.util.Range;
import androidx.annotation.RestrictTo;
import androidx.camera.video.C1238a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class AudioSpec {

    /* renamed from: a */
    public static final Range f4195a = new Range(0, Integer.MAX_VALUE);

    /* renamed from: b */
    public static final Range f4196b = new Range(0, Integer.MAX_VALUE);

    /* renamed from: c */
    public static final AudioSpec f4197c = m4815a().mo4823c(0).mo4821a();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ChannelCount {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Source {
    }

    /* renamed from: androidx.camera.video.AudioSpec$a */
    public static abstract class AbstractC1228a {
        /* renamed from: a */
        public abstract AudioSpec mo4821a();

        /* renamed from: b */
        public abstract AbstractC1228a mo4822b(Range range);

        /* renamed from: c */
        public abstract AbstractC1228a mo4823c(int i11);

        /* renamed from: d */
        public abstract AbstractC1228a mo4824d(Range range);

        /* renamed from: e */
        public abstract AbstractC1228a mo4825e(int i11);
    }

    /* renamed from: a */
    public static AbstractC1228a m4815a() {
        return new C1238a.b().m4950f(-1).mo4825e(-1).mo4823c(-1).mo4822b(f4195a).mo4824d(f4196b);
    }

    /* renamed from: b */
    public abstract Range mo4816b();

    /* renamed from: c */
    public abstract int mo4817c();

    /* renamed from: d */
    public abstract Range mo4818d();

    /* renamed from: e */
    public abstract int mo4819e();

    /* renamed from: f */
    public abstract int mo4820f();
}
