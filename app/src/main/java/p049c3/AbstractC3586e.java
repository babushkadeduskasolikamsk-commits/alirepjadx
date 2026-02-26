package p049c3;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.core.util.AbstractC1609d;
import androidx.core.util.AbstractC1614i;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;

/* renamed from: c3.e */
/* loaded from: classes3.dex */
public abstract class AbstractC3586e {

    /* renamed from: c3.e$a */
    public class a extends InputConnectionWrapper {

        /* renamed from: a */
        public final /* synthetic */ c f12337a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InputConnection inputConnection, boolean z11, c cVar) {
            super(inputConnection, z11);
            this.f12337a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i11, Bundle bundle) {
            if (this.f12337a.mo15640a(C3587f.m15646f(inputContentInfo), i11, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i11, bundle);
        }
    }

    /* renamed from: c3.e$b */
    public class b extends InputConnectionWrapper {

        /* renamed from: a */
        public final /* synthetic */ c f12338a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InputConnection inputConnection, boolean z11, c cVar) {
            super(inputConnection, z11);
            this.f12338a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (AbstractC3586e.m15645e(str, bundle, this.f12338a)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    /* renamed from: c3.e$c */
    public interface c {
        /* renamed from: a */
        boolean mo15640a(C3587f c3587f, int i11, Bundle bundle);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m15641a(View view, C3587f c3587f, int i11, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i11 & 1) != 0) {
            try {
                c3587f.m15650d();
                Parcelable parcelable = (Parcelable) c3587f.m15651e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        return ViewCompat.m7282o0(view, new ContentInfoCompat.C1617a(new ClipData(c3587f.m15648b(), new ClipData.Item(c3587f.m15647a())), 2).m7189d(c3587f.m15649c()).m7187b(bundle).m7186a()) == null;
    }

    /* renamed from: b */
    public static c m15642b(final View view) {
        AbstractC1614i.m7168g(view);
        return new c() { // from class: c3.d
            @Override // p049c3.AbstractC3586e.c
            /* renamed from: a */
            public final boolean mo15640a(C3587f c3587f, int i11, Bundle bundle) {
                return AbstractC3586e.m15641a(view, c3587f, i11, bundle);
            }
        };
    }

    /* renamed from: c */
    public static InputConnection m15643c(View view, InputConnection inputConnection, EditorInfo editorInfo) {
        return m15644d(inputConnection, editorInfo, m15642b(view));
    }

    /* renamed from: d */
    public static InputConnection m15644d(InputConnection inputConnection, EditorInfo editorInfo, c cVar) {
        AbstractC1609d.m7154d(inputConnection, "inputConnection must be non-null");
        AbstractC1609d.m7154d(editorInfo, "editorInfo must be non-null");
        AbstractC1609d.m7154d(cVar, "onCommitContentListener must be non-null");
        return Build.VERSION.SDK_INT >= 25 ? new a(inputConnection, false, cVar) : AbstractC3584c.m15631a(editorInfo).length == 0 ? inputConnection : new b(inputConnection, false, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: e */
    public static boolean m15645e(String str, Bundle bundle, c cVar) throws Throwable {
        boolean z11;
        ResultReceiver resultReceiver;
        ResultReceiver resultReceiver2;
        ?? Mo15640a = 0;
        Mo15640a = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
            z11 = false;
        } else {
            if (!TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                return false;
            }
            z11 = true;
        }
        try {
            resultReceiver2 = (ResultReceiver) bundle.getParcelable(z11 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
        } catch (Throwable th2) {
            th = th2;
            resultReceiver = null;
        }
        try {
            Uri uri = (Uri) bundle.getParcelable(z11 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
            ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z11 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
            Uri uri2 = (Uri) bundle.getParcelable(z11 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
            int i11 = bundle.getInt(z11 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
            Bundle bundle2 = (Bundle) bundle.getParcelable(z11 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
            if (uri != null && clipDescription != null) {
                Mo15640a = cVar.mo15640a(new C3587f(uri, clipDescription, uri2), i11, bundle2);
            }
            if (resultReceiver2 != 0) {
                resultReceiver2.send(Mo15640a, null);
            }
            return Mo15640a;
        } catch (Throwable th3) {
            th = th3;
            resultReceiver = resultReceiver2;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            }
            throw th;
        }
    }
}
