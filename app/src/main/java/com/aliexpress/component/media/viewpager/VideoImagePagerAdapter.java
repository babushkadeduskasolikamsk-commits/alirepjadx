package com.aliexpress.component.media.viewpager;

import android.support.v4.media.AbstractC0272a;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.service.utils.AbstractC8182a;
import com.p125uc.webview.export.media.MessageID;
import dk.C14059a;
import gq.AbstractC14943b;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p641u9.AbstractC22058b;

@Metadata(m57990d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u001dJ\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001f\u0010\u0007J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#R\"\u0010)\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u001eR$\u00100\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00102\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010%\u001a\u0004\b2\u0010'\"\u0004\b3\u0010\u001eR$\u0010:\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R,\u0010B\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\b0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ER\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010%¨\u0006J"}, m57991d2 = {"Lcom/aliexpress/component/media/viewpager/VideoImagePagerAdapter;", "Lu9/b;", "", "Landroidx/lifecycle/u;", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "", "w", "()V", "Lcom/aliexpress/component/media/video/AEVideoPlayerView;", "it", "", "x", "(Lcom/aliexpress/component/media/video/AEVideoPlayerView;)Z", "Landroid/view/ViewGroup;", "container", "", "position", "k", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "obj", "r", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "Landroid/view/View;", "view", "o", "l", "(Landroid/view/View;Ljava/lang/Object;)Z", "c", "visible", "a", "(Z)V", MessageID.onPause, "Landroidx/lifecycle/v;", "owner", "onDestroy", "(Landroidx/lifecycle/v;)V", "e", "Z", "getPromoImageExist", "()Z", "setPromoImageExist", "promoImageExist", "f", "Landroid/view/View;", "getCurrentPagerView", "()Landroid/view/View;", "setCurrentPagerView", "(Landroid/view/View;)V", "currentPagerView", "g", "isVideoPlaying", "setVideoPlaying", "h", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "getControllerToggleListener", "()Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "setControllerToggleListener", "(Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;)V", "controllerToggleListener", "Ljava/lang/ref/WeakReference;", "i", "Ljava/lang/ref/WeakReference;", "getIndicator", "()Ljava/lang/ref/WeakReference;", "setIndicator", "(Ljava/lang/ref/WeakReference;)V", "indicator", "Landroid/util/SparseArray;", "j", "Landroid/util/SparseArray;", "videoViewCache", "isPlaying", "isFirstIn", "m", "component-media_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class VideoImagePagerAdapter extends AbstractC22058b implements InterfaceC2176u, AEBaseVideoControllerView.InterfaceC7889b {

    /* renamed from: e, reason: from kotlin metadata */
    public boolean promoImageExist;

    /* renamed from: f, reason: from kotlin metadata */
    public View currentPagerView;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isVideoPlaying;

    /* renamed from: h, reason: from kotlin metadata */
    public AEBaseVideoControllerView.InterfaceC7889b controllerToggleListener;

    /* renamed from: i, reason: from kotlin metadata */
    public WeakReference indicator;

    /* renamed from: j, reason: from kotlin metadata */
    public final SparseArray videoViewCache;

    /* renamed from: k, reason: from kotlin metadata */
    public final SparseArray isPlaying;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isFirstIn;

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView.InterfaceC7889b
    /* renamed from: a */
    public void mo29570a(boolean visible) {
        View view;
        View view2;
        ArrayList arrayList = this.f65545c;
        if ((arrayList != null ? arrayList.size() : 0) > 1) {
            WeakReference weakReference = this.indicator;
            if (weakReference != null && (view2 = (View) weakReference.get()) != null) {
                view2.setVisibility(visible ? 8 : 0);
            }
        } else {
            WeakReference weakReference2 = this.indicator;
            if (weakReference2 != null && (view = (View) weakReference2.get()) != null) {
                view.setVisibility(8);
            }
        }
        AEBaseVideoControllerView.InterfaceC7889b interfaceC7889b = this.controllerToggleListener;
        if (interfaceC7889b != null) {
            interfaceC7889b.mo29570a(visible);
        }
    }

    @Override // p354k4.AbstractC17674a
    /* renamed from: c */
    public void mo17373c(ViewGroup container, int position, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        container.removeView((View) obj);
    }

    @Override // p354k4.AbstractC17674a
    /* renamed from: k */
    public Object mo17377k(ViewGroup container, int position) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(container, "container");
        if (!this.promoImageExist || (arrayList = this.f65545c) == null || arrayList.isEmpty()) {
            AbstractC0272a.m854a(this.f65545c.get(position));
            throw null;
        }
        AbstractC0272a.m854a(this.f65545c.get(0));
        throw null;
    }

    @Override // p354k4.AbstractC17674a
    /* renamed from: l */
    public boolean mo17378l(View view, Object o11) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(o11, "o");
        return view == o11;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(@NotNull InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.controllerToggleListener = null;
        m29589w();
        owner.mo1133U1().mo10260d(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() throws IllegalStateException {
        View view = this.currentPagerView;
        if (view instanceof AEVideoPlayerView) {
            AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) view;
            if (!aEVideoPlayerView.isPlaying() && !aEVideoPlayerView.mo29545n()) {
                this.isVideoPlaying = false;
            } else {
                this.isVideoPlaying = true;
                aEVideoPlayerView.pause();
            }
        }
    }

    @Override // p354k4.AbstractC17674a
    /* renamed from: r */
    public void mo29588r(ViewGroup container, int position, Object obj) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        super.mo29588r(container, position, obj);
        if (Intrinsics.areEqual(this.currentPagerView, obj)) {
            return;
        }
        View view = this.currentPagerView;
        if (view instanceof AEVideoPlayerView) {
            AEVideoPlayerView aEVideoPlayerView = view instanceof AEVideoPlayerView ? (AEVideoPlayerView) view : null;
            if (aEVideoPlayerView != null) {
                SparseArray sparseArray = this.videoViewCache;
                int iKeyAt = sparseArray.keyAt(sparseArray.indexOfValue(aEVideoPlayerView));
                if (aEVideoPlayerView.isPlaying() || aEVideoPlayerView.mo29545n()) {
                    aEVideoPlayerView.pause();
                    this.isPlaying.put(iKeyAt, Boolean.TRUE);
                } else {
                    this.isPlaying.put(iKeyAt, Boolean.FALSE);
                }
                AEBaseVideoControllerView mController = aEVideoPlayerView.getMController();
                if (mController != null) {
                    mController.setMControllToggleListener(null);
                }
            }
        }
        View view2 = (View) obj;
        this.currentPagerView = view2;
        if (!(view2 instanceof AEVideoPlayerView)) {
            mo29570a(false);
            return;
        }
        AEVideoPlayerView aEVideoPlayerView2 = view2 instanceof AEVideoPlayerView ? (AEVideoPlayerView) view2 : null;
        if (aEVideoPlayerView2 != null) {
            if (Intrinsics.areEqual(this.isPlaying.get(position), Boolean.TRUE)) {
                aEVideoPlayerView2.resume();
            } else if (m29590x(aEVideoPlayerView2)) {
                AEBaseVideoControllerView mController2 = aEVideoPlayerView2.getMController();
                if (mController2 != null) {
                    mController2.setMute(true);
                }
                ((ImageView) aEVideoPlayerView2.findViewById(AbstractC14943b.f44154g)).performClick();
                this.isFirstIn = false;
            }
            AEBaseVideoControllerView mController3 = aEVideoPlayerView2.getMController();
            if (mController3 != null) {
                mController3.setMControllToggleListener(this);
            }
        }
    }

    /* renamed from: w */
    public final void m29589w() {
        View view = this.currentPagerView;
        AEVideoPlayerView aEVideoPlayerView = view instanceof AEVideoPlayerView ? (AEVideoPlayerView) view : null;
        if (aEVideoPlayerView != null) {
            AEBaseVideoControllerView mController = aEVideoPlayerView.getMController();
            if (mController != null) {
                mController.setMControllToggleListener(null);
            }
            aEVideoPlayerView.mo29534a();
        }
    }

    /* renamed from: x */
    public final boolean m29590x(AEVideoPlayerView it) {
        return C14059a.m49704b().m49706a("setting_switch_play_video", false) && it.mo29544m() && AbstractC8182a.m30819B(this.f65546d) && this.isFirstIn;
    }
}
