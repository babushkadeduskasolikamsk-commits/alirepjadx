package ph;

import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14852e;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ph.j */
/* loaded from: classes.dex */
public abstract class AbstractC20196j {
    /* renamed from: a */
    public static final Task.Delete m64676a(AbstractC14852e abstractC14852e, Object json) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        return new Task.Delete(json, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static final Task.Get m64677b(AbstractC14852e abstractC14852e) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        return new Task.Get(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    public static final Task.Get m64678c(AbstractC14852e abstractC14852e, Object json) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        return new Task.Get(new DataType.Json(json));
    }

    /* renamed from: d */
    public static final Task.Options m64679d(AbstractC14852e abstractC14852e) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        return Task.Options.INSTANCE;
    }

    /* renamed from: e */
    public static final Task.Patch m64680e(AbstractC14852e abstractC14852e, Object json) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        return new Task.Patch(json, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: f */
    public static final Task.Post m64681f(AbstractC14852e abstractC14852e, Object json) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        return new Task.Post(json, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: g */
    public static final Task.Put m64682g(AbstractC14852e abstractC14852e, Object json) {
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        return new Task.Put(json, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: h */
    public static final Task m64683h(AbstractC14852e abstractC14852e, String method, Object obj) {
        Task.Get getM64678c;
        Task.Put putM64682g;
        Task.Post postM64681f;
        Task.Patch patchM64680e;
        Task.Delete deleteM64676a;
        Intrinsics.checkNotNullParameter(abstractC14852e, "<this>");
        Intrinsics.checkNotNullParameter(method, "method");
        String upperCase = method.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -531492226:
                if (upperCase.equals("OPTIONS")) {
                    return m64679d(abstractC14852e);
                }
                break;
            case 70454:
                if (upperCase.equals("GET")) {
                    return (obj == null || (getM64678c = m64678c(abstractC14852e, obj)) == null) ? m64677b(abstractC14852e) : getM64678c;
                }
                break;
            case 79599:
                if (upperCase.equals("PUT")) {
                    if (obj == null || (putM64682g = m64682g(abstractC14852e, obj)) == null) {
                        throw new IllegalArgumentException("Body can't be null with PUT");
                    }
                    return putM64682g;
                }
                break;
            case 2461856:
                if (upperCase.equals("POST")) {
                    if (obj == null || (postM64681f = m64681f(abstractC14852e, obj)) == null) {
                        throw new IllegalArgumentException("Body can't be null with POST");
                    }
                    return postM64681f;
                }
                break;
            case 75900968:
                if (upperCase.equals("PATCH")) {
                    if (obj == null || (patchM64680e = m64680e(abstractC14852e, obj)) == null) {
                        throw new IllegalArgumentException("Body can't be null with PATCH");
                    }
                    return patchM64680e;
                }
                break;
            case 2012838315:
                if (upperCase.equals("DELETE")) {
                    if (obj != null && (deleteM64676a = m64676a(abstractC14852e, obj)) != null) {
                        return deleteM64676a;
                    }
                    new C20195i();
                    return new Task.Delete(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
                }
                break;
        }
        throw new IllegalArgumentException("There is no method like " + method);
    }
}
