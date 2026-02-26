package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C1496a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p255h2.C15012c;
import p352k2.AbstractC17648c;
import p352k2.AbstractC17649d;
import p352k2.C17650e;

/* renamed from: androidx.constraintlayout.motion.widget.q */
/* loaded from: classes3.dex */
public class C1452q {

    /* renamed from: a */
    public final MotionLayout f5118a;

    /* renamed from: n */
    public MotionEvent f5131n;

    /* renamed from: q */
    public MotionLayout.InterfaceC1432f f5134q;

    /* renamed from: r */
    public boolean f5135r;

    /* renamed from: s */
    public float f5136s;

    /* renamed from: t */
    public float f5137t;

    /* renamed from: b */
    public C17650e f5119b = null;

    /* renamed from: c */
    public b f5120c = null;

    /* renamed from: d */
    public boolean f5121d = false;

    /* renamed from: e */
    public ArrayList f5122e = new ArrayList();

    /* renamed from: f */
    public b f5123f = null;

    /* renamed from: g */
    public ArrayList f5124g = new ArrayList();

    /* renamed from: h */
    public SparseArray f5125h = new SparseArray();

    /* renamed from: i */
    public HashMap f5126i = new HashMap();

    /* renamed from: j */
    public SparseIntArray f5127j = new SparseIntArray();

    /* renamed from: k */
    public boolean f5128k = false;

    /* renamed from: l */
    public int f5129l = 400;

    /* renamed from: m */
    public int f5130m = 0;

    /* renamed from: o */
    public boolean f5132o = false;

    /* renamed from: p */
    public boolean f5133p = false;

    /* renamed from: androidx.constraintlayout.motion.widget.q$a */
    public class a implements Interpolator {

        /* renamed from: a */
        public final /* synthetic */ C15012c f5138a;

        public a(C15012c c15012c) {
            this.f5138a = c15012c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            return (float) this.f5138a.mo52467a(f11);
        }
    }

    public C1452q(Context context, MotionLayout motionLayout, int i11) throws XmlPullParserException, Resources.NotFoundException, IOException {
        this.f5118a = motionLayout;
        m5812C(context, i11);
        this.f5125h.put(AbstractC17648c.f51988a, new C1496a());
        this.f5126i.put("motion_base", Integer.valueOf(AbstractC17648c.f51988a));
    }

    /* renamed from: P */
    public static String m5805P(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    /* renamed from: A */
    public final boolean m5810A(int i11) {
        int i12 = this.f5127j.get(i11);
        int size = this.f5127j.size();
        while (i12 > 0) {
            if (i12 == i11) {
                return true;
            }
            int i13 = size - 1;
            if (size < 0) {
                return true;
            }
            i12 = this.f5127j.get(i12);
            size = i13;
        }
        return false;
    }

    /* renamed from: B */
    public final boolean m5811B() {
        return this.f5134q != null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: C */
    public final void m5812C(Context context, int i11) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            b bVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    if (this.f5128k) {
                        System.out.println("parsing = " + name);
                    }
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m5813D(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                bVar.f5150k.add(new C1443h(context, xml));
                                break;
                            } else {
                                break;
                            }
                        case 269306229:
                            if (name.equals("Transition")) {
                                ArrayList arrayList = this.f5122e;
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f5120c == null && !bVar.f5141b) {
                                    this.f5120c = bVar;
                                    if (bVar.f5151l != null) {
                                        this.f5120c.f5151l.m5923p(this.f5135r);
                                    }
                                }
                                if (bVar.f5141b) {
                                    if (bVar.f5142c == -1) {
                                        this.f5123f = bVar;
                                    } else {
                                        this.f5124g.add(bVar);
                                    }
                                    this.f5122e.remove(bVar);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick")) {
                                bVar.m5873t(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (bVar == null) {
                                    context.getResources().getResourceEntryName(i11);
                                    xml.getLineNumber();
                                }
                                bVar.f5151l = new C1455t(context, this.f5118a, xml);
                                break;
                            } else {
                                break;
                            }
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                m5814E(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.f5119b = new C17650e(context, xml);
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (XmlPullParserException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: D */
    public final void m5813D(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C1496a c1496a = new C1496a();
        c1496a.m6434I(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iM5836o = -1;
        int iM5836o2 = -1;
        for (int i11 = 0; i11 < attributeCount; i11++) {
            String attributeName = xmlPullParser.getAttributeName(i11);
            String attributeValue = xmlPullParser.getAttributeValue(i11);
            if (this.f5128k) {
                System.out.println("id string = " + attributeValue);
            }
            attributeName.getClass();
            if (attributeName.equals("deriveConstraintsFrom")) {
                iM5836o2 = m5836o(context, attributeValue);
            } else if (attributeName.equals("id")) {
                iM5836o = m5836o(context, attributeValue);
                this.f5126i.put(m5805P(attributeValue), Integer.valueOf(iM5836o));
            }
        }
        if (iM5836o != -1) {
            if (this.f5118a.f4940V != 0) {
                c1496a.m6435J(true);
            }
            c1496a.m6430D(context, xmlPullParser);
            if (iM5836o2 != -1) {
                this.f5127j.put(iM5836o, iM5836o2);
            }
            this.f5125h.put(iM5836o, c1496a);
        }
    }

    /* renamed from: E */
    public final void m5814E(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC17649d.f52301o5);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == AbstractC17649d.f52309p5) {
                this.f5129l = typedArrayObtainStyledAttributes.getInt(index, this.f5129l);
            } else if (index == AbstractC17649d.f52317q5) {
                this.f5130m = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: F */
    public void m5815F(float f11, float f12) {
        b bVar = this.f5120c;
        if (bVar == null || bVar.f5151l == null) {
            return;
        }
        this.f5120c.f5151l.m5920m(f11, f12);
    }

    /* renamed from: G */
    public void m5816G(float f11, float f12) {
        b bVar = this.f5120c;
        if (bVar == null || bVar.f5151l == null) {
            return;
        }
        this.f5120c.f5151l.m5921n(f11, f12);
    }

    /* renamed from: H */
    public void m5817H(MotionEvent motionEvent, int i11, MotionLayout motionLayout) {
        MotionLayout.InterfaceC1432f interfaceC1432f;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f5134q == null) {
            this.f5134q = this.f5118a.m5693k0();
        }
        this.f5134q.mo5731m(motionEvent);
        if (i11 != -1) {
            int action = motionEvent.getAction();
            boolean z11 = false;
            if (action == 0) {
                this.f5136s = motionEvent.getRawX();
                this.f5137t = motionEvent.getRawY();
                this.f5131n = motionEvent;
                this.f5132o = false;
                if (this.f5120c.f5151l != null) {
                    RectF rectFM5912e = this.f5120c.f5151l.m5912e(this.f5118a, rectF);
                    if (rectFM5912e != null && !rectFM5912e.contains(this.f5131n.getX(), this.f5131n.getY())) {
                        this.f5131n = null;
                        this.f5132o = true;
                        return;
                    }
                    RectF rectFM5917j = this.f5120c.f5151l.m5917j(this.f5118a, rectF);
                    if (rectFM5917j == null || rectFM5917j.contains(this.f5131n.getX(), this.f5131n.getY())) {
                        this.f5133p = false;
                    } else {
                        this.f5133p = true;
                    }
                    this.f5120c.f5151l.m5922o(this.f5136s, this.f5137t);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f5132o) {
                float rawY = motionEvent.getRawY() - this.f5137t;
                float rawX = motionEvent.getRawX() - this.f5136s;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f5131n) == null) {
                    return;
                }
                b bVarM5828g = m5828g(i11, rawX, rawY, motionEvent2);
                if (bVarM5828g != null) {
                    motionLayout.setTransition(bVarM5828g);
                    RectF rectFM5917j2 = this.f5120c.f5151l.m5917j(this.f5118a, rectF);
                    if (rectFM5917j2 != null && !rectFM5917j2.contains(this.f5131n.getX(), this.f5131n.getY())) {
                        z11 = true;
                    }
                    this.f5133p = z11;
                    this.f5120c.f5151l.m5924q(this.f5136s, this.f5137t);
                }
            }
        }
        if (this.f5132o) {
            return;
        }
        b bVar = this.f5120c;
        if (bVar != null && bVar.f5151l != null && !this.f5133p) {
            this.f5120c.f5151l.m5919l(motionEvent, this.f5134q, i11, this);
        }
        this.f5136s = motionEvent.getRawX();
        this.f5137t = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (interfaceC1432f = this.f5134q) == null) {
            return;
        }
        interfaceC1432f.mo5730l();
        this.f5134q = null;
        int i12 = motionLayout.f4902B;
        if (i12 != -1) {
            m5827f(motionLayout, i12);
        }
    }

    /* renamed from: I */
    public final void m5818I(int i11) {
        int i12 = this.f5127j.get(i11);
        if (i12 > 0) {
            m5818I(this.f5127j.get(i11));
            C1496a c1496a = (C1496a) this.f5125h.get(i11);
            C1496a c1496a2 = (C1496a) this.f5125h.get(i12);
            if (c1496a2 != null) {
                c1496a.m6433H(c1496a2);
                this.f5127j.put(i11, -1);
            } else {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + AbstractC1436a.m5745b(this.f5118a.getContext(), i12));
            }
        }
    }

    /* renamed from: J */
    public void m5819J(MotionLayout motionLayout) {
        for (int i11 = 0; i11 < this.f5125h.size(); i11++) {
            int iKeyAt = this.f5125h.keyAt(i11);
            if (m5810A(iKeyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m5818I(iKeyAt);
        }
        for (int i12 = 0; i12 < this.f5125h.size(); i12++) {
            ((C1496a) this.f5125h.valueAt(i12)).m6432G(motionLayout);
        }
    }

    /* renamed from: K */
    public void m5820K(int i11) {
        b bVar = this.f5120c;
        if (bVar != null) {
            bVar.m5872F(i11);
        } else {
            this.f5129l = i11;
        }
    }

    /* renamed from: L */
    public void m5821L(boolean z11) {
        this.f5135r = z11;
        b bVar = this.f5120c;
        if (bVar == null || bVar.f5151l == null) {
            return;
        }
        this.f5120c.f5151l.m5923p(this.f5135r);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5822M(int r7, int r8) {
        /*
            r6 = this;
            k2.e r0 = r6.f5119b
            r1 = -1
            if (r0 == 0) goto L18
            int r0 = r0.m57522c(r7, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r7
        Ld:
            k2.e r2 = r6.f5119b
            int r2 = r2.m57522c(r8, r1, r1)
            if (r2 == r1) goto L16
            goto L1a
        L16:
            r2 = r8
            goto L1a
        L18:
            r0 = r7
            goto L16
        L1a:
            java.util.ArrayList r3 = r6.f5122e
            java.util.Iterator r3 = r3.iterator()
        L20:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.q$b r4 = (androidx.constraintlayout.motion.widget.C1452q.b) r4
            int r5 = androidx.constraintlayout.motion.widget.C1452q.b.m5848a(r4)
            if (r5 != r2) goto L38
            int r5 = androidx.constraintlayout.motion.widget.C1452q.b.m5850c(r4)
            if (r5 == r0) goto L44
        L38:
            int r5 = androidx.constraintlayout.motion.widget.C1452q.b.m5848a(r4)
            if (r5 != r8) goto L20
            int r5 = androidx.constraintlayout.motion.widget.C1452q.b.m5850c(r4)
            if (r5 != r7) goto L20
        L44:
            r6.f5120c = r4
            if (r4 == 0) goto L59
            androidx.constraintlayout.motion.widget.t r7 = androidx.constraintlayout.motion.widget.C1452q.b.m5860m(r4)
            if (r7 == 0) goto L59
            androidx.constraintlayout.motion.widget.q$b r7 = r6.f5120c
            androidx.constraintlayout.motion.widget.t r7 = androidx.constraintlayout.motion.widget.C1452q.b.m5860m(r7)
            boolean r8 = r6.f5135r
            r7.m5923p(r8)
        L59:
            return
        L5a:
            androidx.constraintlayout.motion.widget.q$b r7 = r6.f5123f
            java.util.ArrayList r3 = r6.f5124g
            java.util.Iterator r3 = r3.iterator()
        L62:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L76
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.q$b r4 = (androidx.constraintlayout.motion.widget.C1452q.b) r4
            int r5 = androidx.constraintlayout.motion.widget.C1452q.b.m5848a(r4)
            if (r5 != r8) goto L62
            r7 = r4
            goto L62
        L76:
            androidx.constraintlayout.motion.widget.q$b r8 = new androidx.constraintlayout.motion.widget.q$b
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.C1452q.b.m5851d(r8, r0)
            androidx.constraintlayout.motion.widget.C1452q.b.m5849b(r8, r2)
            if (r0 == r1) goto L88
            java.util.ArrayList r7 = r6.f5122e
            r7.add(r8)
        L88:
            r6.f5120c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C1452q.m5822M(int, int):void");
    }

    /* renamed from: N */
    public void m5823N(b bVar) {
        this.f5120c = bVar;
        if (bVar == null || bVar.f5151l == null) {
            return;
        }
        this.f5120c.f5151l.m5923p(this.f5135r);
    }

    /* renamed from: O */
    public void m5824O() {
        b bVar = this.f5120c;
        if (bVar == null || bVar.f5151l == null) {
            return;
        }
        this.f5120c.f5151l.m5925r();
    }

    /* renamed from: Q */
    public boolean m5825Q() {
        Iterator it = this.f5122e.iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f5151l != null) {
                return true;
            }
        }
        b bVar = this.f5120c;
        return (bVar == null || bVar.f5151l == null) ? false : true;
    }

    /* renamed from: e */
    public void m5826e(MotionLayout motionLayout, int i11) {
        Iterator it = this.f5122e.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f5152m.size() > 0) {
                Iterator it2 = bVar.f5152m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).m5882c(motionLayout);
                }
            }
        }
        Iterator it3 = this.f5124g.iterator();
        while (it3.hasNext()) {
            b bVar2 = (b) it3.next();
            if (bVar2.f5152m.size() > 0) {
                Iterator it4 = bVar2.f5152m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).m5882c(motionLayout);
                }
            }
        }
        Iterator it5 = this.f5122e.iterator();
        while (it5.hasNext()) {
            b bVar3 = (b) it5.next();
            if (bVar3.f5152m.size() > 0) {
                Iterator it6 = bVar3.f5152m.iterator();
                while (it6.hasNext()) {
                    ((b.a) it6.next()).m5880a(motionLayout, i11, bVar3);
                }
            }
        }
        Iterator it7 = this.f5124g.iterator();
        while (it7.hasNext()) {
            b bVar4 = (b) it7.next();
            if (bVar4.f5152m.size() > 0) {
                Iterator it8 = bVar4.f5152m.iterator();
                while (it8.hasNext()) {
                    ((b.a) it8.next()).m5880a(motionLayout, i11, bVar4);
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m5827f(MotionLayout motionLayout, int i11) {
        if (m5811B() || this.f5121d) {
            return false;
        }
        Iterator it = this.f5122e.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f5153n != 0 && this.f5120c != bVar) {
                if (i11 == bVar.f5143d && (bVar.f5153n == 4 || bVar.f5153n == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(bVar);
                    if (bVar.f5153n == 4) {
                        motionLayout.m5703t0();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m5683a0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.m5694l0();
                    }
                    return true;
                }
                if (i11 == bVar.f5142c && (bVar.f5153n == 3 || bVar.f5153n == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(bVar);
                    if (bVar.f5153n == 3) {
                        motionLayout.m5704u0();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m5683a0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.m5694l0();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public b m5828g(int i11, float f11, float f12, MotionEvent motionEvent) {
        if (i11 == -1) {
            return this.f5120c;
        }
        List<b> listM5847z = m5847z(i11);
        RectF rectF = new RectF();
        float f13 = 0.0f;
        b bVar = null;
        for (b bVar2 : listM5847z) {
            if (!bVar2.f5154o && bVar2.f5151l != null) {
                bVar2.f5151l.m5923p(this.f5135r);
                RectF rectFM5917j = bVar2.f5151l.m5917j(this.f5118a, rectF);
                if (rectFM5917j == null || motionEvent == null || rectFM5917j.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFM5917j2 = bVar2.f5151l.m5917j(this.f5118a, rectF);
                    if (rectFM5917j2 == null || motionEvent == null || rectFM5917j2.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fM5908a = bVar2.f5151l.m5908a(f11, f12) * (bVar2.f5142c == i11 ? -1.0f : 1.1f);
                        if (fM5908a > f13) {
                            bVar = bVar2;
                            f13 = fM5908a;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    /* renamed from: h */
    public int m5829h() {
        b bVar = this.f5120c;
        if (bVar != null) {
            return bVar.f5155p;
        }
        return -1;
    }

    /* renamed from: i */
    public C1496a m5830i(int i11) {
        return m5831j(i11, -1, -1);
    }

    /* renamed from: j */
    public C1496a m5831j(int i11, int i12, int i13) {
        int iM57522c;
        if (this.f5128k) {
            System.out.println("id " + i11);
            System.out.println("size " + this.f5125h.size());
        }
        C17650e c17650e = this.f5119b;
        if (c17650e != null && (iM57522c = c17650e.m57522c(i11, i12, i13)) != -1) {
            i11 = iM57522c;
        }
        if (this.f5125h.get(i11) != null) {
            return (C1496a) this.f5125h.get(i11);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + AbstractC1436a.m5745b(this.f5118a.getContext(), i11) + " In MotionScene");
        SparseArray sparseArray = this.f5125h;
        return (C1496a) sparseArray.get(sparseArray.keyAt(0));
    }

    /* renamed from: k */
    public int[] m5832k() {
        int size = this.f5125h.size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr[i11] = this.f5125h.keyAt(i11);
        }
        return iArr;
    }

    /* renamed from: l */
    public ArrayList m5833l() {
        return this.f5122e;
    }

    /* renamed from: m */
    public int m5834m() {
        b bVar = this.f5120c;
        return bVar != null ? bVar.f5147h : this.f5129l;
    }

    /* renamed from: n */
    public int m5835n() {
        b bVar = this.f5120c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f5142c;
    }

    /* renamed from: o */
    public final int m5836o(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.f5128k) {
                System.out.println("id getMap res = " + identifier);
            }
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    /* renamed from: p */
    public Interpolator m5837p() {
        int i11 = this.f5120c.f5144e;
        if (i11 == -2) {
            return AnimationUtils.loadInterpolator(this.f5118a.getContext(), this.f5120c.f5146g);
        }
        if (i11 == -1) {
            return new a(C15012c.m52466c(this.f5120c.f5145f));
        }
        if (i11 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i11 == 1) {
            return new AccelerateInterpolator();
        }
        if (i11 == 2) {
            return new DecelerateInterpolator();
        }
        if (i11 == 4) {
            return new AnticipateInterpolator();
        }
        if (i11 != 5) {
            return null;
        }
        return new BounceInterpolator();
    }

    /* renamed from: q */
    public void m5838q(C1449n c1449n) {
        b bVar = this.f5120c;
        if (bVar != null) {
            Iterator it = bVar.f5150k.iterator();
            while (it.hasNext()) {
                ((C1443h) it.next()).m5762a(c1449n);
            }
        } else {
            b bVar2 = this.f5123f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f5150k.iterator();
                while (it2.hasNext()) {
                    ((C1443h) it2.next()).m5762a(c1449n);
                }
            }
        }
    }

    /* renamed from: r */
    public float m5839r() {
        b bVar = this.f5120c;
        if (bVar == null || bVar.f5151l == null) {
            return 0.0f;
        }
        return this.f5120c.f5151l.m5913f();
    }

    /* renamed from: s */
    public float m5840s() {
        b bVar = this.f5120c;
        if (bVar == null || bVar.f5151l == null) {
            return 0.0f;
        }
        return this.f5120c.f5151l.m5914g();
    }

    /* renamed from: t */
    public boolean m5841t() {
        b bVar = this.f5120c;
        if (bVar == null || bVar.f5151l == null) {
            return false;
        }
        return this.f5120c.f5151l.m5915h();
    }

    /* renamed from: u */
    public float m5842u(float f11, float f12) {
        b bVar = this.f5120c;
        if (bVar == null || bVar.f5151l == null) {
            return 0.0f;
        }
        return this.f5120c.f5151l.m5916i(f11, f12);
    }

    /* renamed from: v */
    public final int m5843v(int i11) {
        int iM57522c;
        C17650e c17650e = this.f5119b;
        return (c17650e == null || (iM57522c = c17650e.m57522c(i11, -1, -1)) == -1) ? i11 : iM57522c;
    }

    /* renamed from: w */
    public float m5844w() {
        b bVar = this.f5120c;
        if (bVar != null) {
            return bVar.f5148i;
        }
        return 0.0f;
    }

    /* renamed from: x */
    public int m5845x() {
        b bVar = this.f5120c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f5143d;
    }

    /* renamed from: y */
    public b m5846y(int i11) {
        Iterator it = this.f5122e.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f5140a == i11) {
                return bVar;
            }
        }
        return null;
    }

    /* renamed from: z */
    public List m5847z(int i11) {
        int iM5843v = m5843v(i11);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f5122e.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f5143d == iM5843v || bVar.f5142c == iM5843v) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: androidx.constraintlayout.motion.widget.q$b */
    public static class b {

        /* renamed from: a */
        public int f5140a;

        /* renamed from: b */
        public boolean f5141b;

        /* renamed from: c */
        public int f5142c;

        /* renamed from: d */
        public int f5143d;

        /* renamed from: e */
        public int f5144e;

        /* renamed from: f */
        public String f5145f;

        /* renamed from: g */
        public int f5146g;

        /* renamed from: h */
        public int f5147h;

        /* renamed from: i */
        public float f5148i;

        /* renamed from: j */
        public final C1452q f5149j;

        /* renamed from: k */
        public ArrayList f5150k;

        /* renamed from: l */
        public C1455t f5151l;

        /* renamed from: m */
        public ArrayList f5152m;

        /* renamed from: n */
        public int f5153n;

        /* renamed from: o */
        public boolean f5154o;

        /* renamed from: p */
        public int f5155p;

        /* renamed from: q */
        public int f5156q;

        /* renamed from: r */
        public int f5157r;

        /* renamed from: androidx.constraintlayout.motion.widget.q$b$a */
        public static class a implements View.OnClickListener {

            /* renamed from: a */
            public final b f5158a;

            /* renamed from: b */
            public int f5159b;

            /* renamed from: c */
            public int f5160c;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f5159b = -1;
                this.f5160c = 17;
                this.f5158a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC17649d.f52357v5);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i11 = 0; i11 < indexCount; i11++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i11);
                    if (index == AbstractC17649d.f52373x5) {
                        this.f5159b = typedArrayObtainStyledAttributes.getResourceId(index, this.f5159b);
                    } else if (index == AbstractC17649d.f52365w5) {
                        this.f5160c = typedArrayObtainStyledAttributes.getInt(index, this.f5160c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
            /* renamed from: a */
            public void m5880a(MotionLayout motionLayout, int i11, b bVar) {
                int i12 = this.f5159b;
                MotionLayout motionLayoutFindViewById = motionLayout;
                if (i12 != -1) {
                    motionLayoutFindViewById = motionLayout.findViewById(i12);
                }
                if (motionLayoutFindViewById == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f5159b);
                    return;
                }
                int i13 = bVar.f5143d;
                int i14 = bVar.f5142c;
                if (i13 == -1) {
                    motionLayoutFindViewById.setOnClickListener(this);
                    return;
                }
                int i15 = this.f5160c;
                boolean z11 = false;
                boolean z12 = ((i15 & 1) != 0 && i11 == i13) | ((i15 & 1) != 0 && i11 == i13) | ((i15 & 256) != 0 && i11 == i13) | ((i15 & 16) != 0 && i11 == i14);
                if ((i15 & 4096) != 0 && i11 == i14) {
                    z11 = true;
                }
                if (z12 || z11) {
                    motionLayoutFindViewById.setOnClickListener(this);
                }
            }

            /* renamed from: b */
            public boolean m5881b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f5158a;
                if (bVar2 == bVar) {
                    return true;
                }
                int i11 = bVar2.f5142c;
                int i12 = this.f5158a.f5143d;
                if (i12 == -1) {
                    return motionLayout.f4902B != i11;
                }
                int i13 = motionLayout.f4902B;
                return i13 == i12 || i13 == i11;
            }

            /* renamed from: c */
            public void m5882c(MotionLayout motionLayout) {
                int i11 = this.f5159b;
                if (i11 == -1) {
                    return;
                }
                View viewFindViewById = motionLayout.findViewById(i11);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f5159b);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f5158a.f5149j.f5118a;
                if (motionLayout.m5692j0()) {
                    if (this.f5158a.f5143d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m5705v0(this.f5158a.f5142c);
                            return;
                        }
                        b bVar = new b(this.f5158a.f5149j, this.f5158a);
                        bVar.f5143d = currentState;
                        bVar.f5142c = this.f5158a.f5142c;
                        motionLayout.setTransition(bVar);
                        motionLayout.m5703t0();
                        return;
                    }
                    b bVar2 = this.f5158a.f5149j.f5120c;
                    int i11 = this.f5160c;
                    boolean z11 = false;
                    boolean z12 = ((i11 & 1) == 0 && (i11 & 256) == 0) ? false : true;
                    boolean z13 = ((i11 & 16) == 0 && (i11 & 4096) == 0) ? false : true;
                    if (z12 && z13) {
                        b bVar3 = this.f5158a.f5149j.f5120c;
                        b bVar4 = this.f5158a;
                        if (bVar3 != bVar4) {
                            motionLayout.setTransition(bVar4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z11 = z12;
                            z13 = false;
                        }
                    } else {
                        z11 = z12;
                    }
                    if (m5881b(bVar2, motionLayout)) {
                        if (z11 && (this.f5160c & 1) != 0) {
                            motionLayout.setTransition(this.f5158a);
                            motionLayout.m5703t0();
                            return;
                        }
                        if (z13 && (this.f5160c & 16) != 0) {
                            motionLayout.setTransition(this.f5158a);
                            motionLayout.m5704u0();
                        } else if (z11 && (this.f5160c & 256) != 0) {
                            motionLayout.setTransition(this.f5158a);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z13 || (this.f5160c & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f5158a);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        public b(C1452q c1452q, b bVar) {
            this.f5140a = -1;
            this.f5141b = false;
            this.f5142c = -1;
            this.f5143d = -1;
            this.f5144e = 0;
            this.f5145f = null;
            this.f5146g = -1;
            this.f5147h = 400;
            this.f5148i = 0.0f;
            this.f5150k = new ArrayList();
            this.f5151l = null;
            this.f5152m = new ArrayList();
            this.f5153n = 0;
            this.f5154o = false;
            this.f5155p = -1;
            this.f5156q = 0;
            this.f5157r = 0;
            this.f5149j = c1452q;
            if (bVar != null) {
                this.f5155p = bVar.f5155p;
                this.f5144e = bVar.f5144e;
                this.f5145f = bVar.f5145f;
                this.f5146g = bVar.f5146g;
                this.f5147h = bVar.f5147h;
                this.f5150k = bVar.f5150k;
                this.f5148i = bVar.f5148i;
                this.f5156q = bVar.f5156q;
            }
        }

        /* renamed from: A */
        public int m5867A() {
            return this.f5156q;
        }

        /* renamed from: B */
        public int m5868B() {
            return this.f5143d;
        }

        /* renamed from: C */
        public C1455t m5869C() {
            return this.f5151l;
        }

        /* renamed from: D */
        public boolean m5870D() {
            return !this.f5154o;
        }

        /* renamed from: E */
        public boolean m5871E(int i11) {
            return (i11 & this.f5157r) != 0;
        }

        /* renamed from: F */
        public void m5872F(int i11) {
            this.f5147h = i11;
        }

        /* renamed from: t */
        public void m5873t(Context context, XmlPullParser xmlPullParser) {
            this.f5152m.add(new a(context, this, xmlPullParser));
        }

        /* renamed from: u */
        public String m5874u(Context context) {
            String resourceEntryName = this.f5143d == -1 ? "null" : context.getResources().getResourceEntryName(this.f5143d);
            if (this.f5142c == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.f5142c);
        }

        /* renamed from: v */
        public final void m5875v(C1452q c1452q, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                if (index == AbstractC17649d.f52350u6) {
                    this.f5142c = typedArray.getResourceId(index, this.f5142c);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f5142c))) {
                        C1496a c1496a = new C1496a();
                        c1496a.m6429C(context, this.f5142c);
                        c1452q.f5125h.append(this.f5142c, c1496a);
                    }
                } else if (index == AbstractC17649d.f52358v6) {
                    this.f5143d = typedArray.getResourceId(index, this.f5143d);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f5143d))) {
                        C1496a c1496a2 = new C1496a();
                        c1496a2.m6429C(context, this.f5143d);
                        c1452q.f5125h.append(this.f5143d, c1496a2);
                    }
                } else if (index == AbstractC17649d.f52382y6) {
                    int i12 = typedArray.peekValue(index).type;
                    if (i12 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f5146g = resourceId;
                        if (resourceId != -1) {
                            this.f5144e = -2;
                        }
                    } else if (i12 == 3) {
                        String string = typedArray.getString(index);
                        this.f5145f = string;
                        if (string.indexOf("/") > 0) {
                            this.f5146g = typedArray.getResourceId(index, -1);
                            this.f5144e = -2;
                        } else {
                            this.f5144e = -1;
                        }
                    } else {
                        this.f5144e = typedArray.getInteger(index, this.f5144e);
                    }
                } else if (index == AbstractC17649d.f52366w6) {
                    this.f5147h = typedArray.getInt(index, this.f5147h);
                } else if (index == AbstractC17649d.f51996A6) {
                    this.f5148i = typedArray.getFloat(index, this.f5148i);
                } else if (index == AbstractC17649d.f52342t6) {
                    this.f5153n = typedArray.getInteger(index, this.f5153n);
                } else if (index == AbstractC17649d.f52334s6) {
                    this.f5140a = typedArray.getResourceId(index, this.f5140a);
                } else if (index == AbstractC17649d.f52004B6) {
                    this.f5154o = typedArray.getBoolean(index, this.f5154o);
                } else if (index == AbstractC17649d.f52390z6) {
                    this.f5155p = typedArray.getInteger(index, -1);
                } else if (index == AbstractC17649d.f52374x6) {
                    this.f5156q = typedArray.getInteger(index, 0);
                } else if (index == AbstractC17649d.f52012C6) {
                    this.f5157r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f5143d == -1) {
                this.f5141b = true;
            }
        }

        /* renamed from: w */
        public final void m5876w(C1452q c1452q, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52326r6);
            m5875v(c1452q, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: x */
        public int m5877x() {
            return this.f5153n;
        }

        /* renamed from: y */
        public int m5878y() {
            return this.f5147h;
        }

        /* renamed from: z */
        public int m5879z() {
            return this.f5142c;
        }

        public b(C1452q c1452q, Context context, XmlPullParser xmlPullParser) {
            this.f5140a = -1;
            this.f5141b = false;
            this.f5142c = -1;
            this.f5143d = -1;
            this.f5144e = 0;
            this.f5145f = null;
            this.f5146g = -1;
            this.f5147h = 400;
            this.f5148i = 0.0f;
            this.f5150k = new ArrayList();
            this.f5151l = null;
            this.f5152m = new ArrayList();
            this.f5153n = 0;
            this.f5154o = false;
            this.f5155p = -1;
            this.f5156q = 0;
            this.f5157r = 0;
            this.f5147h = c1452q.f5129l;
            this.f5156q = c1452q.f5130m;
            this.f5149j = c1452q;
            m5876w(c1452q, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
