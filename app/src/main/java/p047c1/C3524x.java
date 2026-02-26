package p047c1;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.core.impl.utils.C1097d;
import java.util.ArrayList;
import java.util.Comparator;
import p029b1.AbstractC3237d;

/* renamed from: c1.x */
/* loaded from: classes3.dex */
public class C3524x {

    /* renamed from: b */
    public static final Size f12200b = new Size(320, 240);

    /* renamed from: c */
    public static final Comparator f12201c = new C1097d();

    /* renamed from: a */
    public final RepeatingStreamConstraintForVideoRecordingQuirk f12202a = (RepeatingStreamConstraintForVideoRecordingQuirk) AbstractC3237d.m14898b(RepeatingStreamConstraintForVideoRecordingQuirk.class);

    /* renamed from: a */
    public Size[] m15503a(Size[] sizeArr) {
        if (this.f12202a == null || !RepeatingStreamConstraintForVideoRecordingQuirk.m2965d()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f12201c.compare(size, f12200b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
