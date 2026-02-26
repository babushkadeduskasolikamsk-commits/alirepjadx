package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.AbstractC1453r;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.orange.model.NameSpaceDO;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p255h2.C15012c;

/* renamed from: androidx.constraintlayout.motion.widget.m */
/* loaded from: classes3.dex */
public class C1448m implements Comparable {

    /* renamed from: C */
    public static String[] f5045C = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: c */
    public int f5050c;

    /* renamed from: p */
    public C15012c f5063p;

    /* renamed from: r */
    public float f5065r;

    /* renamed from: s */
    public float f5066s;

    /* renamed from: t */
    public float f5067t;

    /* renamed from: u */
    public float f5068u;

    /* renamed from: v */
    public float f5069v;

    /* renamed from: a */
    public float f5048a = 1.0f;

    /* renamed from: b */
    public int f5049b = 0;

    /* renamed from: d */
    public boolean f5051d = false;

    /* renamed from: e */
    public float f5052e = 0.0f;

    /* renamed from: f */
    public float f5053f = 0.0f;

    /* renamed from: g */
    public float f5054g = 0.0f;

    /* renamed from: h */
    public float f5055h = 0.0f;

    /* renamed from: i */
    public float f5056i = 1.0f;

    /* renamed from: j */
    public float f5057j = 1.0f;

    /* renamed from: k */
    public float f5058k = Float.NaN;

    /* renamed from: l */
    public float f5059l = Float.NaN;

    /* renamed from: m */
    public float f5060m = 0.0f;

    /* renamed from: n */
    public float f5061n = 0.0f;

    /* renamed from: o */
    public float f5062o = 0.0f;

    /* renamed from: q */
    public int f5064q = 0;

    /* renamed from: w */
    public float f5070w = Float.NaN;

    /* renamed from: x */
    public float f5071x = Float.NaN;

    /* renamed from: y */
    public LinkedHashMap f5072y = new LinkedHashMap();

    /* renamed from: z */
    public int f5073z = 0;

    /* renamed from: A */
    public double[] f5046A = new double[18];

    /* renamed from: B */
    public double[] f5047B = new double[18];

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public void m5763a(HashMap map, int i11) {
        for (String str : map.keySet()) {
            AbstractC1453r abstractC1453r = (AbstractC1453r) map.get(str);
            str.getClass();
            char c11 = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c11 = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c11 = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c11 = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c11 = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals(UCCore.EVENT_PROGRESS)) {
                        c11 = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c11 = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c11 = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c11 = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c11 = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        c11 = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c11 = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c11 = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c11 = '\r';
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5054g) ? 0.0f : this.f5054g);
                    break;
                case 1:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5055h) ? 0.0f : this.f5055h);
                    break;
                case 2:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5060m) ? 0.0f : this.f5060m);
                    break;
                case 3:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5061n) ? 0.0f : this.f5061n);
                    break;
                case 4:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5062o) ? 0.0f : this.f5062o);
                    break;
                case 5:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5071x) ? 0.0f : this.f5071x);
                    break;
                case 6:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5056i) ? 1.0f : this.f5056i);
                    break;
                case 7:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5057j) ? 1.0f : this.f5057j);
                    break;
                case '\b':
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5058k) ? 0.0f : this.f5058k);
                    break;
                case '\t':
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5059l) ? 0.0f : this.f5059l);
                    break;
                case '\n':
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5053f) ? 0.0f : this.f5053f);
                    break;
                case 11:
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5052e) ? 0.0f : this.f5052e);
                    break;
                case '\f':
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5070w) ? 0.0f : this.f5070w);
                    break;
                case '\r':
                    abstractC1453r.mo5887e(i11, Float.isNaN(this.f5048a) ? 1.0f : this.f5048a);
                    break;
                default:
                    if (str.startsWith(NameSpaceDO.TYPE_CUSTOM)) {
                        String str2 = str.split(",")[1];
                        if (this.f5072y.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f5072y.get(str2);
                            if (abstractC1453r instanceof AbstractC1453r.b) {
                                ((AbstractC1453r.b) abstractC1453r).m5891i(i11, constraintAttribute);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " splineSet not a CustomSet frame = " + i11 + ", value" + constraintAttribute.m6375d() + abstractC1453r);
                                break;
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN customName " + str2);
                            break;
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    }
            }
        }
    }

    /* renamed from: b */
    public void m5764b(View view) {
        this.f5050c = view.getVisibility();
        this.f5048a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f5051d = false;
        this.f5052e = view.getElevation();
        this.f5053f = view.getRotation();
        this.f5054g = view.getRotationX();
        this.f5055h = view.getRotationY();
        this.f5056i = view.getScaleX();
        this.f5057j = view.getScaleY();
        this.f5058k = view.getPivotX();
        this.f5059l = view.getPivotY();
        this.f5060m = view.getTranslationX();
        this.f5061n = view.getTranslationY();
        this.f5062o = view.getTranslationZ();
    }

    /* renamed from: c */
    public void m5765c(C1496a.a aVar) {
        C1496a.d dVar = aVar.f5795b;
        int i11 = dVar.f5873c;
        this.f5049b = i11;
        int i12 = dVar.f5872b;
        this.f5050c = i12;
        this.f5048a = (i12 == 0 || i11 != 0) ? dVar.f5874d : 0.0f;
        C1496a.e eVar = aVar.f5798e;
        this.f5051d = eVar.f5888l;
        this.f5052e = eVar.f5889m;
        this.f5053f = eVar.f5878b;
        this.f5054g = eVar.f5879c;
        this.f5055h = eVar.f5880d;
        this.f5056i = eVar.f5881e;
        this.f5057j = eVar.f5882f;
        this.f5058k = eVar.f5883g;
        this.f5059l = eVar.f5884h;
        this.f5060m = eVar.f5885i;
        this.f5061n = eVar.f5886j;
        this.f5062o = eVar.f5887k;
        this.f5063p = C15012c.m52466c(aVar.f5796c.f5866c);
        C1496a.c cVar = aVar.f5796c;
        this.f5070w = cVar.f5870g;
        this.f5064q = cVar.f5868e;
        this.f5071x = aVar.f5795b.f5875e;
        for (String str : aVar.f5799f.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) aVar.f5799f.get(str);
            if (constraintAttribute.m6374c() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f5072y.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1448m c1448m) {
        return Float.compare(this.f5065r, c1448m.f5065r);
    }

    /* renamed from: i */
    public final boolean m5767i(float f11, float f12) {
        return (Float.isNaN(f11) || Float.isNaN(f12)) ? Float.isNaN(f11) != Float.isNaN(f12) : Math.abs(f11 - f12) > 1.0E-6f;
    }

    /* renamed from: j */
    public void m5768j(C1448m c1448m, HashSet hashSet) {
        if (m5767i(this.f5048a, c1448m.f5048a)) {
            hashSet.add("alpha");
        }
        if (m5767i(this.f5052e, c1448m.f5052e)) {
            hashSet.add("elevation");
        }
        int i11 = this.f5050c;
        int i12 = c1448m.f5050c;
        if (i11 != i12 && this.f5049b == 0 && (i11 == 0 || i12 == 0)) {
            hashSet.add("alpha");
        }
        if (m5767i(this.f5053f, c1448m.f5053f)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f5070w) || !Float.isNaN(c1448m.f5070w)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f5071x) || !Float.isNaN(c1448m.f5071x)) {
            hashSet.add(UCCore.EVENT_PROGRESS);
        }
        if (m5767i(this.f5054g, c1448m.f5054g)) {
            hashSet.add("rotationX");
        }
        if (m5767i(this.f5055h, c1448m.f5055h)) {
            hashSet.add("rotationY");
        }
        if (m5767i(this.f5058k, c1448m.f5058k)) {
            hashSet.add("transformPivotX");
        }
        if (m5767i(this.f5059l, c1448m.f5059l)) {
            hashSet.add("transformPivotY");
        }
        if (m5767i(this.f5056i, c1448m.f5056i)) {
            hashSet.add("scaleX");
        }
        if (m5767i(this.f5057j, c1448m.f5057j)) {
            hashSet.add("scaleY");
        }
        if (m5767i(this.f5060m, c1448m.f5060m)) {
            hashSet.add("translationX");
        }
        if (m5767i(this.f5061n, c1448m.f5061n)) {
            hashSet.add("translationY");
        }
        if (m5767i(this.f5062o, c1448m.f5062o)) {
            hashSet.add("translationZ");
        }
    }

    /* renamed from: k */
    public void m5769k(float f11, float f12, float f13, float f14) {
        this.f5066s = f11;
        this.f5067t = f12;
        this.f5068u = f13;
        this.f5069v = f14;
    }

    /* renamed from: l */
    public void m5770l(View view) {
        m5769k(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m5764b(view);
    }

    /* renamed from: m */
    public void m5771m(ConstraintWidget constraintWidget, C1496a c1496a, int i11) {
        m5769k(constraintWidget.m6083V(), constraintWidget.m6085W(), constraintWidget.m6081U(), constraintWidget.m6142y());
        m5765c(c1496a.m6460y(i11));
    }
}
