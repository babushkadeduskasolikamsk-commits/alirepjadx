package com.alibaba.aliexpress.tile.bricks.core.widget.container;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Message;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import com.alibaba.aliexpress.tile.bricks.core.widget.AbstractC4125a;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4126b;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4127c;
import com.alibaba.felin.core.pager.MaterialPagerIndicator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import p243g8.AbstractC14776c;
import p243g8.AbstractC14778e;
import p261h8.AbstractC15061f;
import p292i8.AbstractC15328a;
import p354k4.AbstractC17674a;
import p358k8.AbstractC17697a;
import p412m8.AbstractC19050a;
import p412m8.AbstractC19052c;
import p412m8.AbstractC19054e;
import p412m8.AbstractC19055f;

/* loaded from: classes4.dex */
public class BannerSectionView extends BaseSectionView {
    private static final int AUTOSWITCH_DELAY = 4000;
    private static final int AUTOSWITCH_MSG = 4000;
    public static final String TAG = "ae.section.common.banner";
    protected float alphaRatio;
    protected float hScaleRatio;
    protected boolean isPageCard;
    protected C4131d mAdapter;
    protected boolean mAutoSwitch;
    private HandlerC4129b mHandler;
    private MaterialPagerIndicator mIndicator;
    int mItemHeightParentPermit;
    protected int mPageItemSpace;
    protected int mViewpagerMargin;
    ViewPager vp_banner;

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.BannerSectionView$a */
    public class C4128a implements ViewPager.InterfaceC2847i {
        public C4128a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: a */
        public void mo13475a(int i11, float f11, int i12) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: b */
        public void mo13476b(int i11) {
            BannerSectionView.this.onPageStateChanged(i11);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: c */
        public void mo13477c(int i11) {
            BannerSectionView bannerSectionView = BannerSectionView.this;
            if (bannerSectionView.mAutoSwitch) {
                bannerSectionView.setAutoSwitch(false);
                BannerSectionView.this.setAutoSwitch(true);
            }
            BannerSectionView.this.onPageSelectChanged(i11);
        }
    }

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.BannerSectionView$b */
    public static class HandlerC4129b extends Handler {

        /* renamed from: a */
        public WeakReference f14097a;

        public HandlerC4129b(BannerSectionView bannerSectionView) {
            this.f14097a = new WeakReference(bannerSectionView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Resources.NotFoundException {
            BannerSectionView bannerSectionView = (BannerSectionView) this.f14097a.get();
            if (bannerSectionView != null && message.what == 4000) {
                bannerSectionView.autoSwitchBanner();
            }
        }
    }

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.BannerSectionView$c */
    public class C4130c extends RecyclerView.AbstractC2584z {
        public C4130c(BaseAreaView baseAreaView) {
            super(baseAreaView);
        }
    }

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.BannerSectionView$d */
    public class C4131d extends AbstractC17674a {

        /* renamed from: c */
        public BannerSectionView f14099c;

        /* renamed from: d */
        public LayoutInflater f14100d;

        /* renamed from: e */
        public LinkedList f14101e = new LinkedList();

        /* renamed from: f */
        public List f14102f = new ArrayList();

        /* renamed from: g */
        public List f14103g = new ArrayList();

        public C4131d(Context context, BannerSectionView bannerSectionView) {
            this.f14100d = (LayoutInflater) context.getSystemService("layout_inflater");
            this.f14099c = bannerSectionView;
        }

        @Override // p354k4.AbstractC17674a
        /* renamed from: c */
        public void mo17373c(ViewGroup viewGroup, int i11, Object obj) {
            BaseAreaView baseAreaView = (BaseAreaView) obj;
            viewGroup.removeView(baseAreaView);
            baseAreaView.onDestroy();
            this.f14101e.offer(baseAreaView);
            if (this.f14102f.contains(baseAreaView)) {
                this.f14102f.remove(baseAreaView);
            }
        }

        @Override // p354k4.AbstractC17674a
        /* renamed from: e */
        public void mo17374e(ViewGroup viewGroup) {
        }

        @Override // p354k4.AbstractC17674a
        /* renamed from: f */
        public int mo17375f() {
            List list = this.f14103g;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // p354k4.AbstractC17674a
        /* renamed from: h */
        public int mo17376h(Object obj) {
            return -2;
        }

        @Override // p354k4.AbstractC17674a
        /* renamed from: k */
        public Object mo17377k(ViewGroup viewGroup, int i11) {
            C4130c c4130c;
            BaseAreaView baseAreaView = (BaseAreaView) this.f14101e.poll();
            if (baseAreaView == null) {
                C4130c c4130cM17382y = m17382y(viewGroup, m17380w(i11));
                c4130c = c4130cM17382y;
                baseAreaView = (BaseAreaView) c4130cM17382y.f9228a;
            } else {
                c4130c = BannerSectionView.this.new C4130c(baseAreaView);
            }
            viewGroup.addView(baseAreaView, new ViewGroup.MarginLayoutParams(0, 0));
            m17381x(c4130c, i11);
            if (!this.f14102f.contains(baseAreaView)) {
                this.f14102f.add(baseAreaView);
            }
            return baseAreaView;
        }

        @Override // p354k4.AbstractC17674a
        /* renamed from: l */
        public boolean mo17378l(View view, Object obj) {
            return view == ((View) obj);
        }

        @Override // p354k4.AbstractC17674a
        /* renamed from: u */
        public void mo17379u(ViewGroup viewGroup) {
        }

        /* renamed from: w */
        public int m17380w(int i11) {
            throw null;
        }

        /* renamed from: x */
        public void m17381x(C4130c c4130c, int i11) {
            BaseAreaView baseAreaView = (BaseAreaView) c4130c.f9228a;
            Area area = (Area) this.f14103g.get(i11);
            BannerSectionView bannerSectionView = BannerSectionView.this;
            baseAreaView.preBind(area, bannerSectionView.mLayoutAttributes.f14084b, bannerSectionView.mItemHeightParentPermit, false);
            ((BaseAreaView) c4130c.f9228a).bindDataToView((Area) this.f14103g.get(i11));
            ((BaseAreaView) c4130c.f9228a).postBind();
        }

        /* renamed from: y */
        public C4130c m17382y(ViewGroup viewGroup, int i11) {
            AbstractC15328a.m53318a(i11);
            throw null;
        }

        /* renamed from: z */
        public void m17383z(List list) {
            this.f14103g.clear();
            this.f14103g.addAll(list);
            AbstractC0272a.m854a(BannerSectionView.this.serviceManager.mo52606a(AbstractC17697a.class));
        }
    }

    public BannerSectionView(Context context) {
        super(context);
        this.mViewpagerMargin = 0;
        this.hScaleRatio = 1.0f;
        this.alphaRatio = 1.0f;
        this.isPageCard = false;
        this.mAutoSwitch = false;
        this.mHandler = new HandlerC4129b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void autoSwitchBanner() throws Resources.NotFoundException {
        C4131d c4131d = this.mAdapter;
        if (c4131d == null) {
            return;
        }
        int iMo17375f = c4131d.mo17375f();
        int currentItem = this.vp_banner.getCurrentItem();
        int i11 = iMo17375f - 1;
        ViewPager viewPager = this.vp_banner;
        if (iMo17375f > 0 && currentItem >= i11) {
            viewPager.setCurrentItem(0);
        } else if (iMo17375f > 0) {
            viewPager.setCurrentItem(currentItem + 1);
        }
        if (!this.mAutoSwitch) {
            this.mHandler.removeMessages(4000);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 4000;
        this.mHandler.sendMessageDelayed(messageObtain, 4000L);
    }

    private void parseStyle(Section section) {
        try {
            this.isPageCard = AbstractC19055f.m61097a(AbstractC19054e.m61093d(section.style, "card"), false);
            this.mPageItemSpace = AbstractC19052c.m61088b(getContext(), AbstractC19054e.m61093d(section.style, "column-gap"), 0);
            this.mAutoSwitch = AbstractC19055f.m61097a(AbstractC19054e.m61093d(section.style, "autoswitch"), false);
            this.mViewpagerMargin = this.mPageItemSpace * 2;
        } catch (Exception e11) {
            AbstractC15061f.m52609b(TAG, e11, new Object[0]);
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public int calculateItemHeight(int i11) {
        if (this.mLayoutAttributes.m17358d() > 0) {
            return this.mLayoutAttributes.m17358d() - this.mLayoutAttributes.m17363l();
        }
        return -2;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void createChildren(Section section) {
    }

    public C4131d getAdapter() {
        return new C4131d(getContext(), this);
    }

    public AbstractC4125a.b getBannerScrollListener() {
        return null;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void layoutChildrenByAttribute(boolean z11) {
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public ViewGroup onInflateView(LayoutInflater layoutInflater) throws Resources.NotFoundException {
        FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), AbstractC14778e.f43694b, null);
        this.vp_banner = (ViewPager) frameLayout.findViewById(AbstractC14776c.f43691j);
        C4131d adapter = getAdapter();
        this.mAdapter = adapter;
        this.vp_banner.setAdapter(adapter);
        MaterialPagerIndicator materialPagerIndicator = (MaterialPagerIndicator) frameLayout.findViewById(AbstractC14776c.f43682a);
        this.mIndicator = materialPagerIndicator;
        materialPagerIndicator.setOnPageChangeListener(new C4128a());
        return frameLayout;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onMeasureAttribute(C4127c c4127c, boolean z11) throws Resources.NotFoundException {
        parseStyle((Section) this.mArea);
        setBannerAttribute();
        this.mItemHeightParentPermit = calculateItemHeight(0);
    }

    public void onPageSelectChanged(int i11) {
    }

    public void onPageStateChanged(int i11) {
    }

    public void setAutoSwitch(boolean z11) {
        HandlerC4129b handlerC4129b = this.mHandler;
        if (handlerC4129b == null) {
            return;
        }
        if (!z11) {
            handlerC4129b.removeMessages(4000);
        } else {
            if (handlerC4129b.hasMessages(4000)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4000;
            this.mHandler.sendMessageDelayed(messageObtain, 4000L);
        }
    }

    public void setBannerAttribute() throws Resources.NotFoundException {
        if (this.mPageItemSpace > 0) {
            this.vp_banner.setOffscreenPageLimit(2);
        } else {
            this.vp_banner.setOffscreenPageLimit(1);
        }
        this.vp_banner.setPageMargin(this.mPageItemSpace);
        ViewPager viewPager = this.vp_banner;
        int i11 = this.mViewpagerMargin;
        viewPager.setPadding(i11, 0, i11, 0);
        this.vp_banner.setClipChildren(false);
        this.vp_banner.setClipToPadding(false);
        if (this.isPageCard) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.vp_banner.getLayoutParams();
            marginLayoutParams.topMargin = AbstractC19050a.m61076b(getContext(), 2.0f);
            marginLayoutParams.bottomMargin = AbstractC19050a.m61076b(getContext(), 4.0f);
            this.vp_banner.setLayoutParams(marginLayoutParams);
        }
        float f11 = this.hScaleRatio;
        if (f11 >= 1.0f && this.alphaRatio >= 1.0f) {
            getBannerScrollListener();
            this.vp_banner.m13440Q(true, null);
        } else {
            C4126b c4126b = new C4126b(f11, this.alphaRatio, this.vp_banner);
            getBannerScrollListener();
            c4126b.m17350h(null);
            this.vp_banner.m13440Q(true, c4126b);
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void bindDataItSelf(Section section) throws Resources.NotFoundException {
        if (section != null) {
            this.mAdapter.m17383z(section.tiles);
            this.mAdapter.m57584m();
        }
        C4131d c4131d = this.mAdapter;
        if (c4131d == null || c4131d.mo17375f() > 1) {
            C4131d c4131d2 = this.mAdapter;
            if (c4131d2 != null && c4131d2.mo17375f() > 1) {
                this.mIndicator.setVisibility(0);
            }
        } else {
            this.mIndicator.setVisibility(8);
        }
        C4131d c4131d3 = this.mAdapter;
        if (c4131d3 != null) {
            if (c4131d3.mo17375f() <= 1) {
                this.mAutoSwitch = false;
            }
            ViewPager viewPager = this.vp_banner;
            if (viewPager != null) {
                viewPager.setAdapter(this.mAdapter);
                this.mIndicator.setViewPager(this.vp_banner);
            }
        }
        setAutoSwitch(this.mAutoSwitch);
    }

    public BannerSectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mViewpagerMargin = 0;
        this.hScaleRatio = 1.0f;
        this.alphaRatio = 1.0f;
        this.isPageCard = false;
        this.mAutoSwitch = false;
        this.mHandler = new HandlerC4129b(this);
    }

    public BannerSectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mViewpagerMargin = 0;
        this.hScaleRatio = 1.0f;
        this.alphaRatio = 1.0f;
        this.isPageCard = false;
        this.mAutoSwitch = false;
        this.mHandler = new HandlerC4129b(this);
    }
}
