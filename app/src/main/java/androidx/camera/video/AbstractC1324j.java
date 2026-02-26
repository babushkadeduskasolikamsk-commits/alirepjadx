package androidx.camera.video;

import android.util.Size;
import com.p125uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: androidx.camera.video.j */
/* loaded from: classes3.dex */
public abstract class AbstractC1324j {

    /* renamed from: a */
    public static final AbstractC1324j f4539a;

    /* renamed from: b */
    public static final AbstractC1324j f4540b;

    /* renamed from: c */
    public static final AbstractC1324j f4541c;

    /* renamed from: d */
    public static final AbstractC1324j f4542d;

    /* renamed from: e */
    public static final AbstractC1324j f4543e;

    /* renamed from: f */
    public static final AbstractC1324j f4544f;

    /* renamed from: g */
    public static final AbstractC1324j f4545g;

    /* renamed from: h */
    public static final Set f4546h;

    /* renamed from: i */
    public static final List f4547i;

    /* renamed from: androidx.camera.video.j$b */
    public static abstract class b extends AbstractC1324j {
        public b() {
            super();
        }

        /* renamed from: f */
        public static b m5192f(int i11, String str, List list) {
            return new C1246e(i11, str, list);
        }

        /* renamed from: c */
        public abstract String mo4963c();

        /* renamed from: d */
        public abstract List mo4964d();

        /* renamed from: e */
        public abstract int mo4965e();
    }

    static {
        b bVarM5192f = b.m5192f(4, "SD", Collections.unmodifiableList(Arrays.asList(new Size(720, 480), new Size(640, 480))));
        f4539a = bVarM5192f;
        b bVarM5192f2 = b.m5192f(5, "HD", Collections.singletonList(new Size(1280, 720)));
        f4540b = bVarM5192f2;
        b bVarM5192f3 = b.m5192f(6, "FHD", Collections.singletonList(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080)));
        f4541c = bVarM5192f3;
        b bVarM5192f4 = b.m5192f(8, "UHD", Collections.singletonList(new Size(3840, 2160)));
        f4542d = bVarM5192f4;
        List list = Collections.EMPTY_LIST;
        b bVarM5192f5 = b.m5192f(0, "LOWEST", list);
        f4543e = bVarM5192f5;
        b bVarM5192f6 = b.m5192f(1, "HIGHEST", list);
        f4544f = bVarM5192f6;
        f4545g = b.m5192f(-1, "NONE", list);
        f4546h = new HashSet(Arrays.asList(bVarM5192f5, bVarM5192f6, bVarM5192f, bVarM5192f2, bVarM5192f3, bVarM5192f4));
        f4547i = Arrays.asList(bVarM5192f4, bVarM5192f3, bVarM5192f2, bVarM5192f);
    }

    /* renamed from: a */
    public static boolean m5190a(AbstractC1324j abstractC1324j) {
        return f4546h.contains(abstractC1324j);
    }

    /* renamed from: b */
    public static List m5191b() {
        return new ArrayList(f4547i);
    }

    public AbstractC1324j() {
    }
}
