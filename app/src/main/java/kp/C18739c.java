package kp;

import android.app.Application;
import com.taobao.android.launcher.biz.task.TaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p502q.C20314a;
import p755xr.AbstractC23034a;

/* renamed from: kp.c */
/* loaded from: classes.dex */
public final class C18739c extends TaggedTask {

    /* renamed from: a */
    public static final a f54315a = new a(null);

    /* renamed from: kp.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C18739c() {
        super(C20314a.MONITOR_POINT_MULTI_PROCESS);
        shouldRunImmediately(true);
    }

    @Override // com.taobao.android.launcher.biz.task.TaggedRunnable
    public void run(Application application, HashMap map) {
        AbstractC23034a.m72956a(application);
    }
}
