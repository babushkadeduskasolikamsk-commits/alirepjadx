package p341js;

import com.taobao.android.job.core.task.Task;
import com.taobao.android.job.core.task.TaskFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: js.b */
/* loaded from: classes.dex */
public final class C17536b implements TaskFactory {
    @Override // com.taobao.android.job.core.task.TaskFactory
    public Task newRunner(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return new C17535a(task);
    }
}
