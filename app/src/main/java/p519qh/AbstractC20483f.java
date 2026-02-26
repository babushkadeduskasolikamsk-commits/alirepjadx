package p519qh;

import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import p555rh.C20821e;

/* renamed from: qh.f */
/* loaded from: classes.dex */
public abstract class AbstractC20483f {
    /* renamed from: a */
    public static final AbstractC19771z m65487a(C20821e context_receiver_0, Task task) {
        Intrinsics.checkNotNullParameter(task, "<this>");
        Intrinsics.checkNotNullParameter(context_receiver_0, "$context_receiver_0");
        DataType data = task.getData();
        if (data instanceof DataType.Plain) {
            return context_receiver_0.m66677e((DataType.Plain) task.getData());
        }
        if (data instanceof DataType.Json) {
            return context_receiver_0.m66676d((DataType.Json) task.getData());
        }
        if (data instanceof DataType.Form) {
            return context_receiver_0.m66673a((DataType.Form) task.getData());
        }
        if (data instanceof DataType.MultipartForm) {
            return context_receiver_0.m66674b((DataType.MultipartForm) task.getData());
        }
        if (data instanceof DataType.File) {
            return context_receiver_0.m66675c((DataType.File) task.getData());
        }
        if (data instanceof DataType.RequestBody) {
            return ((DataType.RequestBody) task.getData()).getRequestBody();
        }
        if (Intrinsics.areEqual(data, DataType.EmptyBody.INSTANCE)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
