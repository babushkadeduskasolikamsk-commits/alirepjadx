package com.aliexpress.aer.module.reviews.gallery.p080ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import androidx.view.ComponentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p176e3.C14124c;
import p271hi.AbstractC15139c;
import p563rq.AbstractC20856a;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b8\b\u0000\u0018\u0000 *2\u00020\u0001:\b\u008d\u0001\u008e\u0001[\u0016XTB\u001f\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b&\u0010\u0018J7\u0010,\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020(H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020(H\u0014¢\u0006\u0004\b0\u00101J/\u00106\u001a\u00020\n2\u0006\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020(H\u0014¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u00152\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00152\u0006\u0010<\u001a\u000208H\u0016¢\u0006\u0004\b=\u0010;J\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0015¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0015¢\u0006\u0004\bB\u0010AJ\u000f\u0010C\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010?J\u000f\u0010D\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010?J\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0001H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0015H\u0002¢\u0006\u0004\bH\u0010AJ\u000f\u0010I\u001a\u00020\u0015H\u0002¢\u0006\u0004\bI\u0010AJ\u000f\u0010J\u001a\u00020\nH\u0002¢\u0006\u0004\bJ\u0010?J\u001f\u0010M\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u0011H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020(H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\n2\u0006\u0010R\u001a\u00020(H\u0002¢\u0006\u0004\bS\u0010QR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010VR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0016\u0010a\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010PR\u0016\u0010c\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010PR\u0016\u0010d\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010PR\u0016\u0010f\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010PR\"\u0010k\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010F\u001a\u0004\bh\u0010i\"\u0004\bj\u0010\u0014R\"\u0010o\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010F\u001a\u0004\bm\u0010i\"\u0004\bn\u0010\u0014R\"\u0010r\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010F\u001a\u0004\bp\u0010i\"\u0004\bq\u0010\u0014R\"\u0010v\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010F\u001a\u0004\bt\u0010i\"\u0004\bu\u0010\u0014R\"\u0010z\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010F\u001a\u0004\bx\u0010i\"\u0004\by\u0010\u0014R\"\u0010~\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010F\u001a\u0004\b|\u0010i\"\u0004\b}\u0010\u0014R\u0018\u0010\u0081\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0083\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010FR\u0018\u0010\u0084\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b+\u0010\u0080\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00020(8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0016\u0010\u008c\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010A¨\u0006\u008f\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$DragEdge;", "dragEdge", "", "setDragEdge", "(Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$DragEdge;)V", "Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$DragDirectMode;", "dragDirectMode", "setDragDirectMode", "(Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$DragDirectMode;)V", "", "offset", "setFinishAnchor", "(F)V", "", "b", "setEnableFlingBack", "(Z)V", "Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$c;", "listener", "setOnPullToBackListener", "(Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$c;)V", "setOnSwipeBackListener", "Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$b;", "onFinishListener", "setOnFinishListener", "(Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$b;)V", "Landroid/view/View;", "view", "setScrollChild", "(Landroid/view/View;)V", "setEnablePullToBack", "changed", "", "l", "t", "r", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "event", "onTouchEvent", "computeScroll", "()V", "B", "()Z", "y", "C", "E", "viewGroup", "F", "(Landroid/view/ViewGroup;)V", "A", "z", "G", "xvel", "yvel", "x", "(FF)Z", "finalLeft", "I", "(I)V", "finalTop", "J", "a", "Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$DragDirectMode;", "Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$DragEdge;", "Le3/c;", "c", "Le3/c;", "viewDragHelper", "d", "Landroid/view/View;", "target", "e", "scrollChild", "f", "verticalDragRange", "g", "horizontalDragRange", "draggingState", "i", "draggingOffset", "j", "getLastY", "()F", "setLastY", "lastY", "k", "getNewY", "setNewY", "newY", "getOffsetY", "setOffsetY", "offsetY", "m", "getLastX", "setLastX", "lastX", "n", "getNewX", "setNewX", "newX", "o", "getOffsetX", "setOffsetX", "offsetX", "p", "Z", "enablePullToBack", "q", "finishAnchor", "enableFlingBack", "s", "Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$c;", "swipeBackListener", "getDragRange", "()I", "dragRange", "H", "isDraggingOrSettling", "DragDirectMode", "DragEdge", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSwipeBackLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeBackLayout.kt\ncom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,469:1\n1#2:470\n*E\n"})
/* loaded from: classes4.dex */
public final class SwipeBackLayout extends ViewGroup {

    /* renamed from: a, reason: from kotlin metadata */
    public DragDirectMode dragDirectMode;

    /* renamed from: b, reason: from kotlin metadata */
    public DragEdge dragEdge;

    /* renamed from: c, reason: from kotlin metadata */
    public C14124c viewDragHelper;

    /* renamed from: d, reason: from kotlin metadata */
    public View target;

    /* renamed from: e, reason: from kotlin metadata */
    public View scrollChild;

    /* renamed from: f, reason: from kotlin metadata */
    public int verticalDragRange;

    /* renamed from: g, reason: from kotlin metadata */
    public int horizontalDragRange;

    /* renamed from: h, reason: from kotlin metadata */
    public int draggingState;

    /* renamed from: i, reason: from kotlin metadata */
    public int draggingOffset;

    /* renamed from: j, reason: from kotlin metadata */
    public float lastY;

    /* renamed from: k, reason: from kotlin metadata */
    public float newY;

    /* renamed from: l, reason: from kotlin metadata */
    public float offsetY;

    /* renamed from: m, reason: from kotlin metadata */
    public float lastX;

    /* renamed from: n, reason: from kotlin metadata */
    public float newX;

    /* renamed from: o, reason: from kotlin metadata */
    public float offsetX;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean enablePullToBack;

    /* renamed from: q, reason: from kotlin metadata */
    public float finishAnchor;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean enableFlingBack;

    /* renamed from: s, reason: from kotlin metadata */
    public InterfaceC7072c swipeBackListener;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$DragDirectMode;", "", "<init>", "(Ljava/lang/String;I)V", "EDGE", "VERTICAL", "HORIZONTAL", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class DragDirectMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DragDirectMode[] $VALUES;
        public static final DragDirectMode EDGE = new DragDirectMode("EDGE", 0);
        public static final DragDirectMode VERTICAL = new DragDirectMode("VERTICAL", 1);
        public static final DragDirectMode HORIZONTAL = new DragDirectMode("HORIZONTAL", 2);

        private static final /* synthetic */ DragDirectMode[] $values() {
            return new DragDirectMode[]{EDGE, VERTICAL, HORIZONTAL};
        }

        static {
            DragDirectMode[] dragDirectModeArr$values = $values();
            $VALUES = dragDirectModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(dragDirectModeArr$values);
        }

        private DragDirectMode(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<DragDirectMode> getEntries() {
            return $ENTRIES;
        }

        public static DragDirectMode valueOf(String str) {
            return (DragDirectMode) Enum.valueOf(DragDirectMode.class, str);
        }

        public static DragDirectMode[] values() {
            return (DragDirectMode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/SwipeBackLayout$DragEdge;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "TOP", "RIGHT", "BOTTOM", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class DragEdge {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DragEdge[] $VALUES;
        public static final DragEdge LEFT = new DragEdge("LEFT", 0);
        public static final DragEdge TOP = new DragEdge("TOP", 1);
        public static final DragEdge RIGHT = new DragEdge("RIGHT", 2);
        public static final DragEdge BOTTOM = new DragEdge("BOTTOM", 3);

        private static final /* synthetic */ DragEdge[] $values() {
            return new DragEdge[]{LEFT, TOP, RIGHT, BOTTOM};
        }

        static {
            DragEdge[] dragEdgeArr$values = $values();
            $VALUES = dragEdgeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(dragEdgeArr$values);
        }

        private DragEdge(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<DragEdge> getEntries() {
            return $ENTRIES;
        }

        public static DragEdge valueOf(String str) {
            return (DragEdge) Enum.valueOf(DragEdge.class, str);
        }

        public static DragEdge[] values() {
            return (DragEdge[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.SwipeBackLayout$b */
    public interface InterfaceC7071b {
        /* renamed from: a */
        void mo27056a();
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.SwipeBackLayout$c */
    public interface InterfaceC7072c {
        /* renamed from: a */
        void mo27016a(float f11, float f12);
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.SwipeBackLayout$e */
    public /* synthetic */ class C7074e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22291a;

        static {
            int[] iArr = new int[DragEdge.values().length];
            try {
                iArr[DragEdge.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DragEdge.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DragEdge.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DragEdge.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f22291a = iArr;
        }
    }

    @JvmOverloads
    public SwipeBackLayout(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dragDirectMode = DragDirectMode.EDGE;
        this.dragEdge = DragEdge.TOP;
        this.enablePullToBack = true;
        this.enableFlingBack = true;
        C14124c c14124cM49953o = C14124c.m49953o(this, 0.1f, new C7073d());
        Intrinsics.checkNotNullExpressionValue(c14124cM49953o, "create(...)");
        this.viewDragHelper = c14124cM49953o;
        m27046C();
    }

    /* renamed from: D */
    public static final boolean m27020D(SwipeBackLayout swipeBackLayout, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            swipeBackLayout.lastY = motionEvent.getRawY();
            swipeBackLayout.lastX = motionEvent.getRawX();
        } else if (motionEvent.getAction() == 2) {
            swipeBackLayout.newY = motionEvent.getRawY();
            swipeBackLayout.lastX = motionEvent.getRawX();
            swipeBackLayout.offsetY = Math.abs(swipeBackLayout.newY - swipeBackLayout.lastY);
            swipeBackLayout.lastY = swipeBackLayout.newY;
            swipeBackLayout.offsetX = Math.abs(swipeBackLayout.newX - swipeBackLayout.lastX);
            swipeBackLayout.lastX = swipeBackLayout.newX;
            int i11 = C7074e.f22291a[swipeBackLayout.dragEdge.ordinal()];
            if (i11 == 1 || i11 == 2) {
                swipeBackLayout.setEnablePullToBack(swipeBackLayout.offsetY > swipeBackLayout.offsetX);
                swipeBackLayout.setEnablePullToBack(swipeBackLayout.offsetY < swipeBackLayout.offsetX);
            } else {
                if (i11 != 3 && i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                swipeBackLayout.setEnablePullToBack(swipeBackLayout.offsetY < swipeBackLayout.offsetX);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDragRange() {
        int i11 = C7074e.f22291a[this.dragEdge.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return this.verticalDragRange;
        }
        if (i11 == 3 || i11 == 4) {
            return this.horizontalDragRange;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: A */
    public final boolean m27044A() {
        return ViewCompat.m7262f(this.scrollChild, -1);
    }

    /* renamed from: B */
    public final boolean m27045B() {
        return ViewCompat.m7265g(this.scrollChild, -1);
    }

    /* renamed from: C */
    public final void m27046C() {
        setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.e0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SwipeBackLayout.m27020D(this.f22318a, view, motionEvent);
            }
        });
    }

    /* renamed from: E */
    public final void m27047E() {
        if (this.target == null) {
            if (getChildCount() > 1) {
                throw new IllegalStateException("SwipeBackLayout must contains only one direct child");
            }
            View childAt = getChildAt(0);
            this.target = childAt;
            if (this.scrollChild != null || childAt == null) {
                return;
            }
            if (!(childAt instanceof ViewGroup)) {
                this.scrollChild = childAt;
            } else {
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                m27048F((ViewGroup) childAt);
            }
        }
    }

    /* renamed from: F */
    public final void m27048F(ViewGroup viewGroup) {
        View childAt = viewGroup.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) childAt;
        this.scrollChild = viewGroup2;
        if (viewGroup2.getChildCount() > 0) {
            int childCount = viewGroup2.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt2 = viewGroup2.getChildAt(i11);
                if ((childAt2 instanceof ScrollView) || (childAt2 instanceof ViewPager2) || (childAt2 instanceof WebView)) {
                    this.scrollChild = childAt2;
                    return;
                }
            }
        }
    }

    /* renamed from: G */
    public final void m27049G() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityM52870a = AbstractC15139c.m52870a(context);
        if (activityM52870a == null) {
            return;
        }
        ComponentActivity componentActivity = (ComponentActivity) activityM52870a;
        componentActivity.mo1132N0().m1175l();
        if (componentActivity.isFinishing()) {
            activityM52870a.overridePendingTransition(0, AbstractC20856a.f61718e);
        }
    }

    /* renamed from: H */
    public final boolean m27050H() {
        int i11 = this.draggingState;
        return i11 == 1 || i11 == 2;
    }

    /* renamed from: I */
    public final void m27051I(int finalLeft) {
        if (this.viewDragHelper.m49970P(finalLeft, 0)) {
            ViewCompat.m7284p0(this);
        }
    }

    /* renamed from: J */
    public final void m27052J(int finalTop) {
        if (this.viewDragHelper.m49970P(0, finalTop)) {
            ViewCompat.m7284p0(this);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.viewDragHelper.m49987n(true)) {
            ViewCompat.m7284p0(this);
        }
    }

    public final float getLastX() {
        return this.lastX;
    }

    public final float getLastY() {
        return this.lastY;
    }

    public final float getNewX() {
        return this.newX;
    }

    public final float getNewY() {
        return this.newY;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        boolean zM49971Q;
        Intrinsics.checkNotNullParameter(ev2, "ev");
        m27047E();
        if (isEnabled()) {
            zM49971Q = this.viewDragHelper.m49971Q(ev2);
        } else {
            this.viewDragHelper.m49975b();
            zM49971Q = false;
        }
        return !zM49971Q ? super.onInterceptTouchEvent(ev2) : zM49971Q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        View childAt = getChildAt(0);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        int paddingLeft2 = getPaddingLeft();
        int paddingTop2 = getPaddingTop();
        childAt.layout(paddingLeft2, paddingTop2, paddingLeft + paddingLeft2, paddingTop + paddingTop2);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getChildCount() > 1) {
            throw new IllegalStateException("SwipeBackLayout must contains only one direct child.");
        }
        if (getChildCount() > 0) {
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), UCCore.VERIFY_POLICY_QUICK));
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        float f11;
        int i11;
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.verticalDragRange = h11;
        this.horizontalDragRange = w11;
        int i12 = C7074e.f22291a[this.dragEdge.ordinal()];
        if (i12 == 1 || i12 == 2) {
            f11 = this.finishAnchor;
            if (f11 <= 0.0f) {
                i11 = this.verticalDragRange;
                f11 = i11 * 0.5f;
            }
        } else {
            if (i12 != 3 && i12 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            f11 = this.finishAnchor;
            if (f11 <= 0.0f) {
                i11 = this.horizontalDragRange;
                f11 = i11 * 0.5f;
            }
        }
        this.finishAnchor = f11;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.viewDragHelper.m49961G(event);
        return true;
    }

    public final void setDragDirectMode(@NotNull DragDirectMode dragDirectMode) {
        Intrinsics.checkNotNullParameter(dragDirectMode, "dragDirectMode");
        this.dragDirectMode = dragDirectMode;
        if (dragDirectMode == DragDirectMode.VERTICAL) {
            this.dragEdge = DragEdge.TOP;
        } else if (dragDirectMode == DragDirectMode.HORIZONTAL) {
            this.dragEdge = DragEdge.LEFT;
        }
    }

    public final void setDragEdge(@NotNull DragEdge dragEdge) {
        Intrinsics.checkNotNullParameter(dragEdge, "dragEdge");
        this.dragEdge = dragEdge;
    }

    public final void setEnableFlingBack(boolean b11) {
        this.enableFlingBack = b11;
    }

    public final void setEnablePullToBack(boolean b11) {
        this.enablePullToBack = b11;
    }

    public final void setFinishAnchor(float offset) {
        this.finishAnchor = offset;
    }

    public final void setLastX(float f11) {
        this.lastX = f11;
    }

    public final void setLastY(float f11) {
        this.lastY = f11;
    }

    public final void setNewX(float f11) {
        this.newX = f11;
    }

    public final void setNewY(float f11) {
        this.newY = f11;
    }

    public final void setOffsetX(float f11) {
        this.offsetX = f11;
    }

    public final void setOffsetY(float f11) {
        this.offsetY = f11;
    }

    public final void setOnFinishListener(@NotNull InterfaceC7071b onFinishListener) {
        Intrinsics.checkNotNullParameter(onFinishListener, "onFinishListener");
        C14124c c14124cM49953o = C14124c.m49953o(this, 1.0f, new C7073d(this, onFinishListener));
        Intrinsics.checkNotNullExpressionValue(c14124cM49953o, "create(...)");
        this.viewDragHelper = c14124cM49953o;
    }

    @Deprecated(message = "")
    public final void setOnPullToBackListener(@Nullable InterfaceC7072c listener) {
        this.swipeBackListener = listener;
    }

    public final void setOnSwipeBackListener(@Nullable InterfaceC7072c listener) {
        this.swipeBackListener = listener;
    }

    public final void setScrollChild(@Nullable View view) {
        this.scrollChild = view;
    }

    /* renamed from: x */
    public final boolean m27053x(float xvel, float yvel) {
        int i11 = C7074e.f22291a[this.dragEdge.ordinal()];
        if (i11 == 1 || i11 == 2) {
            if (Math.abs(yvel) > Math.abs(xvel) && Math.abs(yvel) > 2000.0d) {
                if (this.dragEdge == DragEdge.TOP) {
                    return !m27045B();
                }
                if (!m27054y()) {
                    return true;
                }
            }
        } else {
            if (i11 != 3 && i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (Math.abs(xvel) > Math.abs(yvel) && Math.abs(xvel) > 2000.0d) {
                return this.dragEdge == DragEdge.LEFT ? !m27055z() : !m27044A();
            }
        }
        return false;
    }

    /* renamed from: y */
    public final boolean m27054y() {
        return ViewCompat.m7265g(this.scrollChild, 1);
    }

    /* renamed from: z */
    public final boolean m27055z() {
        return ViewCompat.m7262f(this.scrollChild, 1);
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.SwipeBackLayout$d */
    public final class C7073d extends C14124c.c {

        /* renamed from: a */
        public InterfaceC7071b f22287a;

        /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.SwipeBackLayout$d$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f22289a;

            static {
                int[] iArr = new int[DragEdge.values().length];
                try {
                    iArr[DragEdge.TOP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DragEdge.BOTTOM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DragEdge.LEFT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DragEdge.RIGHT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f22289a = iArr;
            }
        }

        /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.SwipeBackLayout$d$b */
        public static final class b implements InterfaceC7071b {

            /* renamed from: a */
            public final /* synthetic */ SwipeBackLayout f22290a;

            public b(SwipeBackLayout swipeBackLayout) {
                this.f22290a = swipeBackLayout;
            }

            @Override // com.aliexpress.aer.module.reviews.gallery.p080ui.SwipeBackLayout.InterfaceC7071b
            /* renamed from: a */
            public void mo27056a() {
                this.f22290a.m27049G();
            }
        }

        public C7073d() {
            this.f22287a = new b(SwipeBackLayout.this);
        }

        @Override // p176e3.C14124c.c
        /* renamed from: a */
        public int mo9155a(View child, int i11, int i12) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (SwipeBackLayout.this.dragDirectMode == DragDirectMode.HORIZONTAL) {
                if (!SwipeBackLayout.this.m27044A() && i11 > 0) {
                    SwipeBackLayout.this.dragEdge = DragEdge.LEFT;
                } else if (!SwipeBackLayout.this.m27055z() && i11 < 0) {
                    SwipeBackLayout.this.dragEdge = DragEdge.RIGHT;
                }
            }
            if (SwipeBackLayout.this.dragEdge == DragEdge.LEFT && !SwipeBackLayout.this.m27044A() && i11 > 0) {
                int paddingLeft = SwipeBackLayout.this.getPaddingLeft();
                return Math.min(Math.max(i11, paddingLeft), SwipeBackLayout.this.horizontalDragRange);
            }
            if (SwipeBackLayout.this.dragEdge != DragEdge.RIGHT || SwipeBackLayout.this.m27055z() || i11 >= 0) {
                return 0;
            }
            int i13 = -SwipeBackLayout.this.horizontalDragRange;
            return Math.min(Math.max(i11, i13), SwipeBackLayout.this.getPaddingLeft());
        }

        @Override // p176e3.C14124c.c
        /* renamed from: b */
        public int mo9156b(View child, int i11, int i12) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (SwipeBackLayout.this.dragDirectMode == DragDirectMode.VERTICAL) {
                if (!SwipeBackLayout.this.m27045B() && i11 > 0) {
                    SwipeBackLayout.this.dragEdge = DragEdge.TOP;
                } else if (!SwipeBackLayout.this.m27054y() && i11 < 0) {
                    SwipeBackLayout.this.dragEdge = DragEdge.BOTTOM;
                }
            }
            if (SwipeBackLayout.this.dragEdge == DragEdge.TOP && !SwipeBackLayout.this.m27045B() && i11 > 0) {
                int paddingTop = SwipeBackLayout.this.getPaddingTop();
                return Math.min(Math.max(i11, paddingTop), SwipeBackLayout.this.verticalDragRange);
            }
            if (SwipeBackLayout.this.dragEdge != DragEdge.BOTTOM || SwipeBackLayout.this.m27054y() || i11 >= 0) {
                return 0;
            }
            int i13 = -SwipeBackLayout.this.verticalDragRange;
            return Math.min(Math.max(i11, i13), SwipeBackLayout.this.getPaddingTop());
        }

        @Override // p176e3.C14124c.c
        /* renamed from: d */
        public int mo9157d(View child) {
            Intrinsics.checkNotNullParameter(child, "child");
            return SwipeBackLayout.this.horizontalDragRange;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: e */
        public int mo18080e(View child) {
            Intrinsics.checkNotNullParameter(child, "child");
            return SwipeBackLayout.this.verticalDragRange;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: j */
        public void mo9162j(int i11) {
            if (i11 == SwipeBackLayout.this.draggingState) {
                return;
            }
            if (SwipeBackLayout.this.m27050H() && i11 == 0 && SwipeBackLayout.this.draggingOffset == SwipeBackLayout.this.getDragRange()) {
                this.f22287a.mo27056a();
            }
            SwipeBackLayout.this.draggingState = i11;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: k */
        public void mo9163k(View changedView, int i11, int i12, int i13, int i14) {
            Intrinsics.checkNotNullParameter(changedView, "changedView");
            int i15 = a.f22289a[SwipeBackLayout.this.dragEdge.ordinal()];
            if (i15 == 1 || i15 == 2) {
                SwipeBackLayout.this.draggingOffset = Math.abs(i12);
            } else {
                if (i15 != 3 && i15 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                SwipeBackLayout.this.draggingOffset = Math.abs(i11);
            }
            float f11 = SwipeBackLayout.this.draggingOffset / SwipeBackLayout.this.finishAnchor;
            if (f11 >= 1.0f) {
                f11 = 1.0f;
            }
            float dragRange = SwipeBackLayout.this.draggingOffset / SwipeBackLayout.this.getDragRange();
            float f12 = dragRange < 1.0f ? dragRange : 1.0f;
            if (SwipeBackLayout.this.swipeBackListener != null) {
                InterfaceC7072c interfaceC7072c = SwipeBackLayout.this.swipeBackListener;
                Intrinsics.checkNotNull(interfaceC7072c);
                interfaceC7072c.mo27016a(f11, f12);
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: l */
        public void mo9164l(View releasedChild, float f11, float f12) {
            Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
            if (SwipeBackLayout.this.draggingOffset == 0 || SwipeBackLayout.this.draggingOffset == SwipeBackLayout.this.getDragRange()) {
                return;
            }
            boolean zM27057n = m27057n(f11, f12);
            int i11 = a.f22289a[SwipeBackLayout.this.dragEdge.ordinal()];
            if (i11 == 1) {
                SwipeBackLayout.this.m27052J(zM27057n ? SwipeBackLayout.this.verticalDragRange : 0);
                return;
            }
            if (i11 == 2) {
                SwipeBackLayout.this.m27052J(zM27057n ? -SwipeBackLayout.this.verticalDragRange : 0);
            } else if (i11 == 3) {
                SwipeBackLayout.this.m27051I(zM27057n ? SwipeBackLayout.this.horizontalDragRange : 0);
            } else {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                SwipeBackLayout.this.m27051I(zM27057n ? -SwipeBackLayout.this.horizontalDragRange : 0);
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: m */
        public boolean mo9165m(View child, int i11) {
            Intrinsics.checkNotNullParameter(child, "child");
            return child == SwipeBackLayout.this.target && SwipeBackLayout.this.enablePullToBack;
        }

        /* renamed from: n */
        public final boolean m27057n(float f11, float f12) {
            if (SwipeBackLayout.this.enableFlingBack && SwipeBackLayout.this.m27053x(f11, f12)) {
                return !SwipeBackLayout.this.m27045B();
            }
            if (SwipeBackLayout.this.draggingOffset >= SwipeBackLayout.this.finishAnchor) {
                return true;
            }
            int unused = SwipeBackLayout.this.draggingOffset;
            float unused2 = SwipeBackLayout.this.finishAnchor;
            return false;
        }

        public C7073d(SwipeBackLayout swipeBackLayout, InterfaceC7071b onFinishListener) {
            Intrinsics.checkNotNullParameter(onFinishListener, "onFinishListener");
            SwipeBackLayout.this = swipeBackLayout;
            new b(swipeBackLayout);
            this.f22287a = onFinishListener;
        }
    }
}
