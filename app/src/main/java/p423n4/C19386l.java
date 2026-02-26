package p423n4;

import androidx.webkit.C2875a;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface;

/* renamed from: n4.l */
/* loaded from: classes3.dex */
public class C19386l implements WebViewStartUpConfigBoundaryInterface {

    /* renamed from: a */
    public final C2875a f56870a;

    public C19386l(C2875a c2875a) {
        this.f56870a = c2875a;
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface
    public Executor getBackgroundExecutor() {
        return this.f56870a.m13568a();
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface
    public boolean shouldRunUiThreadStartUpTasks() {
        return this.f56870a.m13569b();
    }
}
