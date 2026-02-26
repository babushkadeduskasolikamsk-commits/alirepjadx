package wf;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p814zf.InterfaceC23400a;
import s30.C21415i;

/* renamed from: wf.e */
/* loaded from: classes4.dex */
public final class C22745e extends AbstractC22741a {

    /* renamed from: e */
    public static final a f67597e = new a(null);

    /* renamed from: c */
    public final Lazy f67598c = LazyKt.lazy(new Function0() { // from class: wf.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C22745e.m72379r(this.f67596a);
        }
    });

    /* renamed from: d */
    public MediaFile f67599d;

    /* renamed from: wf.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: r */
    public static final SharedPreferences m72379r(C22745e c22745e) {
        return c22745e.m72369d().getSharedPreferences("photo_result", 0);
    }

    /* renamed from: g */
    public final void m72380g() {
        m72387n().edit().remove("last_camera_file").apply();
    }

    /* renamed from: h */
    public final Intent m72381h(Context context, Uri uri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        try {
            intent.putExtra("output", uri);
            m72388o(context, intent, uri);
            return intent;
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(e11);
            return intent;
        }
    }

    /* renamed from: i */
    public final Intent m72382i() throws IOException {
        m72392t(null);
        MediaFile mediaFileM72383j = m72383j();
        m72392t(mediaFileM72383j);
        return m72381h(m72369d(), m72385l(mediaFileM72383j.getFile()));
    }

    /* renamed from: j */
    public final MediaFile m72383j() throws IOException {
        File fileCreateTempFile = File.createTempFile(m72370e().mo74063b(), ".jpg", m72370e().mo74062a());
        m72387n().edit().putString("last_camera_file", fileCreateTempFile.getAbsolutePath()).apply();
        InterfaceC23400a interfaceC23400aM72370e = m72370e();
        Intrinsics.checkNotNull(fileCreateTempFile);
        String strMo74066e = interfaceC23400aM72370e.mo74066e(m72385l(fileCreateTempFile));
        Intrinsics.checkNotNull(strMo74066e);
        return new MediaFile(fileCreateTempFile, strMo74066e);
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, Void r22) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m72382i();
    }

    /* renamed from: l */
    public final Uri m72385l(File file) {
        Uri uriForFile = FileProvider.getUriForFile(m72369d(), m72369d().getPackageName() + ".reviews.fileprovider", file);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    /* renamed from: m */
    public final MediaFile m72386m() {
        String string;
        if (this.f67599d == null && (string = m72387n().getString("last_camera_file", null)) != null) {
            this.f67599d = m72389p(string);
        }
        return this.f67599d;
    }

    /* renamed from: n */
    public final SharedPreferences m72387n() {
        return (SharedPreferences) this.f67598c.getValue();
    }

    /* renamed from: o */
    public final void m72388o(Context context, Intent intent, Uri uri) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            context.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    /* renamed from: p */
    public final MediaFile m72389p(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File file = new File(filePath);
        String strMo74066e = m72370e().mo74066e(m72385l(file));
        Intrinsics.checkNotNull(strMo74066e);
        return new MediaFile(file, strMo74066e);
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public MediaResult mo1229c(int i11, Intent intent) {
        if (i11 != -1) {
            return new MediaResult.Failed(MediaSource.CAMERA);
        }
        MediaFile mediaFileM72386m = m72386m();
        if (mediaFileM72386m == null) {
            return new MediaResult.Failed(MediaSource.CAMERA);
        }
        try {
            Uri uriM72385l = m72385l(mediaFileM72386m.getFile());
            String string = uriM72385l.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() == 0) {
                m72391s(m72369d(), uriM72385l);
            }
            return new MediaResult.Success(CollectionsKt.mutableListOf(mediaFileM72386m), MediaSource.CAMERA);
        } catch (Throwable unused) {
            return new MediaResult.Failed(MediaSource.CAMERA);
        }
    }

    /* renamed from: s */
    public final void m72391s(Context context, Uri uri) {
        context.revokeUriPermission(uri, 3);
    }

    /* renamed from: t */
    public final void m72392t(MediaFile mediaFile) {
        if (mediaFile == null) {
            m72380g();
        }
        this.f67599d = mediaFile;
    }
}
