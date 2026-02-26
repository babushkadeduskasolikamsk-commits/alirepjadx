package p341js;

import com.taobao.android.job.core.task.DelegateTask;
import com.taobao.android.job.core.task.Task;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p315j$.util.Objects;

/* renamed from: js.a */
/* loaded from: classes.dex */
public final class C17535a extends DelegateTask {

    /* renamed from: a */
    public static final a f50661a = new a(null);

    /* renamed from: js.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17535a(Task task) {
        super(task);
        Intrinsics.checkNotNullParameter(task, "task");
    }

    @Override // com.taobao.android.job.core.task.Task
    public Void execute() {
        Objects.toString(getId());
        return (Void) getTargetTask().execute();
    }
}
