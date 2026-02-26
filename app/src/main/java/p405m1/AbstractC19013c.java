package p405m1;

import android.util.Size;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: m1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC19013c {

    /* renamed from: a */
    public static final Size f55383a = new Size(0, 0);

    /* renamed from: b */
    public static final Size f55384b = new Size(320, 240);

    /* renamed from: c */
    public static final Size f55385c = new Size(640, 480);

    /* renamed from: d */
    public static final Size f55386d = new Size(720, 480);

    /* renamed from: e */
    public static final Size f55387e = new Size(1280, 720);

    /* renamed from: f */
    public static final Size f55388f = new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080);

    /* renamed from: g */
    public static final Size f55389g = new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1440);

    /* renamed from: a */
    public static Object m60977a(Size size, TreeMap treeMap) {
        Map.Entry entryCeilingEntry = treeMap.ceilingEntry(size);
        if (entryCeilingEntry != null) {
            return entryCeilingEntry.getValue();
        }
        Map.Entry entryFloorEntry = treeMap.floorEntry(size);
        if (entryFloorEntry != null) {
            return entryFloorEntry.getValue();
        }
        return null;
    }

    /* renamed from: b */
    public static int m60978b(int i11, int i12) {
        return i11 * i12;
    }

    /* renamed from: c */
    public static int m60979c(Size size) {
        return m60978b(size.getWidth(), size.getHeight());
    }

    /* renamed from: d */
    public static boolean m60980d(Size size, Size size2) {
        return m60979c(size) < m60979c(size2);
    }
}
