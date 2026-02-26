package com.aliexpress.component.media.video.controller;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.CountDownTimer;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import gq.AbstractC14942a;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kr.AbstractC18763c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p276hq.C15194b;
import p339jq.AbstractC17532a;
import p371kq.InterfaceC18760g;
import p563rq.AbstractC20861f;

@Metadata(m57990d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 Y2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001ZB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0014¢\u0006\u0004\b&\u0010\u0010J)\u0010+\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b/\u0010.J\u0017\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010\"J\u0017\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\"J\u0019\u0010:\u001a\u00020\u000e2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J'\u0010?\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u0012H\u0016¢\u0006\u0004\bF\u0010\u0015R\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010HR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010KR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010KR\u0016\u0010O\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010QR\u001e\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010W¨\u0006["}, m57991d2 = {"Lcom/aliexpress/component/media/video/controller/TxVideoPlayerControllerView;", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "Landroid/view/View$OnClickListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "r", "()V", "q", "", "visible", "t", "(Z)V", "s", "l", "", ShareConstants.SHARE_TITLE, "setTitle", "(Ljava/lang/String;)V", "", "length", "setLength", "(J)V", "resId", "setCoverImage", "(I)V", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getCoverImageView", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "n", "Landroid/widget/SeekBar;", "seekBar", UCCore.EVENT_PROGRESS, "fromUser", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "onStopTrackingTouch", "Lkq/g;", "player", "setVideoPlayer", "(Lkq/g;)V", "playState", "k", "playMode", "j", "Landroid/view/View;", MtopJSBridge.MtopJSParam.f38572V, "onClick", "(Landroid/view/View;)V", "status", "level", "scale", "e", "(III)V", "Landroid/net/NetworkInfo;", "info", "i", "(Landroid/net/NetworkInfo;)V", "mute", "h", "Lhq/b;", "Lhq/b;", "binding", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mTitle", "mLength", "Z", "topBottomVisible", "Landroid/os/CountDownTimer;", "Landroid/os/CountDownTimer;", "mDismissTopBottomCountDownTimer", "", "m", "Ljava/util/List;", "clarities", "I", "defaultClarityIndex", "o", "a", "component-media_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class TxVideoPlayerControllerView extends AEBaseVideoControllerView implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: h, reason: from kotlin metadata */
    public final C15194b binding;

    /* renamed from: i, reason: from kotlin metadata */
    public final TextView mTitle;

    /* renamed from: j, reason: from kotlin metadata */
    public final TextView mLength;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean topBottomVisible;

    /* renamed from: l, reason: from kotlin metadata */
    public CountDownTimer mDismissTopBottomCountDownTimer;

    /* renamed from: m, reason: from kotlin metadata */
    public List clarities;

    /* renamed from: n, reason: from kotlin metadata */
    public int defaultClarityIndex;

    /* renamed from: com.aliexpress.component.media.video.controller.TxVideoPlayerControllerView$b */
    public static final class C7894b extends MaterialDialog.AbstractC4418e {
        public C7894b() {
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.AbstractC4418e
        /* renamed from: c */
        public void mo18528c(MaterialDialog materialDialog) {
            super.mo18528c(materialDialog);
            TxVideoPlayerControllerView.this.m29582s();
        }
    }

    /* renamed from: com.aliexpress.component.media.video.controller.TxVideoPlayerControllerView$c */
    public static final class CountDownTimerC7895c extends CountDownTimer {
        public CountDownTimerC7895c() {
            super(8000L, 8000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            TxVideoPlayerControllerView.this.m29583t(false);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxVideoPlayerControllerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C15194b c15194bM52994c = C15194b.m52994c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(c15194bM52994c, "inflate(...)");
        this.binding = c15194bM52994c;
        TextView title = c15194bM52994c.f44941F;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        this.mTitle = title;
        TextView length = c15194bM52994c.f44963v;
        Intrinsics.checkNotNullExpressionValue(length, "length");
        this.mLength = length;
        c15194bM52994c.f44946e.setOnClickListener(this);
        c15194bM52994c.f44943b.setOnClickListener(this);
        c15194bM52994c.f44937B.setOnClickListener(this);
        c15194bM52994c.f44962u.setOnClickListener(this);
        c15194bM52994c.f44954m.setOnClickListener(this);
        c15194bM52994c.f44966y.setOnClickListener(this);
        c15194bM52994c.f44936A.setOnClickListener(this);
        c15194bM52994c.f44939D.setOnClickListener(this);
        c15194bM52994c.f44938C.setOnSeekBarChangeListener(this);
        setOnClickListener(this);
    }

    /* renamed from: q */
    private final void m29580q() {
        CountDownTimer countDownTimer = this.mDismissTopBottomCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    /* renamed from: r */
    private final void m29581r() {
        m29580q();
        if (this.mDismissTopBottomCountDownTimer == null) {
            this.mDismissTopBottomCountDownTimer = new CountDownTimerC7895c();
        }
        CountDownTimer countDownTimer = this.mDismissTopBottomCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public final void m29582s() {
        InterfaceC18760g mVideoPlayer;
        InterfaceC18760g mVideoPlayer2 = getMVideoPlayer();
        if (mVideoPlayer2 == null || !mVideoPlayer2.mo29544m() || (mVideoPlayer = getMVideoPlayer()) == null) {
            return;
        }
        mVideoPlayer.start();
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: e */
    public void mo29560e(int status, int level, int scale) {
        if (status == 2) {
            this.binding.f44944c.setImageResource(AbstractC14942a.f44114f);
        } else if (status == 5) {
            this.binding.f44944c.setImageResource(AbstractC14942a.f44115g);
        } else {
            int i11 = (int) ((level / scale) * 100);
            this.binding.f44944c.setImageResource((i11 < 0 || i11 >= 10) ? (10 > i11 || i11 >= 20) ? (20 > i11 || i11 >= 50) ? (49 > i11 || i11 >= 80) ? (80 > i11 || i11 >= 101) ? AbstractC14942a.f44112d : AbstractC14942a.f44110b : AbstractC14942a.f44113e : AbstractC14942a.f44112d : AbstractC14942a.f44111c : AbstractC14942a.f44109a);
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: h */
    public void mo29562h(boolean mute) {
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: i */
    public void mo29563i(NetworkInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: j */
    public void mo29564j(int playMode) {
        switch (playMode) {
            case 10:
                C15194b c15194b = this.binding;
                c15194b.f44943b.setVisibility(8);
                c15194b.f44962u.setImageResource(AbstractC14942a.f44116h);
                c15194b.f44962u.setVisibility(0);
                c15194b.f44954m.setVisibility(8);
                c15194b.f44945d.setVisibility(8);
                break;
            case 11:
                C15194b c15194b2 = this.binding;
                c15194b2.f44943b.setVisibility(0);
                c15194b2.f44962u.setVisibility(8);
                c15194b2.f44962u.setImageResource(AbstractC14942a.f44117i);
                List list = this.clarities;
                if (list != null && list.size() > 1) {
                    c15194b2.f44954m.setVisibility(0);
                }
                c15194b2.f44945d.setVisibility(0);
                break;
            case 12:
                this.binding.f44943b.setVisibility(0);
                this.binding.f44954m.setVisibility(8);
                break;
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: k */
    public void mo29565k(int playState) {
        switch (playState) {
            case -1:
                m29559d();
                m29583t(false);
                this.binding.f44957p.setVisibility(0);
                this.binding.f44960s.setVisibility(0);
                break;
            case 1:
                C15194b c15194b = this.binding;
                c15194b.f44958q.setVisibility(8);
                c15194b.f44965x.setVisibility(0);
                c15194b.f44964w.setText(getContext().getString(AbstractC20861f.f61761D));
                c15194b.f44960s.setVisibility(8);
                c15194b.f44955n.setVisibility(8);
                c15194b.f44957p.setVisibility(8);
                c15194b.f44956o.setVisibility(8);
                c15194b.f44946e.setVisibility(8);
                c15194b.f44963v.setVisibility(8);
                break;
            case 2:
                m29567m();
                break;
            case 3:
                this.binding.f44965x.setVisibility(8);
                this.binding.f44937B.setImageResource(AbstractC14942a.f44118j);
                m29581r();
                break;
            case 4:
                this.binding.f44965x.setVisibility(8);
                this.binding.f44937B.setImageResource(AbstractC14942a.f44121m);
                m29580q();
                break;
            case 5:
                this.binding.f44965x.setVisibility(0);
                this.binding.f44937B.setImageResource(AbstractC14942a.f44118j);
                m29581r();
                break;
            case 6:
                this.binding.f44965x.setVisibility(0);
                this.binding.f44937B.setImageResource(AbstractC14942a.f44121m);
                this.binding.f44964w.setText(getContext().getString(AbstractC20861f.f61761D));
                m29580q();
                break;
            case 7:
                m29559d();
                m29583t(false);
                this.binding.f44958q.setVisibility(0);
                this.binding.f44955n.setVisibility(0);
                break;
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: l */
    public void mo29566l() {
        this.topBottomVisible = false;
        m29559d();
        m29580q();
        C15194b c15194b = this.binding;
        c15194b.f44938C.setProgress(0);
        c15194b.f44938C.setSecondaryProgress(0);
        c15194b.f44946e.setVisibility(0);
        c15194b.f44958q.setVisibility(0);
        c15194b.f44956o.setVisibility(8);
        c15194b.f44962u.setImageResource(AbstractC14942a.f44116h);
        c15194b.f44963v.setVisibility(0);
        c15194b.f44957p.setVisibility(0);
        c15194b.f44943b.setVisibility(8);
        c15194b.f44965x.setVisibility(8);
        c15194b.f44960s.setVisibility(8);
        c15194b.f44955n.setVisibility(8);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: n */
    public void mo29568n() {
        InterfaceC18760g mVideoPlayer = getMVideoPlayer();
        long currentPosition = mVideoPlayer != null ? mVideoPlayer.getCurrentPosition() : 0L;
        InterfaceC18760g mVideoPlayer2 = getMVideoPlayer();
        long duration = mVideoPlayer2 != null ? mVideoPlayer2.getDuration() : 0L;
        InterfaceC18760g mVideoPlayer3 = getMVideoPlayer();
        int mBufferPercentage = mVideoPlayer3 != null ? mVideoPlayer3.getMBufferPercentage() : 0;
        C15194b c15194b = this.binding;
        c15194b.f44938C.setSecondaryProgress(mBufferPercentage);
        c15194b.f44938C.setProgress((int) ((currentPosition * 100.0f) / duration));
        c15194b.f44967z.setText(AbstractC18763c.m60382f(currentPosition));
        c15194b.f44959r.setText(AbstractC18763c.m60382f(duration));
        c15194b.f44940E.setText(AbstractC18763c.m60380d(new Date()));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC18760g mVideoPlayer;
        InterfaceC18760g mVideoPlayer2;
        InterfaceC18760g mVideoPlayer3;
        InterfaceC18760g mVideoPlayer4;
        InterfaceC18760g mVideoPlayer5;
        InterfaceC18760g mVideoPlayer6;
        if (Intrinsics.areEqual(v11, this.binding.f44946e)) {
            if (AbstractC8182a.m30819B(getContext())) {
                m29582s();
                return;
            }
            C7894b c7894b = new C7894b();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AbstractC17532a.m57279e(context, c7894b);
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44943b)) {
            InterfaceC18760g mVideoPlayer7 = getMVideoPlayer();
            if (mVideoPlayer7 != null && mVideoPlayer7.mo29537e()) {
                InterfaceC18760g mVideoPlayer8 = getMVideoPlayer();
                if (mVideoPlayer8 != null) {
                    mVideoPlayer8.mo29535c();
                    return;
                }
                return;
            }
            InterfaceC18760g mVideoPlayer9 = getMVideoPlayer();
            if (mVideoPlayer9 == null || !mVideoPlayer9.mo29543l()) {
                AbstractC8190i.m30865c("TxVideoPlayerController", "Click should not be here", new Object[0]);
                return;
            }
            InterfaceC18760g mVideoPlayer10 = getMVideoPlayer();
            if (mVideoPlayer10 != null) {
                mVideoPlayer10.mo29539h();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44937B)) {
            InterfaceC18760g mVideoPlayer11 = getMVideoPlayer();
            if ((mVideoPlayer11 != null && mVideoPlayer11.isPlaying()) || ((mVideoPlayer5 = getMVideoPlayer()) != null && mVideoPlayer5.mo29545n())) {
                InterfaceC18760g mVideoPlayer12 = getMVideoPlayer();
                if (mVideoPlayer12 != null) {
                    mVideoPlayer12.pause();
                    return;
                }
                return;
            }
            InterfaceC18760g mVideoPlayer13 = getMVideoPlayer();
            if ((mVideoPlayer13 == null || !mVideoPlayer13.mo29538f()) && ((mVideoPlayer6 = getMVideoPlayer()) == null || !mVideoPlayer6.mo29536d())) {
                AbstractC8190i.m30865c("TxVideoPlayerController", "Click should not be here", new Object[0]);
                return;
            }
            InterfaceC18760g mVideoPlayer14 = getMVideoPlayer();
            if (mVideoPlayer14 != null) {
                mVideoPlayer14.resume();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44962u)) {
            InterfaceC18760g mVideoPlayer15 = getMVideoPlayer();
            if ((mVideoPlayer15 != null && mVideoPlayer15.mo29546o()) || ((mVideoPlayer4 = getMVideoPlayer()) != null && mVideoPlayer4.mo29543l())) {
                InterfaceC18760g mVideoPlayer16 = getMVideoPlayer();
                if (mVideoPlayer16 != null) {
                    mVideoPlayer16.mo29540i();
                    return;
                }
                return;
            }
            InterfaceC18760g mVideoPlayer17 = getMVideoPlayer();
            if (mVideoPlayer17 == null || !mVideoPlayer17.mo29537e()) {
                AbstractC8190i.m30865c("TxVideoPlayerController", "Click should not be here", new Object[0]);
                return;
            }
            InterfaceC18760g mVideoPlayer18 = getMVideoPlayer();
            if (mVideoPlayer18 != null) {
                mVideoPlayer18.mo29535c();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44954m)) {
            m29583t(false);
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44966y)) {
            InterfaceC18760g mVideoPlayer19 = getMVideoPlayer();
            if (mVideoPlayer19 != null) {
                mVideoPlayer19.resume();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44936A)) {
            InterfaceC18760g mVideoPlayer20 = getMVideoPlayer();
            if (mVideoPlayer20 != null) {
                mVideoPlayer20.resume();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44939D)) {
            ToastUtil.m29423a(getContext(), getContext().getString(AbstractC20861f.f61770h), 1);
            return;
        }
        if (Intrinsics.areEqual(v11, this)) {
            InterfaceC18760g mVideoPlayer21 = getMVideoPlayer();
            if ((mVideoPlayer21 == null || !mVideoPlayer21.isPlaying()) && (((mVideoPlayer = getMVideoPlayer()) == null || !mVideoPlayer.mo29538f()) && (((mVideoPlayer2 = getMVideoPlayer()) == null || !mVideoPlayer2.mo29545n()) && ((mVideoPlayer3 = getMVideoPlayer()) == null || !mVideoPlayer3.mo29536d())))) {
                return;
            }
            m29583t(!this.topBottomVisible);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        AbstractC8190i.m30863a("TxVideoPlayerController", "OnProgressChange", new Object[0]);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        AbstractC8190i.m30863a("TxVideoPlayerController", "SeekBar Tracking Touch Start", new Object[0]);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        InterfaceC18760g mVideoPlayer;
        InterfaceC18760g mVideoPlayer2;
        InterfaceC18760g mVideoPlayer3 = getMVideoPlayer();
        if (((mVideoPlayer3 != null && mVideoPlayer3.mo29536d()) || ((mVideoPlayer = getMVideoPlayer()) != null && mVideoPlayer.mo29538f())) && (mVideoPlayer2 = getMVideoPlayer()) != null) {
            mVideoPlayer2.resume();
        }
        float duration = ((getMVideoPlayer() != null ? r5.getDuration() : 0L) * this.binding.f44938C.getProgress()) / 100.0f;
        InterfaceC18760g mVideoPlayer4 = getMVideoPlayer();
        if (mVideoPlayer4 != null) {
            mVideoPlayer4.mo29542k((long) duration);
        }
        m29581r();
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setCoverImage(int resId) {
        this.binding.f44958q.setImageResource(resId);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setLength(long length) {
        this.mLength.setText(AbstractC18763c.m60382f(length));
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mTitle.setText(title);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setVideoPlayer(@NotNull InterfaceC18760g player) {
        Intrinsics.checkNotNullParameter(player, "player");
        super.setVideoPlayer(player);
        List list = this.clarities;
        if (list == null || list.size() <= 1 || getMVideoPlayer() == null) {
            return;
        }
        AbstractC0272a.m854a(list.get(this.defaultClarityIndex));
        throw null;
    }

    /* renamed from: t */
    public final void m29583t(boolean visible) {
        this.binding.f44957p.setVisibility(visible ? 0 : 8);
        this.binding.f44956o.setVisibility(visible ? 0 : 8);
        this.topBottomVisible = visible;
        if (!visible) {
            m29580q();
            return;
        }
        InterfaceC18760g mVideoPlayer = getMVideoPlayer();
        if (mVideoPlayer != null && mVideoPlayer.mo29538f() && mVideoPlayer.mo29536d()) {
            m29581r();
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    @NotNull
    public RemoteImageView getCoverImageView() {
        RemoteImageViewExt coverImage = this.binding.f44958q;
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
        return coverImage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxVideoPlayerControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C15194b c15194bM52994c = C15194b.m52994c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(c15194bM52994c, "inflate(...)");
        this.binding = c15194bM52994c;
        TextView title = c15194bM52994c.f44941F;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        this.mTitle = title;
        TextView length = c15194bM52994c.f44963v;
        Intrinsics.checkNotNullExpressionValue(length, "length");
        this.mLength = length;
        c15194bM52994c.f44946e.setOnClickListener(this);
        c15194bM52994c.f44943b.setOnClickListener(this);
        c15194bM52994c.f44937B.setOnClickListener(this);
        c15194bM52994c.f44962u.setOnClickListener(this);
        c15194bM52994c.f44954m.setOnClickListener(this);
        c15194bM52994c.f44966y.setOnClickListener(this);
        c15194bM52994c.f44936A.setOnClickListener(this);
        c15194bM52994c.f44939D.setOnClickListener(this);
        c15194bM52994c.f44938C.setOnSeekBarChangeListener(this);
        setOnClickListener(this);
    }
}
