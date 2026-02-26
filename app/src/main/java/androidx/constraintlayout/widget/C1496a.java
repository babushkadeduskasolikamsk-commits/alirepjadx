package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.AbstractC1436a;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.p125uc.webview.export.extension.UCCore;
import io.appmetrica.analytics.impl.C16177c9;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.p369io.encoding.Base64;
import org.xmlpull.v1.XmlPullParserException;
import p255h2.C15012c;
import p319j2.C17384b;
import p352k2.AbstractC17648c;
import p352k2.AbstractC17649d;
import p502q.InterfaceC20330q;
import p764y.C23082f;

/* renamed from: androidx.constraintlayout.widget.a */
/* loaded from: classes.dex */
public class C1496a {

    /* renamed from: e */
    public static final int[] f5788e = {0, 4, 8};

    /* renamed from: f */
    public static SparseIntArray f5789f;

    /* renamed from: a */
    public boolean f5790a;

    /* renamed from: b */
    public HashMap f5791b = new HashMap();

    /* renamed from: c */
    public boolean f5792c = true;

    /* renamed from: d */
    public HashMap f5793d = new HashMap();

    /* renamed from: androidx.constraintlayout.widget.a$a */
    public static class a {

        /* renamed from: a */
        public int f5794a;

        /* renamed from: b */
        public final d f5795b = new d();

        /* renamed from: c */
        public final c f5796c = new c();

        /* renamed from: d */
        public final b f5797d = new b();

        /* renamed from: e */
        public final e f5798e = new e();

        /* renamed from: f */
        public HashMap f5799f = new HashMap();

        /* renamed from: d */
        public void m6465d(ConstraintLayout.C1493b c1493b) {
            b bVar = this.f5797d;
            c1493b.f5725d = bVar.f5841h;
            c1493b.f5727e = bVar.f5843i;
            c1493b.f5729f = bVar.f5845j;
            c1493b.f5731g = bVar.f5847k;
            c1493b.f5733h = bVar.f5848l;
            c1493b.f5735i = bVar.f5849m;
            c1493b.f5737j = bVar.f5850n;
            c1493b.f5739k = bVar.f5851o;
            c1493b.f5741l = bVar.f5852p;
            c1493b.f5749p = bVar.f5853q;
            c1493b.f5750q = bVar.f5854r;
            c1493b.f5751r = bVar.f5855s;
            c1493b.f5752s = bVar.f5856t;
            ((ViewGroup.MarginLayoutParams) c1493b).leftMargin = bVar.f5804D;
            ((ViewGroup.MarginLayoutParams) c1493b).rightMargin = bVar.f5805E;
            ((ViewGroup.MarginLayoutParams) c1493b).topMargin = bVar.f5806F;
            ((ViewGroup.MarginLayoutParams) c1493b).bottomMargin = bVar.f5807G;
            c1493b.f5757x = bVar.f5815O;
            c1493b.f5758y = bVar.f5814N;
            c1493b.f5754u = bVar.f5811K;
            c1493b.f5756w = bVar.f5813M;
            c1493b.f5759z = bVar.f5857u;
            c1493b.f5693A = bVar.f5858v;
            c1493b.f5743m = bVar.f5860x;
            c1493b.f5745n = bVar.f5861y;
            c1493b.f5747o = bVar.f5862z;
            c1493b.f5694B = bVar.f5859w;
            c1493b.f5709Q = bVar.f5801A;
            c1493b.f5710R = bVar.f5802B;
            c1493b.f5698F = bVar.f5816P;
            c1493b.f5697E = bVar.f5817Q;
            c1493b.f5700H = bVar.f5819S;
            c1493b.f5699G = bVar.f5818R;
            c1493b.f5712T = bVar.f5842h0;
            c1493b.f5713U = bVar.f5844i0;
            c1493b.f5701I = bVar.f5820T;
            c1493b.f5702J = bVar.f5821U;
            c1493b.f5705M = bVar.f5822V;
            c1493b.f5706N = bVar.f5823W;
            c1493b.f5703K = bVar.f5824X;
            c1493b.f5704L = bVar.f5825Y;
            c1493b.f5707O = bVar.f5826Z;
            c1493b.f5708P = bVar.f5828a0;
            c1493b.f5711S = bVar.f5803C;
            c1493b.f5723c = bVar.f5839g;
            c1493b.f5719a = bVar.f5835e;
            c1493b.f5721b = bVar.f5837f;
            ((ViewGroup.MarginLayoutParams) c1493b).width = bVar.f5831c;
            ((ViewGroup.MarginLayoutParams) c1493b).height = bVar.f5833d;
            String str = bVar.f5840g0;
            if (str != null) {
                c1493b.f5714V = str;
            }
            c1493b.setMarginStart(bVar.f5809I);
            c1493b.setMarginEnd(this.f5797d.f5808H);
            c1493b.m6415c();
        }

        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f5797d.m6470a(this.f5797d);
            aVar.f5796c.m6472a(this.f5796c);
            aVar.f5795b.m6474a(this.f5795b);
            aVar.f5798e.m6476a(this.f5798e);
            aVar.f5794a = this.f5794a;
            return aVar;
        }

        /* renamed from: f */
        public final void m6467f(int i11, ConstraintLayout.C1493b c1493b) {
            this.f5794a = i11;
            b bVar = this.f5797d;
            bVar.f5841h = c1493b.f5725d;
            bVar.f5843i = c1493b.f5727e;
            bVar.f5845j = c1493b.f5729f;
            bVar.f5847k = c1493b.f5731g;
            bVar.f5848l = c1493b.f5733h;
            bVar.f5849m = c1493b.f5735i;
            bVar.f5850n = c1493b.f5737j;
            bVar.f5851o = c1493b.f5739k;
            bVar.f5852p = c1493b.f5741l;
            bVar.f5853q = c1493b.f5749p;
            bVar.f5854r = c1493b.f5750q;
            bVar.f5855s = c1493b.f5751r;
            bVar.f5856t = c1493b.f5752s;
            bVar.f5857u = c1493b.f5759z;
            bVar.f5858v = c1493b.f5693A;
            bVar.f5859w = c1493b.f5694B;
            bVar.f5860x = c1493b.f5743m;
            bVar.f5861y = c1493b.f5745n;
            bVar.f5862z = c1493b.f5747o;
            bVar.f5801A = c1493b.f5709Q;
            bVar.f5802B = c1493b.f5710R;
            bVar.f5803C = c1493b.f5711S;
            bVar.f5839g = c1493b.f5723c;
            bVar.f5835e = c1493b.f5719a;
            bVar.f5837f = c1493b.f5721b;
            bVar.f5831c = ((ViewGroup.MarginLayoutParams) c1493b).width;
            bVar.f5833d = ((ViewGroup.MarginLayoutParams) c1493b).height;
            bVar.f5804D = ((ViewGroup.MarginLayoutParams) c1493b).leftMargin;
            bVar.f5805E = ((ViewGroup.MarginLayoutParams) c1493b).rightMargin;
            bVar.f5806F = ((ViewGroup.MarginLayoutParams) c1493b).topMargin;
            bVar.f5807G = ((ViewGroup.MarginLayoutParams) c1493b).bottomMargin;
            bVar.f5816P = c1493b.f5698F;
            bVar.f5817Q = c1493b.f5697E;
            bVar.f5819S = c1493b.f5700H;
            bVar.f5818R = c1493b.f5699G;
            bVar.f5842h0 = c1493b.f5712T;
            bVar.f5844i0 = c1493b.f5713U;
            bVar.f5820T = c1493b.f5701I;
            bVar.f5821U = c1493b.f5702J;
            bVar.f5822V = c1493b.f5705M;
            bVar.f5823W = c1493b.f5706N;
            bVar.f5824X = c1493b.f5703K;
            bVar.f5825Y = c1493b.f5704L;
            bVar.f5826Z = c1493b.f5707O;
            bVar.f5828a0 = c1493b.f5708P;
            bVar.f5840g0 = c1493b.f5714V;
            bVar.f5811K = c1493b.f5754u;
            bVar.f5813M = c1493b.f5756w;
            bVar.f5810J = c1493b.f5753t;
            bVar.f5812L = c1493b.f5755v;
            bVar.f5815O = c1493b.f5757x;
            bVar.f5814N = c1493b.f5758y;
            bVar.f5808H = c1493b.getMarginEnd();
            this.f5797d.f5809I = c1493b.getMarginStart();
        }

        /* renamed from: g */
        public final void m6468g(int i11, Constraints.C1495a c1495a) {
            m6467f(i11, c1495a);
            this.f5795b.f5874d = c1495a.f5772p0;
            e eVar = this.f5798e;
            eVar.f5878b = c1495a.f5775s0;
            eVar.f5879c = c1495a.f5776t0;
            eVar.f5880d = c1495a.f5777u0;
            eVar.f5881e = c1495a.f5778v0;
            eVar.f5882f = c1495a.f5779w0;
            eVar.f5883g = c1495a.f5780x0;
            eVar.f5884h = c1495a.f5781y0;
            eVar.f5885i = c1495a.f5782z0;
            eVar.f5886j = c1495a.f5770A0;
            eVar.f5887k = c1495a.f5771B0;
            eVar.f5889m = c1495a.f5774r0;
            eVar.f5888l = c1495a.f5773q0;
        }

        /* renamed from: h */
        public final void m6469h(ConstraintHelper constraintHelper, int i11, Constraints.C1495a c1495a) {
            m6468g(i11, c1495a);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.f5797d;
                bVar.f5834d0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f5830b0 = barrier.getType();
                this.f5797d.f5836e0 = barrier.getReferencedIds();
                this.f5797d.f5832c0 = barrier.getMargin();
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.a$b */
    public static class b {

        /* renamed from: k0 */
        public static SparseIntArray f5800k0;

        /* renamed from: c */
        public int f5831c;

        /* renamed from: d */
        public int f5833d;

        /* renamed from: e0 */
        public int[] f5836e0;

        /* renamed from: f0 */
        public String f5838f0;

        /* renamed from: g0 */
        public String f5840g0;

        /* renamed from: a */
        public boolean f5827a = false;

        /* renamed from: b */
        public boolean f5829b = false;

        /* renamed from: e */
        public int f5835e = -1;

        /* renamed from: f */
        public int f5837f = -1;

        /* renamed from: g */
        public float f5839g = -1.0f;

        /* renamed from: h */
        public int f5841h = -1;

        /* renamed from: i */
        public int f5843i = -1;

        /* renamed from: j */
        public int f5845j = -1;

        /* renamed from: k */
        public int f5847k = -1;

        /* renamed from: l */
        public int f5848l = -1;

        /* renamed from: m */
        public int f5849m = -1;

        /* renamed from: n */
        public int f5850n = -1;

        /* renamed from: o */
        public int f5851o = -1;

        /* renamed from: p */
        public int f5852p = -1;

        /* renamed from: q */
        public int f5853q = -1;

        /* renamed from: r */
        public int f5854r = -1;

        /* renamed from: s */
        public int f5855s = -1;

        /* renamed from: t */
        public int f5856t = -1;

        /* renamed from: u */
        public float f5857u = 0.5f;

        /* renamed from: v */
        public float f5858v = 0.5f;

        /* renamed from: w */
        public String f5859w = null;

        /* renamed from: x */
        public int f5860x = -1;

        /* renamed from: y */
        public int f5861y = 0;

        /* renamed from: z */
        public float f5862z = 0.0f;

        /* renamed from: A */
        public int f5801A = -1;

        /* renamed from: B */
        public int f5802B = -1;

        /* renamed from: C */
        public int f5803C = -1;

        /* renamed from: D */
        public int f5804D = -1;

        /* renamed from: E */
        public int f5805E = -1;

        /* renamed from: F */
        public int f5806F = -1;

        /* renamed from: G */
        public int f5807G = -1;

        /* renamed from: H */
        public int f5808H = -1;

        /* renamed from: I */
        public int f5809I = -1;

        /* renamed from: J */
        public int f5810J = -1;

        /* renamed from: K */
        public int f5811K = -1;

        /* renamed from: L */
        public int f5812L = -1;

        /* renamed from: M */
        public int f5813M = -1;

        /* renamed from: N */
        public int f5814N = -1;

        /* renamed from: O */
        public int f5815O = -1;

        /* renamed from: P */
        public float f5816P = -1.0f;

        /* renamed from: Q */
        public float f5817Q = -1.0f;

        /* renamed from: R */
        public int f5818R = 0;

        /* renamed from: S */
        public int f5819S = 0;

        /* renamed from: T */
        public int f5820T = 0;

        /* renamed from: U */
        public int f5821U = 0;

        /* renamed from: V */
        public int f5822V = -1;

        /* renamed from: W */
        public int f5823W = -1;

        /* renamed from: X */
        public int f5824X = -1;

        /* renamed from: Y */
        public int f5825Y = -1;

        /* renamed from: Z */
        public float f5826Z = 1.0f;

        /* renamed from: a0 */
        public float f5828a0 = 1.0f;

        /* renamed from: b0 */
        public int f5830b0 = -1;

        /* renamed from: c0 */
        public int f5832c0 = 0;

        /* renamed from: d0 */
        public int f5834d0 = -1;

        /* renamed from: h0 */
        public boolean f5842h0 = false;

        /* renamed from: i0 */
        public boolean f5844i0 = false;

        /* renamed from: j0 */
        public boolean f5846j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5800k0 = sparseIntArray;
            sparseIntArray.append(AbstractC17649d.f52300o4, 24);
            f5800k0.append(AbstractC17649d.f52308p4, 25);
            f5800k0.append(AbstractC17649d.f52324r4, 28);
            f5800k0.append(AbstractC17649d.f52332s4, 29);
            f5800k0.append(AbstractC17649d.f52372x4, 35);
            f5800k0.append(AbstractC17649d.f52364w4, 34);
            f5800k0.append(AbstractC17649d.f52180Z3, 4);
            f5800k0.append(AbstractC17649d.f52173Y3, 3);
            f5800k0.append(AbstractC17649d.f52159W3, 1);
            f5800k0.append(AbstractC17649d.f52010C4, 6);
            f5800k0.append(AbstractC17649d.f52018D4, 7);
            f5800k0.append(AbstractC17649d.f52236g4, 17);
            f5800k0.append(AbstractC17649d.f52244h4, 18);
            f5800k0.append(AbstractC17649d.f52252i4, 19);
            f5800k0.append(AbstractC17649d.f52049H3, 26);
            f5800k0.append(AbstractC17649d.f52340t4, 31);
            f5800k0.append(AbstractC17649d.f52348u4, 32);
            f5800k0.append(AbstractC17649d.f52228f4, 10);
            f5800k0.append(AbstractC17649d.f52220e4, 9);
            f5800k0.append(AbstractC17649d.f52042G4, 13);
            f5800k0.append(AbstractC17649d.f52066J4, 16);
            f5800k0.append(AbstractC17649d.f52050H4, 14);
            f5800k0.append(AbstractC17649d.f52026E4, 11);
            f5800k0.append(AbstractC17649d.f52058I4, 15);
            f5800k0.append(AbstractC17649d.f52034F4, 12);
            f5800k0.append(AbstractC17649d.f51994A4, 38);
            f5800k0.append(AbstractC17649d.f52284m4, 37);
            f5800k0.append(AbstractC17649d.f52276l4, 39);
            f5800k0.append(AbstractC17649d.f52388z4, 40);
            f5800k0.append(AbstractC17649d.f52268k4, 20);
            f5800k0.append(AbstractC17649d.f52380y4, 36);
            f5800k0.append(AbstractC17649d.f52212d4, 5);
            f5800k0.append(AbstractC17649d.f52292n4, 76);
            f5800k0.append(AbstractC17649d.f52356v4, 76);
            f5800k0.append(AbstractC17649d.f52316q4, 76);
            f5800k0.append(AbstractC17649d.f52166X3, 76);
            f5800k0.append(AbstractC17649d.f52152V3, 76);
            f5800k0.append(AbstractC17649d.f52073K3, 23);
            f5800k0.append(AbstractC17649d.f52089M3, 27);
            f5800k0.append(AbstractC17649d.f52103O3, 30);
            f5800k0.append(AbstractC17649d.f52110P3, 8);
            f5800k0.append(AbstractC17649d.f52081L3, 33);
            f5800k0.append(AbstractC17649d.f52096N3, 2);
            f5800k0.append(AbstractC17649d.f52057I3, 22);
            f5800k0.append(AbstractC17649d.f52065J3, 21);
            f5800k0.append(AbstractC17649d.f52188a4, 61);
            f5800k0.append(AbstractC17649d.f52204c4, 62);
            f5800k0.append(AbstractC17649d.f52196b4, 63);
            f5800k0.append(AbstractC17649d.f52002B4, 69);
            f5800k0.append(AbstractC17649d.f52260j4, 70);
            f5800k0.append(AbstractC17649d.f52138T3, 71);
            f5800k0.append(AbstractC17649d.f52124R3, 72);
            f5800k0.append(AbstractC17649d.f52131S3, 73);
            f5800k0.append(AbstractC17649d.f52145U3, 74);
            f5800k0.append(AbstractC17649d.f52117Q3, 75);
        }

        /* renamed from: a */
        public void m6470a(b bVar) {
            this.f5827a = bVar.f5827a;
            this.f5831c = bVar.f5831c;
            this.f5829b = bVar.f5829b;
            this.f5833d = bVar.f5833d;
            this.f5835e = bVar.f5835e;
            this.f5837f = bVar.f5837f;
            this.f5839g = bVar.f5839g;
            this.f5841h = bVar.f5841h;
            this.f5843i = bVar.f5843i;
            this.f5845j = bVar.f5845j;
            this.f5847k = bVar.f5847k;
            this.f5848l = bVar.f5848l;
            this.f5849m = bVar.f5849m;
            this.f5850n = bVar.f5850n;
            this.f5851o = bVar.f5851o;
            this.f5852p = bVar.f5852p;
            this.f5853q = bVar.f5853q;
            this.f5854r = bVar.f5854r;
            this.f5855s = bVar.f5855s;
            this.f5856t = bVar.f5856t;
            this.f5857u = bVar.f5857u;
            this.f5858v = bVar.f5858v;
            this.f5859w = bVar.f5859w;
            this.f5860x = bVar.f5860x;
            this.f5861y = bVar.f5861y;
            this.f5862z = bVar.f5862z;
            this.f5801A = bVar.f5801A;
            this.f5802B = bVar.f5802B;
            this.f5803C = bVar.f5803C;
            this.f5804D = bVar.f5804D;
            this.f5805E = bVar.f5805E;
            this.f5806F = bVar.f5806F;
            this.f5807G = bVar.f5807G;
            this.f5808H = bVar.f5808H;
            this.f5809I = bVar.f5809I;
            this.f5810J = bVar.f5810J;
            this.f5811K = bVar.f5811K;
            this.f5812L = bVar.f5812L;
            this.f5813M = bVar.f5813M;
            this.f5814N = bVar.f5814N;
            this.f5815O = bVar.f5815O;
            this.f5816P = bVar.f5816P;
            this.f5817Q = bVar.f5817Q;
            this.f5818R = bVar.f5818R;
            this.f5819S = bVar.f5819S;
            this.f5820T = bVar.f5820T;
            this.f5821U = bVar.f5821U;
            this.f5822V = bVar.f5822V;
            this.f5823W = bVar.f5823W;
            this.f5824X = bVar.f5824X;
            this.f5825Y = bVar.f5825Y;
            this.f5826Z = bVar.f5826Z;
            this.f5828a0 = bVar.f5828a0;
            this.f5830b0 = bVar.f5830b0;
            this.f5832c0 = bVar.f5832c0;
            this.f5834d0 = bVar.f5834d0;
            this.f5840g0 = bVar.f5840g0;
            int[] iArr = bVar.f5836e0;
            if (iArr != null) {
                this.f5836e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f5836e0 = null;
            }
            this.f5838f0 = bVar.f5838f0;
            this.f5842h0 = bVar.f5842h0;
            this.f5844i0 = bVar.f5844i0;
            this.f5846j0 = bVar.f5846j0;
        }

        /* renamed from: b */
        public void m6471b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52041G3);
            this.f5829b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = f5800k0.get(index);
                if (i12 == 80) {
                    this.f5842h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f5842h0);
                } else if (i12 != 81) {
                    switch (i12) {
                        case 1:
                            this.f5852p = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5852p);
                            break;
                        case 2:
                            this.f5807G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5807G);
                            break;
                        case 3:
                            this.f5851o = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5851o);
                            break;
                        case 4:
                            this.f5850n = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5850n);
                            break;
                        case 5:
                            this.f5859w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f5801A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5801A);
                            break;
                        case 7:
                            this.f5802B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5802B);
                            break;
                        case 8:
                            this.f5808H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5808H);
                            break;
                        case 9:
                            this.f5856t = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5856t);
                            break;
                        case 10:
                            this.f5855s = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5855s);
                            break;
                        case 11:
                            this.f5813M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5813M);
                            break;
                        case 12:
                            this.f5814N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5814N);
                            break;
                        case 13:
                            this.f5810J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5810J);
                            break;
                        case 14:
                            this.f5812L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5812L);
                            break;
                        case 15:
                            this.f5815O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5815O);
                            break;
                        case 16:
                            this.f5811K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5811K);
                            break;
                        case 17:
                            this.f5835e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5835e);
                            break;
                        case 18:
                            this.f5837f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5837f);
                            break;
                        case 19:
                            this.f5839g = typedArrayObtainStyledAttributes.getFloat(index, this.f5839g);
                            break;
                        case 20:
                            this.f5857u = typedArrayObtainStyledAttributes.getFloat(index, this.f5857u);
                            break;
                        case 21:
                            this.f5833d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f5833d);
                            break;
                        case 22:
                            this.f5831c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f5831c);
                            break;
                        case 23:
                            this.f5804D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5804D);
                            break;
                        case 24:
                            this.f5841h = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5841h);
                            break;
                        case 25:
                            this.f5843i = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5843i);
                            break;
                        case 26:
                            this.f5803C = typedArrayObtainStyledAttributes.getInt(index, this.f5803C);
                            break;
                        case C16177c9.f47433J /* 27 */:
                            this.f5805E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5805E);
                            break;
                        case 28:
                            this.f5845j = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5845j);
                            break;
                        case C16177c9.f47434K /* 29 */:
                            this.f5847k = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5847k);
                            break;
                        case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                            this.f5809I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5809I);
                            break;
                        case 31:
                            this.f5853q = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5853q);
                            break;
                        case 32:
                            this.f5854r = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5854r);
                            break;
                        case 33:
                            this.f5806F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5806F);
                            break;
                        case 34:
                            this.f5849m = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5849m);
                            break;
                        case C16177c9.f47435L /* 35 */:
                            this.f5848l = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5848l);
                            break;
                        case 36:
                            this.f5858v = typedArrayObtainStyledAttributes.getFloat(index, this.f5858v);
                            break;
                        case 37:
                            this.f5817Q = typedArrayObtainStyledAttributes.getFloat(index, this.f5817Q);
                            break;
                        case C16177c9.f47436M /* 38 */:
                            this.f5816P = typedArrayObtainStyledAttributes.getFloat(index, this.f5816P);
                            break;
                        case 39:
                            this.f5818R = typedArrayObtainStyledAttributes.getInt(index, this.f5818R);
                            break;
                        case 40:
                            this.f5819S = typedArrayObtainStyledAttributes.getInt(index, this.f5819S);
                            break;
                        default:
                            switch (i12) {
                                case 54:
                                    this.f5820T = typedArrayObtainStyledAttributes.getInt(index, this.f5820T);
                                    break;
                                case 55:
                                    this.f5821U = typedArrayObtainStyledAttributes.getInt(index, this.f5821U);
                                    break;
                                case 56:
                                    this.f5822V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5822V);
                                    break;
                                case 57:
                                    this.f5823W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5823W);
                                    break;
                                case 58:
                                    this.f5824X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5824X);
                                    break;
                                case 59:
                                    this.f5825Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5825Y);
                                    break;
                                default:
                                    switch (i12) {
                                        case 61:
                                            this.f5860x = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5860x);
                                            break;
                                        case 62:
                                            this.f5861y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5861y);
                                            break;
                                        case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                                            this.f5862z = typedArrayObtainStyledAttributes.getFloat(index, this.f5862z);
                                            break;
                                        default:
                                            switch (i12) {
                                                case 69:
                                                    this.f5826Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case InterfaceC20330q.FROM_UC_WEBVIEW /* 70 */:
                                                    this.f5828a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case InterfaceC20330q.FROM_UC_WEBVIEW_E /* 71 */:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case InterfaceC20330q.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                                                    this.f5830b0 = typedArrayObtainStyledAttributes.getInt(index, this.f5830b0);
                                                    break;
                                                case 73:
                                                    this.f5832c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5832c0);
                                                    break;
                                                case 74:
                                                    this.f5838f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case C23082f.MEDIUM_LIMITED_MAX_APP_NUM /* 75 */:
                                                    this.f5846j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f5846j0);
                                                    break;
                                                case Base64.mimeLineLength /* 76 */:
                                                    Integer.toHexString(index);
                                                    f5800k0.get(index);
                                                    break;
                                                case 77:
                                                    this.f5840g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Integer.toHexString(index);
                                                    f5800k0.get(index);
                                                    break;
                                            }
                                    }
                            }
                    }
                } else {
                    this.f5844i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f5844i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.a$c */
    public static class c {

        /* renamed from: h */
        public static SparseIntArray f5863h;

        /* renamed from: a */
        public boolean f5864a = false;

        /* renamed from: b */
        public int f5865b = -1;

        /* renamed from: c */
        public String f5866c = null;

        /* renamed from: d */
        public int f5867d = -1;

        /* renamed from: e */
        public int f5868e = 0;

        /* renamed from: f */
        public float f5869f = Float.NaN;

        /* renamed from: g */
        public float f5870g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5863h = sparseIntArray;
            sparseIntArray.append(AbstractC17649d.f52189a5, 1);
            f5863h.append(AbstractC17649d.f52205c5, 2);
            f5863h.append(AbstractC17649d.f52213d5, 3);
            f5863h.append(AbstractC17649d.f52181Z4, 4);
            f5863h.append(AbstractC17649d.f52174Y4, 5);
            f5863h.append(AbstractC17649d.f52197b5, 6);
        }

        /* renamed from: a */
        public void m6472a(c cVar) {
            this.f5864a = cVar.f5864a;
            this.f5865b = cVar.f5865b;
            this.f5866c = cVar.f5866c;
            this.f5867d = cVar.f5867d;
            this.f5868e = cVar.f5868e;
            this.f5870g = cVar.f5870g;
            this.f5869f = cVar.f5869f;
        }

        /* renamed from: b */
        public void m6473b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52167X4);
            this.f5864a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                switch (f5863h.get(index)) {
                    case 1:
                        this.f5870g = typedArrayObtainStyledAttributes.getFloat(index, this.f5870g);
                        break;
                    case 2:
                        this.f5867d = typedArrayObtainStyledAttributes.getInt(index, this.f5867d);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f5866c = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f5866c = C15012c.f44387c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f5868e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f5865b = C1496a.m6424E(typedArrayObtainStyledAttributes, index, this.f5865b);
                        break;
                    case 6:
                        this.f5869f = typedArrayObtainStyledAttributes.getFloat(index, this.f5869f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.a$d */
    public static class d {

        /* renamed from: a */
        public boolean f5871a = false;

        /* renamed from: b */
        public int f5872b = 0;

        /* renamed from: c */
        public int f5873c = 0;

        /* renamed from: d */
        public float f5874d = 1.0f;

        /* renamed from: e */
        public float f5875e = Float.NaN;

        /* renamed from: a */
        public void m6474a(d dVar) {
            this.f5871a = dVar.f5871a;
            this.f5872b = dVar.f5872b;
            this.f5874d = dVar.f5874d;
            this.f5875e = dVar.f5875e;
            this.f5873c = dVar.f5873c;
        }

        /* renamed from: b */
        public void m6475b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52098N5);
            this.f5871a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52112P5) {
                    this.f5874d = typedArrayObtainStyledAttributes.getFloat(index, this.f5874d);
                } else if (index == AbstractC17649d.f52105O5) {
                    this.f5872b = typedArrayObtainStyledAttributes.getInt(index, this.f5872b);
                    this.f5872b = C1496a.f5788e[this.f5872b];
                } else if (index == AbstractC17649d.f52126R5) {
                    this.f5873c = typedArrayObtainStyledAttributes.getInt(index, this.f5873c);
                } else if (index == AbstractC17649d.f52119Q5) {
                    this.f5875e = typedArrayObtainStyledAttributes.getFloat(index, this.f5875e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.a$e */
    public static class e {

        /* renamed from: n */
        public static SparseIntArray f5876n;

        /* renamed from: a */
        public boolean f5877a = false;

        /* renamed from: b */
        public float f5878b = 0.0f;

        /* renamed from: c */
        public float f5879c = 0.0f;

        /* renamed from: d */
        public float f5880d = 0.0f;

        /* renamed from: e */
        public float f5881e = 1.0f;

        /* renamed from: f */
        public float f5882f = 1.0f;

        /* renamed from: g */
        public float f5883g = Float.NaN;

        /* renamed from: h */
        public float f5884h = Float.NaN;

        /* renamed from: i */
        public float f5885i = 0.0f;

        /* renamed from: j */
        public float f5886j = 0.0f;

        /* renamed from: k */
        public float f5887k = 0.0f;

        /* renamed from: l */
        public boolean f5888l = false;

        /* renamed from: m */
        public float f5889m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5876n = sparseIntArray;
            sparseIntArray.append(AbstractC17649d.f52286m6, 1);
            f5876n.append(AbstractC17649d.f52294n6, 2);
            f5876n.append(AbstractC17649d.f52302o6, 3);
            f5876n.append(AbstractC17649d.f52270k6, 4);
            f5876n.append(AbstractC17649d.f52278l6, 5);
            f5876n.append(AbstractC17649d.f52238g6, 6);
            f5876n.append(AbstractC17649d.f52246h6, 7);
            f5876n.append(AbstractC17649d.f52254i6, 8);
            f5876n.append(AbstractC17649d.f52262j6, 9);
            f5876n.append(AbstractC17649d.f52310p6, 10);
            f5876n.append(AbstractC17649d.f52318q6, 11);
        }

        /* renamed from: a */
        public void m6476a(e eVar) {
            this.f5877a = eVar.f5877a;
            this.f5878b = eVar.f5878b;
            this.f5879c = eVar.f5879c;
            this.f5880d = eVar.f5880d;
            this.f5881e = eVar.f5881e;
            this.f5882f = eVar.f5882f;
            this.f5883g = eVar.f5883g;
            this.f5884h = eVar.f5884h;
            this.f5885i = eVar.f5885i;
            this.f5886j = eVar.f5886j;
            this.f5887k = eVar.f5887k;
            this.f5888l = eVar.f5888l;
            this.f5889m = eVar.f5889m;
        }

        /* renamed from: b */
        public void m6477b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52230f6);
            this.f5877a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                switch (f5876n.get(index)) {
                    case 1:
                        this.f5878b = typedArrayObtainStyledAttributes.getFloat(index, this.f5878b);
                        break;
                    case 2:
                        this.f5879c = typedArrayObtainStyledAttributes.getFloat(index, this.f5879c);
                        break;
                    case 3:
                        this.f5880d = typedArrayObtainStyledAttributes.getFloat(index, this.f5880d);
                        break;
                    case 4:
                        this.f5881e = typedArrayObtainStyledAttributes.getFloat(index, this.f5881e);
                        break;
                    case 5:
                        this.f5882f = typedArrayObtainStyledAttributes.getFloat(index, this.f5882f);
                        break;
                    case 6:
                        this.f5883g = typedArrayObtainStyledAttributes.getDimension(index, this.f5883g);
                        break;
                    case 7:
                        this.f5884h = typedArrayObtainStyledAttributes.getDimension(index, this.f5884h);
                        break;
                    case 8:
                        this.f5885i = typedArrayObtainStyledAttributes.getDimension(index, this.f5885i);
                        break;
                    case 9:
                        this.f5886j = typedArrayObtainStyledAttributes.getDimension(index, this.f5886j);
                        break;
                    case 10:
                        this.f5887k = typedArrayObtainStyledAttributes.getDimension(index, this.f5887k);
                        break;
                    case 11:
                        this.f5888l = true;
                        this.f5889m = typedArrayObtainStyledAttributes.getDimension(index, this.f5889m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f5789f = sparseIntArray;
        sparseIntArray.append(AbstractC17649d.f52344u0, 25);
        f5789f.append(AbstractC17649d.f52352v0, 26);
        f5789f.append(AbstractC17649d.f52368x0, 29);
        f5789f.append(AbstractC17649d.f52376y0, 30);
        f5789f.append(AbstractC17649d.f52022E0, 36);
        f5789f.append(AbstractC17649d.f52014D0, 35);
        f5789f.append(AbstractC17649d.f52200c0, 4);
        f5789f.append(AbstractC17649d.f52192b0, 3);
        f5789f.append(AbstractC17649d.f52176Z, 1);
        f5789f.append(AbstractC17649d.f52086M0, 6);
        f5789f.append(AbstractC17649d.f52093N0, 7);
        f5789f.append(AbstractC17649d.f52256j0, 17);
        f5789f.append(AbstractC17649d.f52264k0, 18);
        f5789f.append(AbstractC17649d.f52272l0, 19);
        f5789f.append(AbstractC17649d.f52327s, 27);
        f5789f.append(AbstractC17649d.f52384z0, 32);
        f5789f.append(AbstractC17649d.f51990A0, 33);
        f5789f.append(AbstractC17649d.f52248i0, 10);
        f5789f.append(AbstractC17649d.f52240h0, 9);
        f5789f.append(AbstractC17649d.f52114Q0, 13);
        f5789f.append(AbstractC17649d.f52135T0, 16);
        f5789f.append(AbstractC17649d.f52121R0, 14);
        f5789f.append(AbstractC17649d.f52100O0, 11);
        f5789f.append(AbstractC17649d.f52128S0, 15);
        f5789f.append(AbstractC17649d.f52107P0, 12);
        f5789f.append(AbstractC17649d.f52046H0, 40);
        f5789f.append(AbstractC17649d.f52328s0, 39);
        f5789f.append(AbstractC17649d.f52320r0, 41);
        f5789f.append(AbstractC17649d.f52038G0, 42);
        f5789f.append(AbstractC17649d.f52312q0, 20);
        f5789f.append(AbstractC17649d.f52030F0, 37);
        f5789f.append(AbstractC17649d.f52232g0, 5);
        f5789f.append(AbstractC17649d.f52336t0, 82);
        f5789f.append(AbstractC17649d.f52006C0, 82);
        f5789f.append(AbstractC17649d.f52360w0, 82);
        f5789f.append(AbstractC17649d.f52184a0, 82);
        f5789f.append(AbstractC17649d.f52169Y, 82);
        f5789f.append(AbstractC17649d.f52367x, 24);
        f5789f.append(AbstractC17649d.f52383z, 28);
        f5789f.append(AbstractC17649d.f52077L, 31);
        f5789f.append(AbstractC17649d.f52085M, 8);
        f5789f.append(AbstractC17649d.f52375y, 34);
        f5789f.append(AbstractC17649d.f51989A, 2);
        f5789f.append(AbstractC17649d.f52351v, 23);
        f5789f.append(AbstractC17649d.f52359w, 21);
        f5789f.append(AbstractC17649d.f52343u, 22);
        f5789f.append(AbstractC17649d.f51997B, 43);
        f5789f.append(AbstractC17649d.f52099O, 44);
        f5789f.append(AbstractC17649d.f52061J, 45);
        f5789f.append(AbstractC17649d.f52069K, 46);
        f5789f.append(AbstractC17649d.f52053I, 60);
        f5789f.append(AbstractC17649d.f52037G, 47);
        f5789f.append(AbstractC17649d.f52045H, 48);
        f5789f.append(AbstractC17649d.f52005C, 49);
        f5789f.append(AbstractC17649d.f52013D, 50);
        f5789f.append(AbstractC17649d.f52021E, 51);
        f5789f.append(AbstractC17649d.f52029F, 52);
        f5789f.append(AbstractC17649d.f52092N, 53);
        f5789f.append(AbstractC17649d.f52054I0, 54);
        f5789f.append(AbstractC17649d.f52280m0, 55);
        f5789f.append(AbstractC17649d.f52062J0, 56);
        f5789f.append(AbstractC17649d.f52288n0, 57);
        f5789f.append(AbstractC17649d.f52070K0, 58);
        f5789f.append(AbstractC17649d.f52296o0, 59);
        f5789f.append(AbstractC17649d.f52208d0, 61);
        f5789f.append(AbstractC17649d.f52224f0, 62);
        f5789f.append(AbstractC17649d.f52216e0, 63);
        f5789f.append(AbstractC17649d.f52106P, 64);
        f5789f.append(AbstractC17649d.f52163X0, 65);
        f5789f.append(AbstractC17649d.f52148V, 66);
        f5789f.append(AbstractC17649d.f52170Y0, 67);
        f5789f.append(AbstractC17649d.f52149V0, 79);
        f5789f.append(AbstractC17649d.f52335t, 38);
        f5789f.append(AbstractC17649d.f52142U0, 68);
        f5789f.append(AbstractC17649d.f52078L0, 69);
        f5789f.append(AbstractC17649d.f52304p0, 70);
        f5789f.append(AbstractC17649d.f52134T, 71);
        f5789f.append(AbstractC17649d.f52120R, 72);
        f5789f.append(AbstractC17649d.f52127S, 73);
        f5789f.append(AbstractC17649d.f52141U, 74);
        f5789f.append(AbstractC17649d.f52113Q, 75);
        f5789f.append(AbstractC17649d.f52156W0, 76);
        f5789f.append(AbstractC17649d.f51998B0, 77);
        f5789f.append(AbstractC17649d.f52177Z0, 78);
        f5789f.append(AbstractC17649d.f52162X, 80);
        f5789f.append(AbstractC17649d.f52155W, 81);
    }

    /* renamed from: E */
    public static int m6424E(TypedArray typedArray, int i11, int i12) {
        int resourceId = typedArray.getResourceId(i11, i12);
        return resourceId == -1 ? typedArray.getInt(i11, -1) : resourceId;
    }

    /* renamed from: A */
    public int m6427A(int i11) {
        return m6456u(i11).f5795b.f5873c;
    }

    /* renamed from: B */
    public int m6428B(int i11) {
        return m6456u(i11).f5797d.f5831c;
    }

    /* renamed from: C */
    public void m6429C(Context context, int i11) {
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM6455t = m6455t(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM6455t.f5797d.f5827a = true;
                    }
                    this.f5793d.put(Integer.valueOf(aVarM6455t.f5794a), aVarM6455t);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (XmlPullParserException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x016d, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m6430D(android.content.Context r8, org.xmlpull.v1.XmlPullParser r9) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C1496a.m6430D(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* renamed from: F */
    public final void m6431F(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArray.getIndex(i11);
            if (index != AbstractC17649d.f52335t && AbstractC17649d.f52077L != index && AbstractC17649d.f52085M != index) {
                aVar.f5796c.f5864a = true;
                aVar.f5797d.f5829b = true;
                aVar.f5795b.f5871a = true;
                aVar.f5798e.f5877a = true;
            }
            switch (f5789f.get(index)) {
                case 1:
                    b bVar = aVar.f5797d;
                    bVar.f5852p = m6424E(typedArray, index, bVar.f5852p);
                    break;
                case 2:
                    b bVar2 = aVar.f5797d;
                    bVar2.f5807G = typedArray.getDimensionPixelSize(index, bVar2.f5807G);
                    break;
                case 3:
                    b bVar3 = aVar.f5797d;
                    bVar3.f5851o = m6424E(typedArray, index, bVar3.f5851o);
                    break;
                case 4:
                    b bVar4 = aVar.f5797d;
                    bVar4.f5850n = m6424E(typedArray, index, bVar4.f5850n);
                    break;
                case 5:
                    aVar.f5797d.f5859w = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f5797d;
                    bVar5.f5801A = typedArray.getDimensionPixelOffset(index, bVar5.f5801A);
                    break;
                case 7:
                    b bVar6 = aVar.f5797d;
                    bVar6.f5802B = typedArray.getDimensionPixelOffset(index, bVar6.f5802B);
                    break;
                case 8:
                    b bVar7 = aVar.f5797d;
                    bVar7.f5808H = typedArray.getDimensionPixelSize(index, bVar7.f5808H);
                    break;
                case 9:
                    b bVar8 = aVar.f5797d;
                    bVar8.f5856t = m6424E(typedArray, index, bVar8.f5856t);
                    break;
                case 10:
                    b bVar9 = aVar.f5797d;
                    bVar9.f5855s = m6424E(typedArray, index, bVar9.f5855s);
                    break;
                case 11:
                    b bVar10 = aVar.f5797d;
                    bVar10.f5813M = typedArray.getDimensionPixelSize(index, bVar10.f5813M);
                    break;
                case 12:
                    b bVar11 = aVar.f5797d;
                    bVar11.f5814N = typedArray.getDimensionPixelSize(index, bVar11.f5814N);
                    break;
                case 13:
                    b bVar12 = aVar.f5797d;
                    bVar12.f5810J = typedArray.getDimensionPixelSize(index, bVar12.f5810J);
                    break;
                case 14:
                    b bVar13 = aVar.f5797d;
                    bVar13.f5812L = typedArray.getDimensionPixelSize(index, bVar13.f5812L);
                    break;
                case 15:
                    b bVar14 = aVar.f5797d;
                    bVar14.f5815O = typedArray.getDimensionPixelSize(index, bVar14.f5815O);
                    break;
                case 16:
                    b bVar15 = aVar.f5797d;
                    bVar15.f5811K = typedArray.getDimensionPixelSize(index, bVar15.f5811K);
                    break;
                case 17:
                    b bVar16 = aVar.f5797d;
                    bVar16.f5835e = typedArray.getDimensionPixelOffset(index, bVar16.f5835e);
                    break;
                case 18:
                    b bVar17 = aVar.f5797d;
                    bVar17.f5837f = typedArray.getDimensionPixelOffset(index, bVar17.f5837f);
                    break;
                case 19:
                    b bVar18 = aVar.f5797d;
                    bVar18.f5839g = typedArray.getFloat(index, bVar18.f5839g);
                    break;
                case 20:
                    b bVar19 = aVar.f5797d;
                    bVar19.f5857u = typedArray.getFloat(index, bVar19.f5857u);
                    break;
                case 21:
                    b bVar20 = aVar.f5797d;
                    bVar20.f5833d = typedArray.getLayoutDimension(index, bVar20.f5833d);
                    break;
                case 22:
                    d dVar = aVar.f5795b;
                    dVar.f5872b = typedArray.getInt(index, dVar.f5872b);
                    d dVar2 = aVar.f5795b;
                    dVar2.f5872b = f5788e[dVar2.f5872b];
                    break;
                case 23:
                    b bVar21 = aVar.f5797d;
                    bVar21.f5831c = typedArray.getLayoutDimension(index, bVar21.f5831c);
                    break;
                case 24:
                    b bVar22 = aVar.f5797d;
                    bVar22.f5804D = typedArray.getDimensionPixelSize(index, bVar22.f5804D);
                    break;
                case 25:
                    b bVar23 = aVar.f5797d;
                    bVar23.f5841h = m6424E(typedArray, index, bVar23.f5841h);
                    break;
                case 26:
                    b bVar24 = aVar.f5797d;
                    bVar24.f5843i = m6424E(typedArray, index, bVar24.f5843i);
                    break;
                case C16177c9.f47433J /* 27 */:
                    b bVar25 = aVar.f5797d;
                    bVar25.f5803C = typedArray.getInt(index, bVar25.f5803C);
                    break;
                case 28:
                    b bVar26 = aVar.f5797d;
                    bVar26.f5805E = typedArray.getDimensionPixelSize(index, bVar26.f5805E);
                    break;
                case C16177c9.f47434K /* 29 */:
                    b bVar27 = aVar.f5797d;
                    bVar27.f5845j = m6424E(typedArray, index, bVar27.f5845j);
                    break;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    b bVar28 = aVar.f5797d;
                    bVar28.f5847k = m6424E(typedArray, index, bVar28.f5847k);
                    break;
                case 31:
                    b bVar29 = aVar.f5797d;
                    bVar29.f5809I = typedArray.getDimensionPixelSize(index, bVar29.f5809I);
                    break;
                case 32:
                    b bVar30 = aVar.f5797d;
                    bVar30.f5853q = m6424E(typedArray, index, bVar30.f5853q);
                    break;
                case 33:
                    b bVar31 = aVar.f5797d;
                    bVar31.f5854r = m6424E(typedArray, index, bVar31.f5854r);
                    break;
                case 34:
                    b bVar32 = aVar.f5797d;
                    bVar32.f5806F = typedArray.getDimensionPixelSize(index, bVar32.f5806F);
                    break;
                case C16177c9.f47435L /* 35 */:
                    b bVar33 = aVar.f5797d;
                    bVar33.f5849m = m6424E(typedArray, index, bVar33.f5849m);
                    break;
                case 36:
                    b bVar34 = aVar.f5797d;
                    bVar34.f5848l = m6424E(typedArray, index, bVar34.f5848l);
                    break;
                case 37:
                    b bVar35 = aVar.f5797d;
                    bVar35.f5858v = typedArray.getFloat(index, bVar35.f5858v);
                    break;
                case C16177c9.f47436M /* 38 */:
                    aVar.f5794a = typedArray.getResourceId(index, aVar.f5794a);
                    break;
                case 39:
                    b bVar36 = aVar.f5797d;
                    bVar36.f5817Q = typedArray.getFloat(index, bVar36.f5817Q);
                    break;
                case 40:
                    b bVar37 = aVar.f5797d;
                    bVar37.f5816P = typedArray.getFloat(index, bVar37.f5816P);
                    break;
                case 41:
                    b bVar38 = aVar.f5797d;
                    bVar38.f5818R = typedArray.getInt(index, bVar38.f5818R);
                    break;
                case C16177c9.f47438O /* 42 */:
                    b bVar39 = aVar.f5797d;
                    bVar39.f5819S = typedArray.getInt(index, bVar39.f5819S);
                    break;
                case 43:
                    d dVar3 = aVar.f5795b;
                    dVar3.f5874d = typedArray.getFloat(index, dVar3.f5874d);
                    break;
                case 44:
                    e eVar = aVar.f5798e;
                    eVar.f5888l = true;
                    eVar.f5889m = typedArray.getDimension(index, eVar.f5889m);
                    break;
                case 45:
                    e eVar2 = aVar.f5798e;
                    eVar2.f5879c = typedArray.getFloat(index, eVar2.f5879c);
                    break;
                case 46:
                    e eVar3 = aVar.f5798e;
                    eVar3.f5880d = typedArray.getFloat(index, eVar3.f5880d);
                    break;
                case 47:
                    e eVar4 = aVar.f5798e;
                    eVar4.f5881e = typedArray.getFloat(index, eVar4.f5881e);
                    break;
                case 48:
                    e eVar5 = aVar.f5798e;
                    eVar5.f5882f = typedArray.getFloat(index, eVar5.f5882f);
                    break;
                case 49:
                    e eVar6 = aVar.f5798e;
                    eVar6.f5883g = typedArray.getDimension(index, eVar6.f5883g);
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    e eVar7 = aVar.f5798e;
                    eVar7.f5884h = typedArray.getDimension(index, eVar7.f5884h);
                    break;
                case 51:
                    e eVar8 = aVar.f5798e;
                    eVar8.f5885i = typedArray.getDimension(index, eVar8.f5885i);
                    break;
                case 52:
                    e eVar9 = aVar.f5798e;
                    eVar9.f5886j = typedArray.getDimension(index, eVar9.f5886j);
                    break;
                case 53:
                    e eVar10 = aVar.f5798e;
                    eVar10.f5887k = typedArray.getDimension(index, eVar10.f5887k);
                    break;
                case 54:
                    b bVar40 = aVar.f5797d;
                    bVar40.f5820T = typedArray.getInt(index, bVar40.f5820T);
                    break;
                case 55:
                    b bVar41 = aVar.f5797d;
                    bVar41.f5821U = typedArray.getInt(index, bVar41.f5821U);
                    break;
                case 56:
                    b bVar42 = aVar.f5797d;
                    bVar42.f5822V = typedArray.getDimensionPixelSize(index, bVar42.f5822V);
                    break;
                case 57:
                    b bVar43 = aVar.f5797d;
                    bVar43.f5823W = typedArray.getDimensionPixelSize(index, bVar43.f5823W);
                    break;
                case 58:
                    b bVar44 = aVar.f5797d;
                    bVar44.f5824X = typedArray.getDimensionPixelSize(index, bVar44.f5824X);
                    break;
                case 59:
                    b bVar45 = aVar.f5797d;
                    bVar45.f5825Y = typedArray.getDimensionPixelSize(index, bVar45.f5825Y);
                    break;
                case 60:
                    e eVar11 = aVar.f5798e;
                    eVar11.f5878b = typedArray.getFloat(index, eVar11.f5878b);
                    break;
                case 61:
                    b bVar46 = aVar.f5797d;
                    bVar46.f5860x = m6424E(typedArray, index, bVar46.f5860x);
                    break;
                case 62:
                    b bVar47 = aVar.f5797d;
                    bVar47.f5861y = typedArray.getDimensionPixelSize(index, bVar47.f5861y);
                    break;
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    b bVar48 = aVar.f5797d;
                    bVar48.f5862z = typedArray.getFloat(index, bVar48.f5862z);
                    break;
                case 64:
                    c cVar = aVar.f5796c;
                    cVar.f5865b = m6424E(typedArray, index, cVar.f5865b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f5796c.f5866c = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f5796c.f5866c = C15012c.f44387c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case 66:
                    aVar.f5796c.f5868e = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f5796c;
                    cVar2.f5870g = typedArray.getFloat(index, cVar2.f5870g);
                    break;
                case 68:
                    d dVar4 = aVar.f5795b;
                    dVar4.f5875e = typedArray.getFloat(index, dVar4.f5875e);
                    break;
                case 69:
                    aVar.f5797d.f5826Z = typedArray.getFloat(index, 1.0f);
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW /* 70 */:
                    aVar.f5797d.f5828a0 = typedArray.getFloat(index, 1.0f);
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW_E /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                    b bVar49 = aVar.f5797d;
                    bVar49.f5830b0 = typedArray.getInt(index, bVar49.f5830b0);
                    break;
                case 73:
                    b bVar50 = aVar.f5797d;
                    bVar50.f5832c0 = typedArray.getDimensionPixelSize(index, bVar50.f5832c0);
                    break;
                case 74:
                    aVar.f5797d.f5838f0 = typedArray.getString(index);
                    break;
                case C23082f.MEDIUM_LIMITED_MAX_APP_NUM /* 75 */:
                    b bVar51 = aVar.f5797d;
                    bVar51.f5846j0 = typedArray.getBoolean(index, bVar51.f5846j0);
                    break;
                case Base64.mimeLineLength /* 76 */:
                    c cVar3 = aVar.f5796c;
                    cVar3.f5867d = typedArray.getInt(index, cVar3.f5867d);
                    break;
                case 77:
                    aVar.f5797d.f5840g0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f5795b;
                    dVar5.f5873c = typedArray.getInt(index, dVar5.f5873c);
                    break;
                case 79:
                    c cVar4 = aVar.f5796c;
                    cVar4.f5869f = typedArray.getFloat(index, cVar4.f5869f);
                    break;
                case 80:
                    b bVar52 = aVar.f5797d;
                    bVar52.f5842h0 = typedArray.getBoolean(index, bVar52.f5842h0);
                    break;
                case 81:
                    b bVar53 = aVar.f5797d;
                    bVar53.f5844i0 = typedArray.getBoolean(index, bVar53.f5844i0);
                    break;
                case 82:
                    Integer.toHexString(index);
                    f5789f.get(index);
                    break;
                default:
                    Integer.toHexString(index);
                    f5789f.get(index);
                    break;
            }
        }
    }

    /* renamed from: G */
    public void m6432G(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f5792c && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f5793d.containsKey(Integer.valueOf(id2))) {
                this.f5793d.put(Integer.valueOf(id2), new a());
            }
            a aVar = (a) this.f5793d.get(Integer.valueOf(id2));
            if (!aVar.f5797d.f5829b) {
                aVar.m6467f(id2, c1493b);
                if (childAt instanceof ConstraintHelper) {
                    aVar.f5797d.f5836e0 = ((ConstraintHelper) childAt).getReferencedIds();
                    if (childAt instanceof Barrier) {
                        Barrier barrier = (Barrier) childAt;
                        aVar.f5797d.f5846j0 = barrier.m6368x();
                        aVar.f5797d.f5830b0 = barrier.getType();
                        aVar.f5797d.f5832c0 = barrier.getMargin();
                    }
                }
                aVar.f5797d.f5829b = true;
            }
            d dVar = aVar.f5795b;
            if (!dVar.f5871a) {
                dVar.f5872b = childAt.getVisibility();
                aVar.f5795b.f5874d = childAt.getAlpha();
                aVar.f5795b.f5871a = true;
            }
            e eVar = aVar.f5798e;
            if (!eVar.f5877a) {
                eVar.f5877a = true;
                eVar.f5878b = childAt.getRotation();
                aVar.f5798e.f5879c = childAt.getRotationX();
                aVar.f5798e.f5880d = childAt.getRotationY();
                aVar.f5798e.f5881e = childAt.getScaleX();
                aVar.f5798e.f5882f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar2 = aVar.f5798e;
                    eVar2.f5883g = pivotX;
                    eVar2.f5884h = pivotY;
                }
                aVar.f5798e.f5885i = childAt.getTranslationX();
                aVar.f5798e.f5886j = childAt.getTranslationY();
                aVar.f5798e.f5887k = childAt.getTranslationZ();
                e eVar3 = aVar.f5798e;
                if (eVar3.f5888l) {
                    eVar3.f5889m = childAt.getElevation();
                }
            }
        }
    }

    /* renamed from: H */
    public void m6433H(C1496a c1496a) {
        for (Integer num : c1496a.f5793d.keySet()) {
            num.intValue();
            a aVar = (a) c1496a.f5793d.get(num);
            if (!this.f5793d.containsKey(num)) {
                this.f5793d.put(num, new a());
            }
            a aVar2 = (a) this.f5793d.get(num);
            b bVar = aVar2.f5797d;
            if (!bVar.f5829b) {
                bVar.m6470a(aVar.f5797d);
            }
            d dVar = aVar2.f5795b;
            if (!dVar.f5871a) {
                dVar.m6474a(aVar.f5795b);
            }
            e eVar = aVar2.f5798e;
            if (!eVar.f5877a) {
                eVar.m6476a(aVar.f5798e);
            }
            c cVar = aVar2.f5796c;
            if (!cVar.f5864a) {
                cVar.m6472a(aVar.f5796c);
            }
            for (String str : aVar.f5799f.keySet()) {
                if (!aVar2.f5799f.containsKey(str)) {
                    aVar2.f5799f.put(str, aVar.f5799f.get(str));
                }
            }
        }
    }

    /* renamed from: I */
    public void m6434I(boolean z11) {
        this.f5792c = z11;
    }

    /* renamed from: J */
    public void m6435J(boolean z11) {
        this.f5790a = z11;
    }

    /* renamed from: K */
    public void m6436K(int i11, int i12) {
        m6456u(i11).f5795b.f5872b = i12;
    }

    /* renamed from: L */
    public final String m6437L(int i11) {
        switch (i11) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    /* renamed from: c */
    public void m6438c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            int id2 = childAt.getId();
            if (!this.f5793d.containsKey(Integer.valueOf(id2))) {
                AbstractC1436a.m5746c(childAt);
            } else {
                if (this.f5792c && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f5793d.containsKey(Integer.valueOf(id2))) {
                    ConstraintAttribute.m6373h(childAt, ((a) this.f5793d.get(Integer.valueOf(id2))).f5799f);
                }
            }
        }
    }

    /* renamed from: d */
    public void m6439d(ConstraintLayout constraintLayout) {
        m6441f(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: e */
    public void m6440e(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.C1493b c1493b, SparseArray sparseArray) {
        int id2 = constraintHelper.getId();
        if (this.f5793d.containsKey(Integer.valueOf(id2))) {
            a aVar = (a) this.f5793d.get(Integer.valueOf(id2));
            if (constraintWidget instanceof C17384b) {
                constraintHelper.mo5642o(aVar, (C17384b) constraintWidget, c1493b, sparseArray);
            }
        }
    }

    /* renamed from: f */
    public void m6441f(ConstraintLayout constraintLayout, boolean z11) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f5793d.keySet());
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            int id2 = childAt.getId();
            if (!this.f5793d.containsKey(Integer.valueOf(id2))) {
                AbstractC1436a.m5746c(childAt);
            } else {
                if (this.f5792c && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1 && this.f5793d.containsKey(Integer.valueOf(id2))) {
                    hashSet.remove(Integer.valueOf(id2));
                    a aVar = (a) this.f5793d.get(Integer.valueOf(id2));
                    if (childAt instanceof Barrier) {
                        aVar.f5797d.f5834d0 = 1;
                    }
                    int i12 = aVar.f5797d.f5834d0;
                    if (i12 != -1 && i12 == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id2);
                        barrier.setType(aVar.f5797d.f5830b0);
                        barrier.setMargin(aVar.f5797d.f5832c0);
                        barrier.setAllowsGoneWidget(aVar.f5797d.f5846j0);
                        b bVar = aVar.f5797d;
                        int[] iArr = bVar.f5836e0;
                        if (iArr != null) {
                            barrier.setReferencedIds(iArr);
                        } else {
                            String str = bVar.f5838f0;
                            if (str != null) {
                                bVar.f5836e0 = m6453r(barrier, str);
                                barrier.setReferencedIds(aVar.f5797d.f5836e0);
                            }
                        }
                    }
                    ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) childAt.getLayoutParams();
                    c1493b.m6415c();
                    aVar.m6465d(c1493b);
                    if (z11) {
                        ConstraintAttribute.m6373h(childAt, aVar.f5799f);
                    }
                    childAt.setLayoutParams(c1493b);
                    d dVar = aVar.f5795b;
                    if (dVar.f5873c == 0) {
                        childAt.setVisibility(dVar.f5872b);
                    }
                    childAt.setAlpha(aVar.f5795b.f5874d);
                    childAt.setRotation(aVar.f5798e.f5878b);
                    childAt.setRotationX(aVar.f5798e.f5879c);
                    childAt.setRotationY(aVar.f5798e.f5880d);
                    childAt.setScaleX(aVar.f5798e.f5881e);
                    childAt.setScaleY(aVar.f5798e.f5882f);
                    if (!Float.isNaN(aVar.f5798e.f5883g)) {
                        childAt.setPivotX(aVar.f5798e.f5883g);
                    }
                    if (!Float.isNaN(aVar.f5798e.f5884h)) {
                        childAt.setPivotY(aVar.f5798e.f5884h);
                    }
                    childAt.setTranslationX(aVar.f5798e.f5885i);
                    childAt.setTranslationY(aVar.f5798e.f5886j);
                    childAt.setTranslationZ(aVar.f5798e.f5887k);
                    e eVar = aVar.f5798e;
                    if (eVar.f5888l) {
                        childAt.setElevation(eVar.f5889m);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = (a) this.f5793d.get(num);
            int i13 = aVar2.f5797d.f5834d0;
            if (i13 != -1 && i13 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                b bVar2 = aVar2.f5797d;
                int[] iArr2 = bVar2.f5836e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar2.f5838f0;
                    if (str2 != null) {
                        bVar2.f5836e0 = m6453r(barrier2, str2);
                        barrier2.setReferencedIds(aVar2.f5797d.f5836e0);
                    }
                }
                barrier2.setType(aVar2.f5797d.f5830b0);
                barrier2.setMargin(aVar2.f5797d.f5832c0);
                ConstraintLayout.C1493b c1493bGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.m6394w();
                aVar2.m6465d(c1493bGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, c1493bGenerateDefaultLayoutParams);
            }
            if (aVar2.f5797d.f5827a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.C1493b c1493bGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar2.m6465d(c1493bGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, c1493bGenerateDefaultLayoutParams2);
            }
        }
    }

    /* renamed from: g */
    public void m6442g(int i11, ConstraintLayout.C1493b c1493b) {
        if (this.f5793d.containsKey(Integer.valueOf(i11))) {
            ((a) this.f5793d.get(Integer.valueOf(i11))).m6465d(c1493b);
        }
    }

    /* renamed from: h */
    public void m6443h(int i11, int i12) {
        if (this.f5793d.containsKey(Integer.valueOf(i11))) {
            a aVar = (a) this.f5793d.get(Integer.valueOf(i11));
            switch (i12) {
                case 1:
                    b bVar = aVar.f5797d;
                    bVar.f5843i = -1;
                    bVar.f5841h = -1;
                    bVar.f5804D = -1;
                    bVar.f5810J = -1;
                    return;
                case 2:
                    b bVar2 = aVar.f5797d;
                    bVar2.f5847k = -1;
                    bVar2.f5845j = -1;
                    bVar2.f5805E = -1;
                    bVar2.f5812L = -1;
                    return;
                case 3:
                    b bVar3 = aVar.f5797d;
                    bVar3.f5849m = -1;
                    bVar3.f5848l = -1;
                    bVar3.f5806F = -1;
                    bVar3.f5811K = -1;
                    return;
                case 4:
                    b bVar4 = aVar.f5797d;
                    bVar4.f5850n = -1;
                    bVar4.f5851o = -1;
                    bVar4.f5807G = -1;
                    bVar4.f5813M = -1;
                    return;
                case 5:
                    aVar.f5797d.f5852p = -1;
                    return;
                case 6:
                    b bVar5 = aVar.f5797d;
                    bVar5.f5853q = -1;
                    bVar5.f5854r = -1;
                    bVar5.f5809I = -1;
                    bVar5.f5815O = -1;
                    return;
                case 7:
                    b bVar6 = aVar.f5797d;
                    bVar6.f5855s = -1;
                    bVar6.f5856t = -1;
                    bVar6.f5808H = -1;
                    bVar6.f5814N = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    /* renamed from: i */
    public void m6444i(Context context, int i11) {
        m6445j((ConstraintLayout) LayoutInflater.from(context).inflate(i11, (ViewGroup) null));
    }

    /* renamed from: j */
    public void m6445j(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f5793d.clear();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f5792c && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f5793d.containsKey(Integer.valueOf(id2))) {
                this.f5793d.put(Integer.valueOf(id2), new a());
            }
            a aVar = (a) this.f5793d.get(Integer.valueOf(id2));
            aVar.f5799f = ConstraintAttribute.m6371b(this.f5791b, childAt);
            aVar.m6467f(id2, c1493b);
            aVar.f5795b.f5872b = childAt.getVisibility();
            aVar.f5795b.f5874d = childAt.getAlpha();
            aVar.f5798e.f5878b = childAt.getRotation();
            aVar.f5798e.f5879c = childAt.getRotationX();
            aVar.f5798e.f5880d = childAt.getRotationY();
            aVar.f5798e.f5881e = childAt.getScaleX();
            aVar.f5798e.f5882f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                e eVar = aVar.f5798e;
                eVar.f5883g = pivotX;
                eVar.f5884h = pivotY;
            }
            aVar.f5798e.f5885i = childAt.getTranslationX();
            aVar.f5798e.f5886j = childAt.getTranslationY();
            aVar.f5798e.f5887k = childAt.getTranslationZ();
            e eVar2 = aVar.f5798e;
            if (eVar2.f5888l) {
                eVar2.f5889m = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                aVar.f5797d.f5846j0 = barrier.m6368x();
                aVar.f5797d.f5836e0 = barrier.getReferencedIds();
                aVar.f5797d.f5830b0 = barrier.getType();
                aVar.f5797d.f5832c0 = barrier.getMargin();
            }
        }
    }

    /* renamed from: k */
    public void m6446k(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f5793d.clear();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraints.getChildAt(i11);
            Constraints.C1495a c1495a = (Constraints.C1495a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f5792c && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f5793d.containsKey(Integer.valueOf(id2))) {
                this.f5793d.put(Integer.valueOf(id2), new a());
            }
            a aVar = (a) this.f5793d.get(Integer.valueOf(id2));
            if (childAt instanceof ConstraintHelper) {
                aVar.m6469h((ConstraintHelper) childAt, id2, c1495a);
            }
            aVar.m6468g(id2, c1495a);
        }
    }

    /* renamed from: l */
    public void m6447l(int i11, int i12, int i13, int i14) {
        if (!this.f5793d.containsKey(Integer.valueOf(i11))) {
            this.f5793d.put(Integer.valueOf(i11), new a());
        }
        a aVar = (a) this.f5793d.get(Integer.valueOf(i11));
        switch (i12) {
            case 1:
                if (i14 == 1) {
                    b bVar = aVar.f5797d;
                    bVar.f5841h = i13;
                    bVar.f5843i = -1;
                    return;
                } else if (i14 == 2) {
                    b bVar2 = aVar.f5797d;
                    bVar2.f5843i = i13;
                    bVar2.f5841h = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + m6437L(i14) + " undefined");
                }
            case 2:
                if (i14 == 1) {
                    b bVar3 = aVar.f5797d;
                    bVar3.f5845j = i13;
                    bVar3.f5847k = -1;
                    return;
                } else if (i14 == 2) {
                    b bVar4 = aVar.f5797d;
                    bVar4.f5847k = i13;
                    bVar4.f5845j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                }
            case 3:
                if (i14 == 3) {
                    b bVar5 = aVar.f5797d;
                    bVar5.f5848l = i13;
                    bVar5.f5849m = -1;
                    bVar5.f5852p = -1;
                    return;
                }
                if (i14 == 4) {
                    b bVar6 = aVar.f5797d;
                    bVar6.f5849m = i13;
                    bVar6.f5848l = -1;
                    bVar6.f5852p = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
            case 4:
                if (i14 == 4) {
                    b bVar7 = aVar.f5797d;
                    bVar7.f5851o = i13;
                    bVar7.f5850n = -1;
                    bVar7.f5852p = -1;
                    return;
                }
                if (i14 == 3) {
                    b bVar8 = aVar.f5797d;
                    bVar8.f5850n = i13;
                    bVar8.f5851o = -1;
                    bVar8.f5852p = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
            case 5:
                if (i14 != 5) {
                    throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                }
                b bVar9 = aVar.f5797d;
                bVar9.f5852p = i13;
                bVar9.f5851o = -1;
                bVar9.f5850n = -1;
                bVar9.f5848l = -1;
                bVar9.f5849m = -1;
                return;
            case 6:
                if (i14 == 6) {
                    b bVar10 = aVar.f5797d;
                    bVar10.f5854r = i13;
                    bVar10.f5853q = -1;
                    return;
                } else if (i14 == 7) {
                    b bVar11 = aVar.f5797d;
                    bVar11.f5853q = i13;
                    bVar11.f5854r = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                }
            case 7:
                if (i14 == 7) {
                    b bVar12 = aVar.f5797d;
                    bVar12.f5856t = i13;
                    bVar12.f5855s = -1;
                    return;
                } else if (i14 == 6) {
                    b bVar13 = aVar.f5797d;
                    bVar13.f5855s = i13;
                    bVar13.f5856t = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                }
            default:
                throw new IllegalArgumentException(m6437L(i12) + " to " + m6437L(i14) + " unknown");
        }
    }

    /* renamed from: m */
    public void m6448m(int i11, int i12, int i13, int i14, int i15) {
        if (!this.f5793d.containsKey(Integer.valueOf(i11))) {
            this.f5793d.put(Integer.valueOf(i11), new a());
        }
        a aVar = (a) this.f5793d.get(Integer.valueOf(i11));
        switch (i12) {
            case 1:
                if (i14 == 1) {
                    b bVar = aVar.f5797d;
                    bVar.f5841h = i13;
                    bVar.f5843i = -1;
                } else {
                    if (i14 != 2) {
                        throw new IllegalArgumentException("Left to " + m6437L(i14) + " undefined");
                    }
                    b bVar2 = aVar.f5797d;
                    bVar2.f5843i = i13;
                    bVar2.f5841h = -1;
                }
                aVar.f5797d.f5804D = i15;
                return;
            case 2:
                if (i14 == 1) {
                    b bVar3 = aVar.f5797d;
                    bVar3.f5845j = i13;
                    bVar3.f5847k = -1;
                } else {
                    if (i14 != 2) {
                        throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                    }
                    b bVar4 = aVar.f5797d;
                    bVar4.f5847k = i13;
                    bVar4.f5845j = -1;
                }
                aVar.f5797d.f5805E = i15;
                return;
            case 3:
                if (i14 == 3) {
                    b bVar5 = aVar.f5797d;
                    bVar5.f5848l = i13;
                    bVar5.f5849m = -1;
                    bVar5.f5852p = -1;
                } else {
                    if (i14 != 4) {
                        throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                    }
                    b bVar6 = aVar.f5797d;
                    bVar6.f5849m = i13;
                    bVar6.f5848l = -1;
                    bVar6.f5852p = -1;
                }
                aVar.f5797d.f5806F = i15;
                return;
            case 4:
                if (i14 == 4) {
                    b bVar7 = aVar.f5797d;
                    bVar7.f5851o = i13;
                    bVar7.f5850n = -1;
                    bVar7.f5852p = -1;
                } else {
                    if (i14 != 3) {
                        throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                    }
                    b bVar8 = aVar.f5797d;
                    bVar8.f5850n = i13;
                    bVar8.f5851o = -1;
                    bVar8.f5852p = -1;
                }
                aVar.f5797d.f5807G = i15;
                return;
            case 5:
                if (i14 != 5) {
                    throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                }
                b bVar9 = aVar.f5797d;
                bVar9.f5852p = i13;
                bVar9.f5851o = -1;
                bVar9.f5850n = -1;
                bVar9.f5848l = -1;
                bVar9.f5849m = -1;
                return;
            case 6:
                if (i14 == 6) {
                    b bVar10 = aVar.f5797d;
                    bVar10.f5854r = i13;
                    bVar10.f5853q = -1;
                } else {
                    if (i14 != 7) {
                        throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                    }
                    b bVar11 = aVar.f5797d;
                    bVar11.f5853q = i13;
                    bVar11.f5854r = -1;
                }
                aVar.f5797d.f5809I = i15;
                return;
            case 7:
                if (i14 == 7) {
                    b bVar12 = aVar.f5797d;
                    bVar12.f5856t = i13;
                    bVar12.f5855s = -1;
                } else {
                    if (i14 != 6) {
                        throw new IllegalArgumentException("right to " + m6437L(i14) + " undefined");
                    }
                    b bVar13 = aVar.f5797d;
                    bVar13.f5855s = i13;
                    bVar13.f5856t = -1;
                }
                aVar.f5797d.f5808H = i15;
                return;
            default:
                throw new IllegalArgumentException(m6437L(i12) + " to " + m6437L(i14) + " unknown");
        }
    }

    /* renamed from: n */
    public void m6449n(int i11, int i12, int i13, float f11) {
        b bVar = m6456u(i11).f5797d;
        bVar.f5860x = i12;
        bVar.f5861y = i13;
        bVar.f5862z = f11;
    }

    /* renamed from: o */
    public void m6450o(int i11, int i12) {
        m6456u(i11).f5797d.f5833d = i12;
    }

    /* renamed from: p */
    public void m6451p(int i11, int i12) {
        m6456u(i11).f5797d.f5823W = i12;
    }

    /* renamed from: q */
    public void m6452q(int i11, int i12) {
        m6456u(i11).f5797d.f5831c = i12;
    }

    /* renamed from: r */
    public final int[] m6453r(View view, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        Object objM6400h;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < strArrSplit.length) {
            String strTrim = strArrSplit[i11].trim();
            try {
                iIntValue = AbstractC17648c.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objM6400h = ((ConstraintLayout) view.getParent()).m6400h(0, strTrim)) != null && (objM6400h instanceof Integer)) {
                iIntValue = ((Integer) objM6400h).intValue();
            }
            iArr[i12] = iIntValue;
            i11++;
            i12++;
        }
        return i12 != strArrSplit.length ? Arrays.copyOf(iArr, i12) : iArr;
    }

    /* renamed from: s */
    public void m6454s(int i11, int i12, int i13, int i14, int[] iArr, float[] fArr, int i15) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            m6456u(iArr[0]).f5797d.f5816P = fArr[0];
        }
        m6456u(iArr[0]).f5797d.f5819S = i15;
        m6448m(iArr[0], 3, i11, i12, 0);
        for (int i16 = 1; i16 < iArr.length; i16++) {
            int i17 = i16 - 1;
            m6448m(iArr[i16], 3, iArr[i17], 4, 0);
            m6448m(iArr[i17], 4, iArr[i16], 3, 0);
            if (fArr != null) {
                m6456u(iArr[i16]).f5797d.f5816P = fArr[i16];
            }
        }
        m6448m(iArr[iArr.length - 1], 4, i13, i14, 0);
    }

    /* renamed from: t */
    public final a m6455t(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52319r);
        m6431F(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: u */
    public final a m6456u(int i11) {
        if (!this.f5793d.containsKey(Integer.valueOf(i11))) {
            this.f5793d.put(Integer.valueOf(i11), new a());
        }
        return (a) this.f5793d.get(Integer.valueOf(i11));
    }

    /* renamed from: v */
    public a m6457v(int i11) {
        if (this.f5793d.containsKey(Integer.valueOf(i11))) {
            return (a) this.f5793d.get(Integer.valueOf(i11));
        }
        return null;
    }

    /* renamed from: w */
    public int m6458w(int i11) {
        return m6456u(i11).f5797d.f5833d;
    }

    /* renamed from: x */
    public int[] m6459x() {
        Integer[] numArr = (Integer[]) this.f5793d.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = numArr[i11].intValue();
        }
        return iArr;
    }

    /* renamed from: y */
    public a m6460y(int i11) {
        return m6456u(i11);
    }

    /* renamed from: z */
    public int m6461z(int i11) {
        return m6456u(i11).f5795b.f5872b;
    }
}
