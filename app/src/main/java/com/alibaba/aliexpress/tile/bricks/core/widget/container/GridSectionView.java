package com.alibaba.aliexpress.tile.bricks.core.widget.container;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.gridlayout.widget.GridLayout;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4127c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.foreground.ForegroundGridLayout;
import java.util.Arrays;
import java.util.List;
import p261h8.AbstractC15061f;
import p412m8.AbstractC19052c;
import p412m8.AbstractC19054e;

/* loaded from: classes4.dex */
public class GridSectionView extends BaseSectionView {
    public static final String TAG = BaseSectionView.class.getSimpleName();
    protected ForegroundGridLayout gridLayout;
    protected int mColumn;
    protected int[] mColumnWidth;
    protected C4132a[] mItemIndex;
    protected int mItemSpacing;
    protected int mRow;

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.GridSectionView$a */
    public class C4132a implements Cloneable {

        /* renamed from: a */
        public int f14105a;

        /* renamed from: b */
        public int f14106b;

        public C4132a() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4132a clone() {
            return (C4132a) super.clone();
        }

        /* renamed from: c */
        public C4132a m17385c(C4132a c4132a) {
            try {
                return c4132a.clone();
            } catch (CloneNotSupportedException unused) {
                return GridSectionView.this.new C4132a();
            }
        }
    }

    public GridSectionView(Context context) {
        super(context);
        this.mItemSpacing = 0;
    }

    private int getColumns(Section section) {
        return AbstractC19054e.m61092c(getContext(), section.style);
    }

    private void initColumnWidthArray(@NonNull Section section) {
        List<Area> list = section.tiles;
        if (list == null) {
            return;
        }
        if (this.mColumnWidth == null) {
            this.mColumnWidth = new int[list.size()];
        }
        Arrays.fill(this.mColumnWidth, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        throw new java.lang.RuntimeException("the style columnWidth cannot beyond column");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void parseColumnWidth(com.alibaba.aliexpress.tile.bricks.core.pojo.Section r8) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.tile.bricks.core.widget.container.GridSectionView.parseColumnWidth(com.alibaba.aliexpress.tile.bricks.core.pojo.Section):void");
    }

    private void parseItemIndex(Section section, int[] iArr) {
        this.mItemIndex = new C4132a[iArr.length];
        C4132a c4132a = new C4132a();
        int length = this.mItemIndex.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.mItemIndex[i11] = c4132a.m17385c(c4132a);
        }
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < iArr.length; i14++) {
            C4132a c4132a2 = this.mItemIndex[i14];
            c4132a2.f14105a = i13;
            c4132a2.f14106b = i12;
            i12 += iArr[i14];
            int i15 = this.mColumn;
            if (i12 >= i15) {
                i13++;
                i12 -= i15;
            }
        }
        if (i12 != 0) {
            i13++;
        }
        this.mRow = i13;
    }

    private void parseStyle(Section section) {
        try {
            this.mItemSpacing = AbstractC19052c.m61088b(getContext(), AbstractC19054e.m61093d(section.style, "column-gap"), 0);
            this.mColumn = getColumns((Section) this.mArea);
            T t11 = this.mArea;
            if (((Section) t11).tiles == null) {
                return;
            }
            this.mRow = (((Section) t11).tiles.size() / this.mColumn) + (((Section) this.mArea).tiles.size() % this.mColumn > 0 ? 1 : 0);
            parseColumnWidth(section);
            parseItemIndex(section, this.mColumnWidth);
        } catch (Exception e11) {
            AbstractC15061f.m52609b(TAG, e11, new Object[0]);
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void addChildView(int i11, BaseAreaView baseAreaView, C4127c c4127c) {
        C4132a[] c4132aArr = this.mItemIndex;
        if (c4132aArr == null || this.mColumnWidth == null) {
            return;
        }
        C4132a c4132a = c4132aArr[i11];
        int i12 = c4132a.f14105a;
        int i13 = c4132a.f14106b;
        GridLayout.C2113q c2113qM10142G = GridLayout.m10142G(i12, 1);
        int[] iArr = this.mColumnWidth;
        this.gridLayout.addView(baseAreaView.getHostView(), new GridLayout.C2110n(c2113qM10142G, iArr.length > i11 ? GridLayout.m10142G(i13, iArr[i11]) : GridLayout.m10142G(i13, 1)));
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public int calculateItemWidth(int i11) {
        if (this.mLayoutAttributes.m17359e() <= 0) {
            return -2;
        }
        int iM17359e = this.mLayoutAttributes.m17359e() - this.mLayoutAttributes.m17361h();
        int i12 = this.mItemSpacing;
        int i13 = (int) (((iM17359e - ((r2 - 1) * i12)) / this.mColumn) + 0.5f);
        int[] iArr = this.mColumnWidth;
        if (iArr.length <= i11) {
            return i13;
        }
        int i14 = iArr[i11];
        return (i13 * i14) + ((i14 - 1) * i12);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public boolean checkChildHostShouldRefresh(@NonNull Section section, @NonNull Section section2) {
        return getColumns(section) != getColumns(section2) || super.checkChildHostShouldRefresh(section, section2);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void measureChildAttributes(@NonNull BaseAreaView baseAreaView, int i11, C4127c c4127c, boolean z11) {
        C4132a c4132a = this.mItemIndex[i11];
        int i12 = c4132a.f14105a;
        int i13 = c4132a.f14106b;
        C4127c c4127cM17353r = C4127c.m17353r(c4127c);
        int iCalculateItemWidth = calculateItemWidth(i11);
        JSONObject style = baseAreaView.getArea().getStyle();
        int iGenerateDefaultChildHeight = generateDefaultChildHeight(baseAreaView);
        int iM61096g = AbstractC19054e.m61096g(getContext(), style, "width", iCalculateItemWidth, iCalculateItemWidth);
        int iM61096g2 = AbstractC19054e.m61096g(getContext(), style, "height", iGenerateDefaultChildHeight, iGenerateDefaultChildHeight);
        if (iM61096g != -1 || iCalculateItemWidth <= 0) {
            iCalculateItemWidth = iM61096g;
        }
        setChildAttributeMargin(c4127cM17353r, i11, i12, i13);
        float fM61094e = AbstractC19054e.m61094e(style, "aspect-ratio", Float.NaN);
        if (!Float.isNaN(fM61094e) && iM61096g2 == -2) {
            iM61096g2 = (int) ((iCalculateItemWidth / fM61094e) + 0.5f);
        }
        c4127cM17353r.m17369w(iCalculateItemWidth);
        c4127cM17353r.m17371y(iCalculateItemWidth);
        c4127cM17353r.m17368v(iM61096g2);
        c4127cM17353r.m17370x(iM61096g2);
        C4127c.m17355u(c4127cM17353r, baseAreaView, style);
        super.measureChildAttributes(baseAreaView, i11, c4127cM17353r, z11);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public ViewGroup onInflateView(LayoutInflater layoutInflater) {
        ForegroundGridLayout foregroundGridLayout = new ForegroundGridLayout(getContext());
        this.gridLayout = foregroundGridLayout;
        foregroundGridLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.gridLayout.setAlignmentMode(0);
        this.gridLayout.setBackgroundColor(0);
        this.gridLayout.setClipToPadding(false);
        return this.gridLayout;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onMeasureAttribute(C4127c c4127c, boolean z11) {
        parseStyle((Section) this.mArea);
        if (this.gridLayout.getChildCount() > 0 && (this.gridLayout.getColumnCount() != this.mColumn || this.gridLayout.getRowCount() != this.mRow)) {
            this.gridLayout.removeAllViews();
        }
        this.gridLayout.setRowCount(this.mRow);
        this.gridLayout.setColumnCount(this.mColumn);
        super.onMeasureAttribute(c4127c, z11);
    }

    public void setChildAttributeMargin(C4127c c4127c, int i11, int i12, int i13) {
        int i14 = this.mColumn;
        if (i14 > 1) {
            int i15 = (this.mColumnWidth[i11] + i13) - 1;
            if (i15 >= i14) {
                i15 = i14 - 1;
            }
            if (i13 == 0) {
                c4127c.f14088f = 0;
            } else if (i13 == i14 - 1) {
                c4127c.f14088f = 0;
                c4127c.f14089g = 0;
            } else if (i13 > 0 && i13 < i14 - 1) {
                c4127c.f14088f = 0;
                c4127c.f14089g = this.mItemSpacing;
            }
            if (i15 == i14 - 1) {
                c4127c.f14089g = 0;
            } else {
                c4127c.f14089g = this.mItemSpacing;
            }
        }
        int i16 = this.mRow;
        if (i16 > 1) {
            if (i12 == 0) {
                c4127c.f14091i = this.mItemSpacing;
                c4127c.f14090h = 0;
            } else if (i12 == i16 - 1) {
                c4127c.f14090h = 0;
                c4127c.f14091i = 0;
            } else {
                if (i12 <= 0 || i12 >= i16 - 1 || i16 <= 1) {
                    return;
                }
                c4127c.f14090h = 0;
                c4127c.f14091i = this.mItemSpacing;
            }
        }
    }

    public GridSectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItemSpacing = 0;
    }

    public GridSectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mItemSpacing = 0;
    }
}
