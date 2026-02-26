package p007a3;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p007a3.InterfaceC0082b0;
import p421n2.AbstractC19339c;

/* renamed from: a3.y */
/* loaded from: classes.dex */
public class C0105y {

    /* renamed from: d */
    public static int f149d;

    /* renamed from: a */
    public final AccessibilityNodeInfo f150a;

    /* renamed from: b */
    public int f151b = -1;

    /* renamed from: c */
    public int f152c = -1;

    /* renamed from: a3.y$a */
    public static class a {

        /* renamed from: A */
        public static final a f153A;

        /* renamed from: B */
        public static final a f154B;

        /* renamed from: C */
        public static final a f155C;

        /* renamed from: D */
        public static final a f156D;

        /* renamed from: E */
        public static final a f157E;

        /* renamed from: F */
        public static final a f158F;

        /* renamed from: G */
        public static final a f159G;

        /* renamed from: H */
        public static final a f160H;

        /* renamed from: I */
        public static final a f161I;

        /* renamed from: J */
        public static final a f162J;

        /* renamed from: K */
        public static final a f163K;

        /* renamed from: L */
        public static final a f164L;

        /* renamed from: M */
        public static final a f165M;

        /* renamed from: N */
        public static final a f166N;

        /* renamed from: O */
        public static final a f167O;

        /* renamed from: P */
        public static final a f168P;

        /* renamed from: Q */
        public static final a f169Q;

        /* renamed from: R */
        public static final a f170R;

        /* renamed from: S */
        public static final a f171S;

        /* renamed from: T */
        public static final a f172T;

        /* renamed from: U */
        public static final a f173U;

        /* renamed from: V */
        public static final a f174V;

        /* renamed from: e */
        public static final a f175e = new a(1, null);

        /* renamed from: f */
        public static final a f176f = new a(2, null);

        /* renamed from: g */
        public static final a f177g = new a(4, null);

        /* renamed from: h */
        public static final a f178h = new a(8, null);

        /* renamed from: i */
        public static final a f179i = new a(16, null);

        /* renamed from: j */
        public static final a f180j = new a(32, null);

        /* renamed from: k */
        public static final a f181k = new a(64, null);

        /* renamed from: l */
        public static final a f182l = new a(128, null);

        /* renamed from: m */
        public static final a f183m = new a(256, (CharSequence) null, InterfaceC0082b0.b.class);

        /* renamed from: n */
        public static final a f184n = new a(512, (CharSequence) null, InterfaceC0082b0.b.class);

        /* renamed from: o */
        public static final a f185o = new a(1024, (CharSequence) null, InterfaceC0082b0.c.class);

        /* renamed from: p */
        public static final a f186p = new a(2048, (CharSequence) null, InterfaceC0082b0.c.class);

        /* renamed from: q */
        public static final a f187q = new a(4096, null);

        /* renamed from: r */
        public static final a f188r = new a(8192, null);

        /* renamed from: s */
        public static final a f189s = new a(16384, null);

        /* renamed from: t */
        public static final a f190t = new a(32768, null);

        /* renamed from: u */
        public static final a f191u = new a(65536, null);

        /* renamed from: v */
        public static final a f192v = new a(131072, (CharSequence) null, InterfaceC0082b0.g.class);

        /* renamed from: w */
        public static final a f193w = new a(262144, null);

        /* renamed from: x */
        public static final a f194x = new a(524288, null);

        /* renamed from: y */
        public static final a f195y = new a(UCCore.VERIFY_POLICY_WITH_MD5, null);

        /* renamed from: z */
        public static final a f196z = new a(UCCore.VERIFY_POLICY_WITH_SHA1, (CharSequence) null, InterfaceC0082b0.h.class);

        /* renamed from: a */
        public final Object f197a;

        /* renamed from: b */
        public final int f198b;

        /* renamed from: c */
        public final Class f199c;

        /* renamed from: d */
        public final InterfaceC0082b0 f200d;

        static {
            int i11 = Build.VERSION.SDK_INT;
            f153A = new a(i11 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, R.id.accessibilityActionShowOnScreen, null, null, null);
            f154B = new a(i11 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, R.id.accessibilityActionScrollToPosition, null, null, InterfaceC0082b0.e.class);
            f155C = new a(i11 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, R.id.accessibilityActionScrollUp, null, null, null);
            f156D = new a(i11 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, R.id.accessibilityActionScrollLeft, null, null, null);
            f157E = new a(i11 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, R.id.accessibilityActionScrollDown, null, null, null);
            f158F = new a(i11 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, R.id.accessibilityActionScrollRight, null, null, null);
            f159G = new a(i11 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f160H = new a(i11 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f161I = new a(i11 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f162J = new a(i11 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f163K = new a(i11 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, R.id.accessibilityActionContextClick, null, null, null);
            f164L = new a(i11 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, InterfaceC0082b0.f.class);
            f165M = new a(i11 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, InterfaceC0082b0.d.class);
            f166N = new a(i11 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f167O = new a(i11 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f168P = new a(i11 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f169Q = new a(i11 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f170R = new a(i11 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f171S = new a(i11 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f172T = new a(i11 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f173U = new a(i11 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f174V = new a(i11 >= 34 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i11, CharSequence charSequence) {
            this(null, i11, charSequence, null, null);
        }

        /* renamed from: a */
        public a m353a(CharSequence charSequence, InterfaceC0082b0 interfaceC0082b0) {
            return new a(null, this.f198b, charSequence, interfaceC0082b0, this.f199c);
        }

        /* renamed from: b */
        public int m354b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f197a).getId();
        }

        /* renamed from: c */
        public CharSequence m355c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f197a).getLabel();
        }

        /* renamed from: d */
        public boolean m356d(View view, Bundle bundle) {
            if (this.f200d == null) {
                return false;
            }
            Class cls = this.f199c;
            if (cls != null) {
                try {
                    AbstractC0272a.m854a(cls.getDeclaredConstructor(null).newInstance(null));
                    throw null;
                } catch (Exception e11) {
                    Class cls2 = this.f199c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e11);
                }
            }
            return this.f200d.mo229a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f197a;
            return obj2 == null ? aVar.f197a == null : obj2.equals(aVar.f197a);
        }

        public int hashCode() {
            Object obj = this.f197a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strM256j = C0105y.m256j(this.f198b);
            if (strM256j.equals("ACTION_UNKNOWN") && m355c() != null) {
                strM256j = m355c().toString();
            }
            sb2.append(strM256j);
            return sb2.toString();
        }

        public a(int i11, CharSequence charSequence, InterfaceC0082b0 interfaceC0082b0) {
            this(null, i11, charSequence, interfaceC0082b0, null);
        }

        public a(Object obj) {
            this(obj, 0, null, null, null);
        }

        public a(int i11, CharSequence charSequence, Class cls) {
            this(null, i11, charSequence, null, cls);
        }

        public a(Object obj, int i11, CharSequence charSequence, InterfaceC0082b0 interfaceC0082b0, Class cls) {
            this.f198b = i11;
            this.f200d = interfaceC0082b0;
            if (obj == null) {
                this.f197a = new AccessibilityNodeInfo.AccessibilityAction(i11, charSequence);
            } else {
                this.f197a = obj;
            }
            this.f199c = cls;
        }
    }

    /* renamed from: a3.y$b */
    public static class b {
        /* renamed from: a */
        public static Bundle m357a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtras();
        }
    }

    /* renamed from: a3.y$c */
    public static class c {
        /* renamed from: a */
        public static CharSequence m358a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        /* renamed from: b */
        public static void m359b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* renamed from: a3.y$d */
    /* loaded from: classes3.dex */
    public static class d {
        /* renamed from: a */
        public static String m360a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        /* renamed from: b */
        public static boolean m361b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* renamed from: a3.y$e */
    /* loaded from: classes3.dex */
    public static class e {
        /* renamed from: a */
        public static void m362a(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        /* renamed from: b */
        public static CharSequence m363b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        /* renamed from: c */
        public static boolean m364c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    /* renamed from: a3.y$f */
    public static class f {

        /* renamed from: a */
        public final Object f201a;

        public f(Object obj) {
            this.f201a = obj;
        }

        /* renamed from: a */
        public static f m365a(int i11, int i12, boolean z11) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i11, i12, z11));
        }

        /* renamed from: b */
        public static f m366b(int i11, int i12, boolean z11, int i13) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i11, i12, z11, i13));
        }
    }

    /* renamed from: a3.y$g */
    public static class g {

        /* renamed from: a */
        public final Object f202a;

        public g(Object obj) {
            this.f202a = obj;
        }

        /* renamed from: a */
        public static g m367a(int i11, int i12, int i13, int i14, boolean z11, boolean z12) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i11, i12, i13, i14, z11, z12));
        }
    }

    /* renamed from: a3.y$h */
    /* loaded from: classes3.dex */
    public static class h {

        /* renamed from: a */
        public final Object f203a;

        public h(Object obj) {
            this.f203a = obj;
        }

        /* renamed from: a */
        public static h m368a(int i11, float f11, float f12, float f13) {
            return new h(AccessibilityNodeInfo.RangeInfo.obtain(i11, f11, f12, f13));
        }
    }

    public C0105y(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f150a = accessibilityNodeInfo;
    }

    /* renamed from: W0 */
    public static C0105y m252W0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C0105y(accessibilityNodeInfo);
    }

    /* renamed from: a0 */
    public static C0105y m253a0() {
        return m252W0(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: b0 */
    public static C0105y m254b0(C0105y c0105y) {
        return m252W0(AccessibilityNodeInfo.obtain(c0105y.f150a));
    }

    /* renamed from: c0 */
    public static C0105y m255c0(View view) {
        return m252W0(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: j */
    public static String m256j(int i11) {
        if (i11 == 1) {
            return "ACTION_FOCUS";
        }
        if (i11 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i11) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case UCCore.VERIFY_POLICY_WITH_SHA1 /* 2097152 */:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i11) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i11) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i11) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    /* renamed from: r */
    public static ClickableSpan[] m257r(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: A */
    public final SparseArray m258A(View view) {
        return (SparseArray) view.getTag(AbstractC19339c.f56650I);
    }

    /* renamed from: A0 */
    public void m259A0(View view) {
        this.f150a.setLabelFor(view);
    }

    /* renamed from: B */
    public CharSequence m260B() {
        return Build.VERSION.SDK_INT >= 30 ? c.m358a(this.f150a) : b.m357a(this.f150a).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    /* renamed from: B0 */
    public void m261B0(boolean z11) {
        this.f150a.setLongClickable(z11);
    }

    /* renamed from: C */
    public CharSequence m262C() {
        if (!m270G()) {
            return this.f150a.getText();
        }
        List listM317h = m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listM317h2 = m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listM317h3 = m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listM317h4 = m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f150a.getText(), 0, this.f150a.getText().length()));
        for (int i11 = 0; i11 < listM317h.size(); i11++) {
            spannableString.setSpan(new C0079a(((Integer) listM317h4.get(i11)).intValue(), this, m343v().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listM317h.get(i11)).intValue(), ((Integer) listM317h2.get(i11)).intValue(), ((Integer) listM317h3.get(i11)).intValue());
        }
        return spannableString;
    }

    /* renamed from: C0 */
    public void m263C0(int i11) {
        this.f150a.setMaxTextLength(i11);
    }

    /* renamed from: D */
    public CharSequence m264D() {
        return Build.VERSION.SDK_INT >= 28 ? this.f150a.getTooltipText() : b.m357a(this.f150a).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    /* renamed from: D0 */
    public void m265D0(int i11) {
        this.f150a.setMovementGranularities(i11);
    }

    /* renamed from: E */
    public String m266E() {
        return Build.VERSION.SDK_INT >= 33 ? d.m360a(this.f150a) : b.m357a(this.f150a).getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    /* renamed from: E0 */
    public void m267E0(CharSequence charSequence) {
        this.f150a.setPackageName(charSequence);
    }

    /* renamed from: F */
    public String m268F() {
        return this.f150a.getViewIdResourceName();
    }

    /* renamed from: F0 */
    public void m269F0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f150a.setPaneTitle(charSequence);
        } else {
            b.m357a(this.f150a).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* renamed from: G */
    public final boolean m270G() {
        return !m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* renamed from: G0 */
    public void m271G0(View view) {
        this.f151b = -1;
        this.f150a.setParent(view);
    }

    /* renamed from: H */
    public final int m272H(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i11)).get())) {
                    return sparseArray.keyAt(i11);
                }
            }
        }
        int i12 = f149d;
        f149d = i12 + 1;
        return i12;
    }

    /* renamed from: H0 */
    public void m273H0(View view, int i11) {
        this.f151b = i11;
        this.f150a.setParent(view, i11);
    }

    /* renamed from: I */
    public boolean m274I() {
        return Build.VERSION.SDK_INT >= 34 ? e.m364c(this.f150a) : m324l(64);
    }

    /* renamed from: I0 */
    public void m275I0(h hVar) {
        this.f150a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) hVar.f203a);
    }

    /* renamed from: J */
    public boolean m276J() {
        return this.f150a.isAccessibilityFocused();
    }

    /* renamed from: J0 */
    public void m277J0(CharSequence charSequence) {
        b.m357a(this.f150a).putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    /* renamed from: K */
    public boolean m278K() {
        return this.f150a.isCheckable();
    }

    /* renamed from: K0 */
    public void m279K0(boolean z11) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f150a.setScreenReaderFocusable(z11);
        } else {
            m320i0(1, z11);
        }
    }

    /* renamed from: L */
    public boolean m280L() {
        return this.f150a.isChecked();
    }

    /* renamed from: L0 */
    public void m281L0(boolean z11) {
        this.f150a.setScrollable(z11);
    }

    /* renamed from: M */
    public boolean m282M() {
        return this.f150a.isClickable();
    }

    /* renamed from: M0 */
    public void m283M0(boolean z11) {
        this.f150a.setSelected(z11);
    }

    /* renamed from: N */
    public boolean m284N() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f150a.isContextClickable();
        }
        return false;
    }

    /* renamed from: N0 */
    public void m285N0(boolean z11) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f150a.setShowingHintText(z11);
        } else {
            m320i0(4, z11);
        }
    }

    /* renamed from: O */
    public boolean m286O() {
        return this.f150a.isEnabled();
    }

    /* renamed from: O0 */
    public void m287O0(View view) {
        this.f152c = -1;
        this.f150a.setSource(view);
    }

    /* renamed from: P */
    public boolean m288P() {
        return this.f150a.isFocusable();
    }

    /* renamed from: P0 */
    public void m289P0(View view, int i11) {
        this.f152c = i11;
        this.f150a.setSource(view, i11);
    }

    /* renamed from: Q */
    public boolean m290Q() {
        return this.f150a.isFocused();
    }

    /* renamed from: Q0 */
    public void m291Q0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.m359b(this.f150a, charSequence);
        } else {
            b.m357a(this.f150a).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* renamed from: R */
    public boolean m292R() {
        return m324l(67108864);
    }

    /* renamed from: R0 */
    public void m293R0(CharSequence charSequence) {
        this.f150a.setText(charSequence);
    }

    /* renamed from: S */
    public boolean m294S() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f150a.isImportantForAccessibility();
        }
        return true;
    }

    /* renamed from: S0 */
    public void m295S0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f150a.setTraversalAfter(view);
        }
    }

    /* renamed from: T */
    public boolean m296T() {
        return this.f150a.isLongClickable();
    }

    /* renamed from: T0 */
    public void m297T0(String str) {
        this.f150a.setViewIdResourceName(str);
    }

    /* renamed from: U */
    public boolean m298U() {
        return this.f150a.isPassword();
    }

    /* renamed from: U0 */
    public void m299U0(boolean z11) {
        this.f150a.setVisibleToUser(z11);
    }

    /* renamed from: V */
    public boolean m300V() {
        return this.f150a.isScrollable();
    }

    /* renamed from: V0 */
    public AccessibilityNodeInfo m301V0() {
        return this.f150a;
    }

    /* renamed from: W */
    public boolean m302W() {
        return this.f150a.isSelected();
    }

    /* renamed from: X */
    public boolean m303X() {
        return Build.VERSION.SDK_INT >= 26 ? this.f150a.isShowingHintText() : m324l(4);
    }

    /* renamed from: Y */
    public boolean m304Y() {
        return Build.VERSION.SDK_INT >= 33 ? d.m361b(this.f150a) : m324l(8388608);
    }

    /* renamed from: Z */
    public boolean m305Z() {
        return this.f150a.isVisibleToUser();
    }

    /* renamed from: a */
    public void m306a(int i11) {
        this.f150a.addAction(i11);
    }

    /* renamed from: b */
    public void m307b(a aVar) {
        this.f150a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f197a);
    }

    /* renamed from: c */
    public void m308c(View view) {
        this.f150a.addChild(view);
    }

    /* renamed from: d */
    public void m309d(View view, int i11) {
        this.f150a.addChild(view, i11);
    }

    /* renamed from: d0 */
    public boolean m310d0(int i11, Bundle bundle) {
        return this.f150a.performAction(i11, bundle);
    }

    /* renamed from: e */
    public final void m311e(ClickableSpan clickableSpan, Spanned spanned, int i11) {
        m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m317h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i11));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0105y)) {
            return false;
        }
        C0105y c0105y = (C0105y) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f150a;
        if (accessibilityNodeInfo == null) {
            if (c0105y.f150a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c0105y.f150a)) {
            return false;
        }
        return this.f152c == c0105y.f152c && this.f151b == c0105y.f151b;
    }

    /* renamed from: f */
    public void m313f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            m315g();
            m316g0(view);
            ClickableSpan[] clickableSpanArrM257r = m257r(charSequence);
            if (clickableSpanArrM257r == null || clickableSpanArrM257r.length <= 0) {
                return;
            }
            m343v().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", AbstractC19339c.f56661a);
            SparseArray sparseArrayM349y = m349y(view);
            for (int i11 = 0; i11 < clickableSpanArrM257r.length; i11++) {
                int iM272H = m272H(clickableSpanArrM257r[i11], sparseArrayM349y);
                sparseArrayM349y.put(iM272H, new WeakReference(clickableSpanArrM257r[i11]));
                m311e(clickableSpanArrM257r[i11], (Spanned) charSequence, iM272H);
            }
        }
    }

    /* renamed from: f0 */
    public boolean m314f0(a aVar) {
        return this.f150a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f197a);
    }

    /* renamed from: g */
    public final void m315g() {
        b.m357a(this.f150a).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        b.m357a(this.f150a).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        b.m357a(this.f150a).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        b.m357a(this.f150a).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    /* renamed from: g0 */
    public final void m316g0(View view) {
        SparseArray sparseArrayM258A = m258A(view);
        if (sparseArrayM258A != null) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < sparseArrayM258A.size(); i11++) {
                if (((WeakReference) sparseArrayM258A.valueAt(i11)).get() == null) {
                    arrayList.add(Integer.valueOf(i11));
                }
            }
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                sparseArrayM258A.remove(((Integer) arrayList.get(i12)).intValue());
            }
        }
    }

    /* renamed from: h */
    public final List m317h(String str) {
        ArrayList<Integer> integerArrayList = b.m357a(this.f150a).getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        b.m357a(this.f150a).putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: h0 */
    public void m318h0(boolean z11) {
        this.f150a.setAccessibilityFocused(z11);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f150a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* renamed from: i */
    public List m319i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f150a.getActionList();
        if (actionList == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new a(actionList.get(i11)));
        }
        return arrayList;
    }

    /* renamed from: i0 */
    public final void m320i0(int i11, boolean z11) {
        Bundle bundleM343v = m343v();
        if (bundleM343v != null) {
            int i12 = bundleM343v.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i11);
            if (!z11) {
                i11 = 0;
            }
            bundleM343v.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i11 | i12);
        }
    }

    /* renamed from: j0 */
    public void m321j0(Rect rect) {
        this.f150a.setBoundsInParent(rect);
    }

    /* renamed from: k */
    public int m322k() {
        return this.f150a.getActions();
    }

    /* renamed from: k0 */
    public void m323k0(Rect rect) {
        this.f150a.setBoundsInScreen(rect);
    }

    /* renamed from: l */
    public final boolean m324l(int i11) {
        Bundle bundleM343v = m343v();
        return bundleM343v != null && (bundleM343v.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i11) == i11;
    }

    /* renamed from: l0 */
    public void m325l0(boolean z11) {
        this.f150a.setCanOpenPopup(z11);
    }

    /* renamed from: m */
    public void m326m(Rect rect) {
        this.f150a.getBoundsInParent(rect);
    }

    /* renamed from: m0 */
    public void m327m0(boolean z11) {
        this.f150a.setCheckable(z11);
    }

    /* renamed from: n */
    public void m328n(Rect rect) {
        this.f150a.getBoundsInScreen(rect);
    }

    /* renamed from: n0 */
    public void m329n0(boolean z11) {
        this.f150a.setChecked(z11);
    }

    /* renamed from: o */
    public void m330o(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.m362a(this.f150a, rect);
            return;
        }
        Rect rect2 = (Rect) b.m357a(this.f150a).getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    /* renamed from: o0 */
    public void m331o0(CharSequence charSequence) {
        this.f150a.setClassName(charSequence);
    }

    /* renamed from: p */
    public int m332p() {
        return this.f150a.getChildCount();
    }

    /* renamed from: p0 */
    public void m333p0(boolean z11) {
        this.f150a.setClickable(z11);
    }

    /* renamed from: q */
    public CharSequence m334q() {
        return this.f150a.getClassName();
    }

    /* renamed from: q0 */
    public void m335q0(Object obj) {
        this.f150a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((f) obj).f201a);
    }

    /* renamed from: r0 */
    public void m336r0(Object obj) {
        this.f150a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((g) obj).f202a);
    }

    /* renamed from: s */
    public CharSequence m337s() {
        return Build.VERSION.SDK_INT >= 34 ? e.m363b(this.f150a) : b.m357a(this.f150a).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    /* renamed from: s0 */
    public void m338s0(CharSequence charSequence) {
        this.f150a.setContentDescription(charSequence);
    }

    /* renamed from: t */
    public CharSequence m339t() {
        return this.f150a.getContentDescription();
    }

    /* renamed from: t0 */
    public void m340t0(boolean z11) {
        this.f150a.setDismissable(z11);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m326m(rect);
        sb2.append("; boundsInParent: " + rect);
        m328n(rect);
        sb2.append("; boundsInScreen: " + rect);
        m330o(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(m351z());
        sb2.append("; className: ");
        sb2.append(m334q());
        sb2.append("; text: ");
        sb2.append(m262C());
        sb2.append("; error: ");
        sb2.append(m341u());
        sb2.append("; maxTextLength: ");
        sb2.append(m345w());
        sb2.append("; stateDescription: ");
        sb2.append(m260B());
        sb2.append("; contentDescription: ");
        sb2.append(m339t());
        sb2.append("; tooltipText: ");
        sb2.append(m264D());
        sb2.append("; viewIdResName: ");
        sb2.append(m268F());
        sb2.append("; uniqueId: ");
        sb2.append(m266E());
        sb2.append("; checkable: ");
        sb2.append(m278K());
        sb2.append("; checked: ");
        sb2.append(m280L());
        sb2.append("; focusable: ");
        sb2.append(m288P());
        sb2.append("; focused: ");
        sb2.append(m290Q());
        sb2.append("; selected: ");
        sb2.append(m302W());
        sb2.append("; clickable: ");
        sb2.append(m282M());
        sb2.append("; longClickable: ");
        sb2.append(m296T());
        sb2.append("; contextClickable: ");
        sb2.append(m284N());
        sb2.append("; enabled: ");
        sb2.append(m286O());
        sb2.append("; password: ");
        sb2.append(m298U());
        sb2.append("; scrollable: " + m300V());
        sb2.append("; containerTitle: ");
        sb2.append(m337s());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(m292R());
        sb2.append("; importantForAccessibility: ");
        sb2.append(m294S());
        sb2.append("; visible: ");
        sb2.append(m305Z());
        sb2.append("; isTextSelectable: ");
        sb2.append(m304Y());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(m274I());
        sb2.append("; [");
        List listM319i = m319i();
        for (int i11 = 0; i11 < listM319i.size(); i11++) {
            a aVar = (a) listM319i.get(i11);
            String strM256j = m256j(aVar.m354b());
            if (strM256j.equals("ACTION_UNKNOWN") && aVar.m355c() != null) {
                strM256j = aVar.m355c().toString();
            }
            sb2.append(strM256j);
            if (i11 != listM319i.size() - 1) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* renamed from: u */
    public CharSequence m341u() {
        return this.f150a.getError();
    }

    /* renamed from: u0 */
    public void m342u0(boolean z11) {
        this.f150a.setEnabled(z11);
    }

    /* renamed from: v */
    public Bundle m343v() {
        return b.m357a(this.f150a);
    }

    /* renamed from: v0 */
    public void m344v0(CharSequence charSequence) {
        this.f150a.setError(charSequence);
    }

    /* renamed from: w */
    public int m345w() {
        return this.f150a.getMaxTextLength();
    }

    /* renamed from: w0 */
    public void m346w0(boolean z11) {
        this.f150a.setFocusable(z11);
    }

    /* renamed from: x */
    public int m347x() {
        return this.f150a.getMovementGranularities();
    }

    /* renamed from: x0 */
    public void m348x0(boolean z11) {
        this.f150a.setFocused(z11);
    }

    /* renamed from: y */
    public final SparseArray m349y(View view) {
        SparseArray sparseArrayM258A = m258A(view);
        if (sparseArrayM258A != null) {
            return sparseArrayM258A;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(AbstractC19339c.f56650I, sparseArray);
        return sparseArray;
    }

    /* renamed from: y0 */
    public void m350y0(boolean z11) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f150a.setHeading(z11);
        } else {
            m320i0(2, z11);
        }
    }

    /* renamed from: z */
    public CharSequence m351z() {
        return this.f150a.getPackageName();
    }

    /* renamed from: z0 */
    public void m352z0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f150a.setHintText(charSequence);
        } else {
            b.m357a(this.f150a).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* renamed from: e0 */
    public void m312e0() {
    }
}
