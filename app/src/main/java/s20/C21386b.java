package s20;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.play.core.splitinstall.internal.AbstractC11181h0;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: s20.b */
/* loaded from: classes.dex */
public final class C21386b {

    /* renamed from: a */
    public final C21390f f63351a;

    public C21386b(C21390f c21390f) {
        this.f63351a = c21390f;
    }

    /* renamed from: c */
    public static final int m68678c(AssetManager assetManager, File file) {
        return ((Integer) AbstractC11181h0.m40473d(assetManager, "addAssetPath", Integer.class, String.class, file.getPath())).intValue();
    }

    /* renamed from: a */
    public final synchronized void m68679a(Context context, Set set) {
        AssetManager assets = context.getAssets();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            m68678c(assets, (File) it.next());
        }
    }

    /* renamed from: b */
    public final synchronized boolean m68680b(Context context, Set set) {
        StrictMode.ThreadPolicy threadPolicy;
        try {
            threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.allowThreadDiskReads();
                StrictMode.allowThreadDiskWrites();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            threadPolicy = null;
        }
        try {
            try {
                HashSet hashSet = new HashSet();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    hashSet.add(this.f63351a.m68696g((String) it.next()));
                }
                m68679a(context, hashSet);
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            } catch (Throwable th2) {
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th2;
            }
        } catch (Exception e11) {
            Log.e("SplitCompat", "Error installing additional splits", e11);
            if (threadPolicy == null) {
                return false;
            }
            StrictMode.setThreadPolicy(threadPolicy);
            return false;
        }
        return true;
    }
}
