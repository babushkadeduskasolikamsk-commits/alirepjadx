package p412m8;

import android.R;
import android.content.res.ColorStateList;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Field;
import java.util.Iterator;
import java.util.List;

/* renamed from: m8.b */
/* loaded from: classes4.dex */
public abstract class AbstractC19051b {

    /* renamed from: a */
    public static final int[] f55507a = new int[0];

    /* renamed from: a */
    public static ColorStateList m61085a(int i11, int i12) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, f55507a}, new int[]{i12, i11});
    }

    /* renamed from: b */
    public static Field m61086b(List list, int i11) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Field field = (Field) it.next();
            Integer num = field.index;
            if (num != null && num.intValue() == i11) {
                return field;
            }
        }
        return null;
    }
}
