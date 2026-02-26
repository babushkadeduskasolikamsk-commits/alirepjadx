package p183ea;

import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: ea.d */
/* loaded from: classes4.dex */
public abstract class AbstractC14200d {

    /* renamed from: a */
    public static final NavigableMap f41975a;

    static {
        TreeMap treeMap = new TreeMap();
        f41975a = treeMap;
        treeMap.put(1000L, "k");
        treeMap.put(1000000L, "M");
        treeMap.put(1000000000L, "G");
        treeMap.put(1000000000000L, "T");
        treeMap.put(1000000000000000L, "P");
        treeMap.put(1000000000000000000L, "E");
    }

    /* renamed from: a */
    public static String m50230a(int i11, boolean z11) {
        if (i11 >= 0) {
            return i11 < 100 ? Long.toString(i11) : "99+";
        }
        return "-" + m50230a(-i11, z11);
    }
}
