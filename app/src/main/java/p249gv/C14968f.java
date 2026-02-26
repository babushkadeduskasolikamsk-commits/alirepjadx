package p249gv;

import android.content.Context;
import java.io.File;
import p249gv.AbstractC14966d;

/* renamed from: gv.f */
/* loaded from: classes.dex */
public final class C14968f extends AbstractC14966d {

    /* renamed from: gv.f$a */
    public class a implements AbstractC14966d.a {

        /* renamed from: a */
        public final /* synthetic */ Context f44237a;

        /* renamed from: b */
        public final /* synthetic */ String f44238b;

        public a(Context context, String str) {
            this.f44237a = context;
            this.f44238b = str;
        }

        @Override // p249gv.AbstractC14966d.a
        /* renamed from: a */
        public File mo52365a() {
            File cacheDir = this.f44237a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f44238b != null ? new File(cacheDir, this.f44238b) : cacheDir;
        }
    }

    public C14968f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C14968f(Context context, long j11) {
        this(context, "image_manager_disk_cache", j11);
    }

    public C14968f(Context context, String str, long j11) {
        super(new a(context, str), j11);
    }
}
