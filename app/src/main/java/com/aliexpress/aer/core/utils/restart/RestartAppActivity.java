package com.aliexpress.aer.core.utils.restart;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/utils/restart/RestartAppActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", IpcMessageConstants.EXTRA_PID, "Landroid/content/Intent;", "launcherIntent", "h2", "(ILandroid/content/Intent;)V", "D", "a", "core-utils_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class RestartAppActivity extends CoreActivity {

    /* renamed from: D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.core.utils.restart.RestartAppActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m21571a(Context context) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                return launchIntentForPackage.addFlags(268533760);
            }
            return null;
        }

        /* renamed from: b */
        public final void m21572b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) RestartAppActivity.class);
            intent.putExtra("LauncherIntent", RestartAppActivity.INSTANCE.m21571a(context));
            intent.putExtra("PIDToRestart", Process.myPid());
            intent.addFlags(268500992);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public RestartAppActivity() {
        super(0, 1, null);
    }

    /* renamed from: h2 */
    public final void m21570h2(int pid, Intent launcherIntent) {
        Process.killProcess(pid);
        if (launcherIntent != null) {
            startActivity(launcherIntent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = (Intent) getIntent().getParcelableExtra("LauncherIntent");
        int intExtra = getIntent().getIntExtra("PIDToRestart", Integer.MIN_VALUE);
        if (intExtra != Integer.MIN_VALUE) {
            m21570h2(intExtra, intent);
        }
        Runtime.getRuntime().exit(0);
    }
}
