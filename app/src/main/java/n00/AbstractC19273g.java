package n00;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: n00.g */
/* loaded from: classes.dex */
public abstract class AbstractC19273g {
    /* renamed from: a */
    public static List m61915a(Object obj) {
        return Collections.singletonList(obj);
    }

    /* renamed from: b */
    public static List m61916b(Object... objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? Collections.unmodifiableList(Arrays.asList(objArr)) : Collections.singletonList(objArr[0]) : Collections.EMPTY_LIST;
    }
}
