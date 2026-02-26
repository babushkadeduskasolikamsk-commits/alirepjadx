package com.aliexpress.component.media.video.controller;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p371kq.InterfaceC18760g;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 72\u00020\u0001:\u00029?B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\r2\b\b\u0001\u0010\u0014\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\bH&¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\bH&¢\u0006\u0004\b\u001d\u0010\u0016J'\u0010!\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\rH\u0004¢\u0006\u0004\b-\u0010(J\u000f\u0010.\u001a\u00020\rH\u0004¢\u0006\u0004\b.\u0010(J\u000f\u0010/\u001a\u00020\rH$¢\u0006\u0004\b/\u0010(J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\r2\u0006\u00101\u001a\u000200¢\u0006\u0004\b4\u00103J\u001f\u00107\u001a\u0002002\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u00108R$\u0010>\u001a\u0004\u0018\u00010)8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010,R\"\u0010D\u001a\u0002008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u00103R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR.\u0010P\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0017\u0010U\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\b!\u0010R\u001a\u0004\bS\u0010T¨\u0006V"}, m57991d2 = {"Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", ShareConstants.SHARE_TITLE, "", "setTitle", "(Ljava/lang/String;)V", "", "length", "setLength", "(J)V", "resId", "setCoverImage", "(I)V", "Landroid/widget/ImageView;", "getCoverImageView", "()Landroid/widget/ImageView;", "playState", "k", "playMode", "j", "status", "level", "scale", "e", "(III)V", "Landroid/net/NetworkInfo;", "info", "i", "(Landroid/net/NetworkInfo;)V", "l", "()V", "Lkq/g;", "player", "setVideoPlayer", "(Lkq/g;)V", "m", "d", "n", "", "mute", "h", "(Z)V", "setMute", "message", "extra", "f", "(II)Z", "a", "Lkq/g;", "getMVideoPlayer", "()Lkq/g;", "setMVideoPlayer", "mVideoPlayer", "b", "Z", "getControllVisible", "()Z", "setControllVisible", "controllVisible", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "mUIHandler", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "value", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "getMControllToggleListener", "()Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "setMControllToggleListener", "(Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;)V", "mControllToggleListener", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getMProgressUpdator", "()Ljava/lang/Runnable;", "mProgressUpdator", "component-media_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class AEBaseVideoControllerView extends FrameLayout {

    /* renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static boolean f24140g = true;

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC18760g mVideoPlayer;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean controllVisible;

    /* renamed from: c, reason: from kotlin metadata */
    public final Handler mUIHandler;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC7889b mControllToggleListener;

    /* renamed from: e, reason: from kotlin metadata */
    public final Runnable mProgressUpdator;

    /* renamed from: com.aliexpress.component.media.video.controller.AEBaseVideoControllerView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m29569a() {
            return AEBaseVideoControllerView.f24140g;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.component.media.video.controller.AEBaseVideoControllerView$b */
    public interface InterfaceC7889b {
        /* renamed from: a */
        void mo29570a(boolean z11);
    }

    /* renamed from: com.aliexpress.component.media.video.controller.AEBaseVideoControllerView$c */
    public static final class RunnableC7890c implements Runnable {
        public RunnableC7890c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AEBaseVideoControllerView.this.mo29568n();
            } finally {
                AEBaseVideoControllerView.this.mUIHandler.postDelayed(this, 1000L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEBaseVideoControllerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mUIHandler = new Handler(Looper.getMainLooper());
        this.mProgressUpdator = new RunnableC7890c();
    }

    /* renamed from: g */
    public static final void m29558g(DialogInterface dialogInterface, int i11) {
    }

    /* renamed from: d */
    public final void m29559d() {
        this.mUIHandler.removeCallbacks(this.mProgressUpdator);
    }

    /* renamed from: e */
    public abstract void mo29560e(int status, int level, int scale);

    /* renamed from: f */
    public boolean mo29561f(int message, int extra) {
        if (message == -38 || message == Integer.MIN_VALUE || extra == -38 || extra == Integer.MIN_VALUE) {
            return true;
        }
        if (getWindowToken() != null) {
            int i11 = message == 200 ? R.string.VideoView_error_text_invalid_progressive_playback : R.string.VideoView_error_text_unknown;
            Context context = getContext();
            AEBasicActivity aEBasicActivity = context instanceof AEBasicActivity ? (AEBasicActivity) context : null;
            if (aEBasicActivity != null && aEBasicActivity.m29846m2()) {
                try {
                    new AlertDialog.Builder(getContext()).setMessage(i11).setPositiveButton(R.string.VideoView_error_button, new DialogInterface.OnClickListener() { // from class: lq.a
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i12) {
                            AEBaseVideoControllerView.m29558g(dialogInterface, i12);
                        }
                    }).setCancelable(false).show();
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    public final boolean getControllVisible() {
        return this.controllVisible;
    }

    @NotNull
    public abstract ImageView getCoverImageView();

    @Nullable
    public final InterfaceC7889b getMControllToggleListener() {
        return this.mControllToggleListener;
    }

    @NotNull
    public final Runnable getMProgressUpdator() {
        return this.mProgressUpdator;
    }

    @Nullable
    public final InterfaceC18760g getMVideoPlayer() {
        return this.mVideoPlayer;
    }

    /* renamed from: h */
    public abstract void mo29562h(boolean mute);

    /* renamed from: i */
    public abstract void mo29563i(NetworkInfo info);

    /* renamed from: j */
    public abstract void mo29564j(int playMode);

    /* renamed from: k */
    public abstract void mo29565k(int playState);

    /* renamed from: l */
    public abstract void mo29566l();

    /* renamed from: m */
    public final void m29567m() {
        m29559d();
        this.mUIHandler.post(this.mProgressUpdator);
    }

    /* renamed from: n */
    public abstract void mo29568n();

    public final void setControllVisible(boolean z11) {
        this.controllVisible = z11;
    }

    public abstract void setCoverImage(@DrawableRes int resId);

    public abstract void setLength(long length);

    public final void setMControllToggleListener(@Nullable InterfaceC7889b interfaceC7889b) {
        this.mControllToggleListener = interfaceC7889b;
        if (interfaceC7889b != null) {
            interfaceC7889b.mo29570a(this.controllVisible);
        }
    }

    public final void setMVideoPlayer(@Nullable InterfaceC18760g interfaceC18760g) {
        this.mVideoPlayer = interfaceC18760g;
    }

    public final void setMute(boolean mute) {
        if (mute) {
            InterfaceC18760g interfaceC18760g = this.mVideoPlayer;
            if (interfaceC18760g != null) {
                interfaceC18760g.setVideoVolume(0.0f);
            }
            f24140g = mute;
            return;
        }
        if (mute) {
            return;
        }
        InterfaceC18760g interfaceC18760g2 = this.mVideoPlayer;
        if (interfaceC18760g2 != null) {
            interfaceC18760g2.setVideoVolume(1.0f);
        }
        f24140g = mute;
    }

    public abstract void setTitle(@NotNull String title);

    public void setVideoPlayer(@NotNull InterfaceC18760g player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.mVideoPlayer = player;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEBaseVideoControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mUIHandler = new Handler(Looper.getMainLooper());
        this.mProgressUpdator = new RunnableC7890c();
    }
}
