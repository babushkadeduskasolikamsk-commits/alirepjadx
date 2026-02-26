package mz;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* renamed from: mz.a */
/* loaded from: classes.dex */
public abstract class AbstractC19259a {

    /* renamed from: a */
    public static SparseArray f56411a = new SparseArray();

    /* renamed from: b */
    public static HashMap f56412b;

    static {
        HashMap map = new HashMap();
        f56412b = map;
        map.put(Priority.DEFAULT, 0);
        f56412b.put(Priority.VERY_LOW, 1);
        f56412b.put(Priority.HIGHEST, 2);
        for (Priority priority : f56412b.keySet()) {
            f56411a.append(((Integer) f56412b.get(priority)).intValue(), priority);
        }
    }

    /* renamed from: a */
    public static int m61811a(Priority priority) {
        Integer num = (Integer) f56412b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    /* renamed from: b */
    public static Priority m61812b(int i11) {
        Priority priority = (Priority) f56411a.get(i11);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i11);
    }
}
