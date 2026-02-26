package com.alibaba.felin.core.tag;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.ArrowKeyMovementMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import p620t9.AbstractC21818k;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class TagGroup extends ViewGroup {

    /* renamed from: A */
    public int f15173A;

    /* renamed from: B */
    public int f15174B;

    /* renamed from: C */
    public int f15175C;

    /* renamed from: D */
    public int f15176D;

    /* renamed from: E */
    public int f15177E;

    /* renamed from: F */
    public float f15178F;

    /* renamed from: G */
    public float f15179G;

    /* renamed from: H */
    public int f15180H;

    /* renamed from: I */
    public int f15181I;

    /* renamed from: J */
    public int f15182J;

    /* renamed from: K */
    public int f15183K;

    /* renamed from: L */
    public int f15184L;

    /* renamed from: M */
    public ViewOnClickListenerC4380b f15185M;

    /* renamed from: a */
    public final int f15186a;

    /* renamed from: b */
    public final int f15187b;

    /* renamed from: c */
    public final int f15188c;

    /* renamed from: d */
    public final int f15189d;

    /* renamed from: e */
    public final int f15190e;

    /* renamed from: f */
    public final int f15191f;

    /* renamed from: g */
    public final int f15192g;

    /* renamed from: h */
    public final int f15193h;

    /* renamed from: i */
    public final int f15194i;

    /* renamed from: j */
    public final int f15195j;

    /* renamed from: k */
    public final int f15196k;

    /* renamed from: l */
    public final float f15197l;

    /* renamed from: m */
    public final float f15198m;

    /* renamed from: n */
    public final float f15199n;

    /* renamed from: o */
    public final float f15200o;

    /* renamed from: p */
    public final float f15201p;

    /* renamed from: q */
    public final float f15202q;

    /* renamed from: r */
    public boolean f15203r;

    /* renamed from: s */
    public boolean f15204s;

    /* renamed from: t */
    public CharSequence f15205t;

    /* renamed from: u */
    public int f15206u;

    /* renamed from: v */
    public int f15207v;

    /* renamed from: w */
    public int f15208w;

    /* renamed from: x */
    public int f15209x;

    /* renamed from: y */
    public int f15210y;

    /* renamed from: z */
    public int f15211z;

    /* renamed from: com.alibaba.felin.core.tag.TagGroup$a */
    public class ViewOnClickListenerC4379a implements View.OnClickListener {
        public ViewOnClickListenerC4379a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TagGroup.this.m18362C();
        }
    }

    /* renamed from: com.alibaba.felin.core.tag.TagGroup$b */
    public class ViewOnClickListenerC4380b implements View.OnClickListener {
        public ViewOnClickListenerC4380b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4385g c4385g = (C4385g) view;
            if (!TagGroup.this.f15203r) {
                C4385g checkedTag = TagGroup.this.getCheckedTag();
                if (checkedTag != null) {
                    checkedTag.m18375f(false);
                }
                c4385g.m18375f(true);
                TagGroup.m18353o(TagGroup.this);
                TagGroup.m18354p(TagGroup.this);
                return;
            }
            if (c4385g.f15218a == 2) {
                C4385g checkedTag2 = TagGroup.this.getCheckedTag();
                if (checkedTag2 != null) {
                    checkedTag2.m18375f(false);
                    return;
                }
                return;
            }
            if (c4385g.f15219b) {
                TagGroup.this.m18366y(c4385g);
                return;
            }
            C4385g checkedTag3 = TagGroup.this.getCheckedTag();
            if (checkedTag3 != null) {
                checkedTag3.m18375f(false);
            }
            c4385g.m18375f(true);
        }
    }

    /* renamed from: com.alibaba.felin.core.tag.TagGroup$c */
    public static class C4381c extends ViewGroup.LayoutParams {
        public C4381c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C4381c(int i11, int i12) {
            super(i11, i12);
        }
    }

    /* renamed from: com.alibaba.felin.core.tag.TagGroup$d */
    public interface InterfaceC4382d {
    }

    /* renamed from: com.alibaba.felin.core.tag.TagGroup$e */
    public interface InterfaceC4383e {
    }

    /* renamed from: com.alibaba.felin.core.tag.TagGroup$f */
    public interface InterfaceC4384f {
    }

    /* renamed from: com.alibaba.felin.core.tag.TagGroup$g */
    public class C4385g extends TextView {

        /* renamed from: a */
        public int f15218a;

        /* renamed from: b */
        public boolean f15219b;

        /* renamed from: c */
        public boolean f15220c;

        /* renamed from: d */
        public Paint f15221d;

        /* renamed from: e */
        public Paint f15222e;

        /* renamed from: f */
        public Paint f15223f;

        /* renamed from: g */
        public RectF f15224g;

        /* renamed from: h */
        public RectF f15225h;

        /* renamed from: i */
        public RectF f15226i;

        /* renamed from: j */
        public RectF f15227j;

        /* renamed from: k */
        public RectF f15228k;

        /* renamed from: l */
        public RectF f15229l;

        /* renamed from: m */
        public RectF f15230m;

        /* renamed from: n */
        public Rect f15231n;

        /* renamed from: o */
        public Path f15232o;

        /* renamed from: p */
        public PathEffect f15233p;

        /* renamed from: com.alibaba.felin.core.tag.TagGroup$g$a */
        public class a implements TextView.OnEditorActionListener {

            /* renamed from: a */
            public final /* synthetic */ TagGroup f15235a;

            public a(TagGroup tagGroup) {
                this.f15235a = tagGroup;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                if (i11 != 0 || keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                if (!C4385g.this.m18374e()) {
                    return true;
                }
                C4385g.this.m18372c();
                TagGroup.m18340b(TagGroup.this);
                TagGroup.this.m18363v();
                return true;
            }
        }

        /* renamed from: com.alibaba.felin.core.tag.TagGroup$g$b */
        public class b implements View.OnKeyListener {

            /* renamed from: a */
            public final /* synthetic */ TagGroup f15237a;

            public b(TagGroup tagGroup) {
                this.f15237a = tagGroup;
            }

            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i11, KeyEvent keyEvent) {
                C4385g lastNormalTagView;
                if (i11 != 67 || keyEvent.getAction() != 0 || !TextUtils.isEmpty(C4385g.this.getText().toString()) || (lastNormalTagView = TagGroup.this.getLastNormalTagView()) == null) {
                    return false;
                }
                if (lastNormalTagView.f15219b) {
                    TagGroup.this.removeView(lastNormalTagView);
                    TagGroup.m18340b(TagGroup.this);
                } else {
                    C4385g checkedTag = TagGroup.this.getCheckedTag();
                    if (checkedTag != null) {
                        checkedTag.m18375f(false);
                    }
                    lastNormalTagView.m18375f(true);
                }
                return true;
            }
        }

        /* renamed from: com.alibaba.felin.core.tag.TagGroup$g$c */
        public class c implements TextWatcher {

            /* renamed from: a */
            public final /* synthetic */ TagGroup f15239a;

            public c(TagGroup tagGroup) {
                this.f15239a = tagGroup;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
                C4385g checkedTag = TagGroup.this.getCheckedTag();
                if (checkedTag != null) {
                    checkedTag.m18375f(false);
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            }
        }

        /* renamed from: com.alibaba.felin.core.tag.TagGroup$g$d */
        public class d extends InputConnectionWrapper {
            public d(InputConnection inputConnection, boolean z11) {
                super(inputConnection, z11);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean deleteSurroundingText(int i11, int i12) {
                return (i11 == 1 && i12 == 0) ? sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67)) : super.deleteSurroundingText(i11, i12);
            }
        }

        public C4385g(Context context, int i11, CharSequence charSequence) {
            super(context);
            this.f15219b = false;
            this.f15220c = false;
            this.f15221d = new Paint(1);
            this.f15222e = new Paint(1);
            this.f15223f = new Paint(1);
            this.f15224g = new RectF();
            this.f15225h = new RectF();
            this.f15226i = new RectF();
            this.f15227j = new RectF();
            this.f15228k = new RectF();
            this.f15229l = new RectF();
            this.f15230m = new RectF();
            this.f15231n = new Rect();
            this.f15232o = new Path();
            this.f15233p = new DashPathEffect(new float[]{10.0f, 5.0f}, 0.0f);
            this.f15221d.setStyle(Paint.Style.STROKE);
            this.f15221d.setStrokeWidth(TagGroup.this.f15178F);
            Paint paint = this.f15222e;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            this.f15223f.setStyle(style);
            this.f15223f.setStrokeWidth(4.0f);
            this.f15223f.setColor(TagGroup.this.f15175C);
            setPadding(TagGroup.this.f15182J, TagGroup.this.f15183K, TagGroup.this.f15182J, TagGroup.this.f15183K);
            setLayoutParams(new C4381c(-2, -2));
            setGravity(17);
            setText(charSequence);
            setTextSize(0, TagGroup.this.f15179G);
            this.f15218a = i11;
            setClickable(TagGroup.this.f15203r);
            setFocusable(i11 == 2);
            setFocusableInTouchMode(i11 == 2);
            setHint(i11 == 2 ? TagGroup.this.f15205t : null);
            setMovementMethod(i11 == 2 ? ArrowKeyMovementMethod.getInstance() : null);
            if (i11 == 2) {
                requestFocus();
                setOnEditorActionListener(new a(TagGroup.this));
                setOnKeyListener(new b(TagGroup.this));
                addTextChangedListener(new c(TagGroup.this));
            }
            m18373d();
        }

        /* renamed from: c */
        public void m18372c() {
            setFocusable(false);
            setFocusableInTouchMode(false);
            setHint((CharSequence) null);
            setMovementMethod(null);
            this.f15218a = 1;
            m18373d();
            requestLayout();
        }

        /* renamed from: d */
        public final void m18373d() {
            if (!TagGroup.this.f15203r) {
                this.f15221d.setColor(TagGroup.this.f15206u);
                this.f15222e.setColor(this.f15219b ? TagGroup.this.f15176D : TagGroup.this.f15208w);
                setTextColor(this.f15219b ? TagGroup.this.f15174B : TagGroup.this.f15207v);
                this.f15221d.setColor(this.f15219b ? TagGroup.this.f15173A : TagGroup.this.f15206u);
            } else if (this.f15218a == 2) {
                this.f15221d.setColor(TagGroup.this.f15209x);
                this.f15221d.setPathEffect(this.f15233p);
                this.f15222e.setColor(TagGroup.this.f15208w);
                setHintTextColor(TagGroup.this.f15210y);
                setTextColor(TagGroup.this.f15211z);
            } else {
                this.f15221d.setPathEffect(null);
                if (this.f15219b) {
                    this.f15221d.setColor(TagGroup.this.f15173A);
                    this.f15222e.setColor(TagGroup.this.f15176D);
                    setTextColor(TagGroup.this.f15174B);
                } else {
                    this.f15221d.setColor(TagGroup.this.f15206u);
                    this.f15222e.setColor(TagGroup.this.f15208w);
                    setTextColor(TagGroup.this.f15207v);
                }
            }
            if (this.f15220c) {
                this.f15222e.setColor(TagGroup.this.f15177E);
            }
        }

        /* renamed from: e */
        public boolean m18374e() {
            return getText() != null && getText().length() > 0;
        }

        /* renamed from: f */
        public void m18375f(boolean z11) {
            this.f15219b = z11;
            m18373d();
            invalidate();
        }

        @Override // android.widget.TextView
        public boolean getDefaultEditable() {
            return true;
        }

        @Override // android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            return new d(super.onCreateInputConnection(editorInfo), true);
        }

        @Override // android.widget.TextView, android.view.View
        public void onDraw(Canvas canvas) {
            canvas.drawArc(this.f15224g, -180.0f, 90.0f, true, this.f15222e);
            canvas.drawArc(this.f15225h, -270.0f, 90.0f, true, this.f15222e);
            canvas.drawArc(this.f15226i, -90.0f, 90.0f, true, this.f15222e);
            canvas.drawArc(this.f15227j, 0.0f, 90.0f, true, this.f15222e);
            canvas.drawRect(this.f15228k, this.f15222e);
            canvas.drawRect(this.f15229l, this.f15222e);
            canvas.drawPath(this.f15232o, this.f15221d);
            super.onDraw(canvas);
        }

        @Override // android.view.View
        public void onSizeChanged(int i11, int i12, int i13, int i14) {
            super.onSizeChanged(i11, i12, i13, i14);
            float f11 = TagGroup.this.f15178F;
            float f12 = (int) TagGroup.this.f15178F;
            float f13 = (int) ((i11 + f11) - (TagGroup.this.f15178F * 2.0f));
            float f14 = i12;
            float f15 = (int) ((f12 + f14) - (TagGroup.this.f15178F * 2.0f));
            float f16 = f15 - f12;
            float fMin = TagGroup.this.f15204s ? Math.min(f16, TagGroup.this.m18367z(8.0f)) : f16;
            float f17 = f11 + fMin;
            float f18 = f12 + fMin;
            this.f15224g.set(f11, f12, f17, f18);
            float f19 = f15 - fMin;
            this.f15225h.set(f11, f19, f17, f15);
            float f21 = f13 - fMin;
            this.f15226i.set(f21, f12, f13, f18);
            this.f15227j.set(f21, f19, f13, f15);
            this.f15232o.reset();
            this.f15232o.addArc(this.f15224g, -180.0f, 90.0f);
            this.f15232o.addArc(this.f15225h, -270.0f, 90.0f);
            this.f15232o.addArc(this.f15226i, -90.0f, 90.0f);
            this.f15232o.addArc(this.f15227j, 0.0f, 90.0f);
            float f22 = fMin / 2.0f;
            float f23 = f11 + f22;
            this.f15232o.moveTo(f23, f12);
            float f24 = f13 - f22;
            this.f15232o.lineTo(f24, f12);
            this.f15232o.moveTo(f23, f15);
            this.f15232o.lineTo(f24, f15);
            float f25 = f12 + f22;
            this.f15232o.moveTo(f11, f25);
            float f26 = f15 - f22;
            this.f15232o.lineTo(f11, f26);
            this.f15232o.moveTo(f13, f25);
            this.f15232o.lineTo(f13, f26);
            this.f15228k.set(f11, f25, f13, f26);
            this.f15229l.set(f23, f12, f24, f15);
            float f27 = f14 / 2.5f;
            int iRound = Math.round(f16);
            float f28 = ((f13 - f27) - TagGroup.this.f15182J) + 3.0f;
            float f29 = iRound / 2;
            float f31 = f27 / 2.0f;
            this.f15230m.set(f28, (f12 + f29) - f31, (f13 - TagGroup.this.f15182J) + 3.0f, (f15 - f29) + f31);
            if (this.f15219b) {
                setPadding(TagGroup.this.f15182J, TagGroup.this.f15183K, (int) (TagGroup.this.f15182J + (iRound / 2.5f) + 3.0f), TagGroup.this.f15183K);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
        @Override // android.widget.TextView, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouchEvent(android.view.MotionEvent r5) {
            /*
                r4 = this;
                int r0 = r4.f15218a
                r1 = 2
                if (r0 != r1) goto La
                boolean r5 = super.onTouchEvent(r5)
                return r5
            La:
                int r0 = r5.getAction()
                r2 = 1
                r3 = 0
                if (r0 == 0) goto L3e
                if (r0 == r2) goto L35
                if (r0 == r1) goto L1a
                r1 = 3
                if (r0 == r1) goto L35
                goto L4b
            L1a:
                android.graphics.Rect r0 = r4.f15231n
                float r1 = r5.getX()
                int r1 = (int) r1
                float r2 = r5.getY()
                int r2 = (int) r2
                boolean r0 = r0.contains(r1, r2)
                if (r0 != 0) goto L4b
                r4.f15220c = r3
                r4.m18373d()
                r4.invalidate()
                goto L4b
            L35:
                r4.f15220c = r3
                r4.m18373d()
                r4.invalidate()
                goto L4b
            L3e:
                android.graphics.Rect r0 = r4.f15231n
                r4.getDrawingRect(r0)
                r4.f15220c = r2
                r4.m18373d()
                r4.invalidate()
            L4b:
                boolean r5 = super.onTouchEvent(r5)     // Catch: java.lang.Exception -> L50
                return r5
            L50:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.felin.core.tag.TagGroup.C4385g.onTouchEvent(android.view.MotionEvent):boolean");
        }
    }

    public TagGroup(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        int iRgb = Color.rgb(73, 193, 32);
        this.f15186a = iRgb;
        int iRgb2 = Color.rgb(73, 193, 32);
        this.f15187b = iRgb2;
        this.f15188c = -1;
        int iRgb3 = Color.rgb(170, 170, 170);
        this.f15189d = iRgb3;
        int iArgb = Color.argb(128, 0, 0, 0);
        this.f15190e = iArgb;
        int iArgb2 = Color.argb(222, 0, 0, 0);
        this.f15191f = iArgb2;
        int iRgb4 = Color.rgb(73, 193, 32);
        this.f15192g = iRgb4;
        this.f15193h = -1;
        this.f15194i = -1;
        int iRgb5 = Color.rgb(73, 193, 32);
        this.f15195j = iRgb5;
        int iRgb6 = Color.rgb(237, 237, 237);
        this.f15196k = iRgb6;
        this.f15185M = new ViewOnClickListenerC4380b();
        float fM18367z = m18367z(0.5f);
        this.f15197l = fM18367z;
        float fM18361B = m18361B(13.0f);
        this.f15198m = fM18361B;
        float fM18367z2 = m18367z(8.0f);
        this.f15199n = fM18367z2;
        float fM18367z3 = m18367z(4.0f);
        this.f15200o = fM18367z3;
        float fM18367z4 = m18367z(12.0f);
        this.f15201p = fM18367z4;
        float fM18367z5 = m18367z(3.0f);
        this.f15202q = fM18367z5;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64575P4, i11, AbstractC21818k.f64470g);
        try {
            this.f15203r = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64663d5, false);
            this.f15204s = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64670e5, false);
            this.f15205t = typedArrayObtainStyledAttributes.getText(AbstractC21819l.f64642a5);
            this.f15206u = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64587R4, iRgb);
            this.f15207v = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64691h5, iRgb2);
            this.f15208w = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64581Q4, -1);
            this.f15209x = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64623X4, iRgb3);
            this.f15210y = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64649b5, iArgb);
            this.f15211z = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64656c5, iArgb2);
            this.f15173A = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64605U4, iRgb4);
            this.f15174B = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64617W4, -1);
            this.f15175C = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64611V4, -1);
            this.f15176D = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64599T4, iRgb5);
            this.f15177E = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64684g5, iRgb6);
            this.f15178F = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64593S4, fM18367z);
            this.f15179G = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64698i5, fM18361B);
            this.f15180H = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64635Z4, fM18367z2);
            this.f15181I = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64712k5, fM18367z3);
            this.f15182J = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64629Y4, fM18367z4);
            this.f15183K = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64705j5, fM18367z5);
            this.f15184L = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64677f5, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (this.f15203r) {
                m18363v();
                setOnClickListener(new ViewOnClickListenerC4379a());
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC4382d m18340b(TagGroup tagGroup) {
        tagGroup.getClass();
        return null;
    }

    /* renamed from: o */
    public static /* synthetic */ InterfaceC4383e m18353o(TagGroup tagGroup) {
        tagGroup.getClass();
        return null;
    }

    /* renamed from: p */
    public static /* synthetic */ InterfaceC4384f m18354p(TagGroup tagGroup) {
        tagGroup.getClass();
        return null;
    }

    /* renamed from: A */
    public C4385g m18360A(int i11) {
        return (C4385g) getChildAt(i11);
    }

    /* renamed from: B */
    public float m18361B(float f11) {
        return TypedValue.applyDimension(2, f11, getResources().getDisplayMetrics());
    }

    /* renamed from: C */
    public void m18362C() {
        C4385g inputTag = getInputTag();
        if (inputTag == null || !inputTag.m18374e()) {
            return;
        }
        inputTag.m18372c();
        m18363v();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4381c(getContext(), attributeSet);
    }

    public C4385g getCheckedTag() {
        int checkedTagIndex = getCheckedTagIndex();
        if (checkedTagIndex != -1) {
            return m18360A(checkedTagIndex);
        }
        return null;
    }

    public int getCheckedTagIndex() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (m18360A(i11).f15219b) {
                return i11;
            }
        }
        return -1;
    }

    public C4385g getInputTag() {
        C4385g c4385gM18360A;
        if (this.f15203r && (c4385gM18360A = m18360A(getChildCount() - 1)) != null && c4385gM18360A.f15218a == 2) {
            return c4385gM18360A;
        }
        return null;
    }

    public String getInputTagText() {
        C4385g inputTag = getInputTag();
        if (inputTag != null) {
            return inputTag.getText().toString();
        }
        return null;
    }

    public C4385g getLastNormalTagView() {
        return m18360A(this.f15203r ? getChildCount() - 2 : getChildCount() - 1);
    }

    public String[] getTags() {
        int childCount = getChildCount();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < childCount; i11++) {
            C4385g c4385gM18360A = m18360A(i11);
            if (c4385gM18360A.f15218a == 1) {
                arrayList.add(c4385gM18360A.getText().toString());
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i13 - i11) - getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = getChildCount();
        int i15 = paddingLeft;
        int iMax = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (childAt.getVisibility() != 8) {
                if (i15 + measuredWidth > paddingRight) {
                    paddingTop += iMax + this.f15181I;
                    i15 = paddingLeft;
                    iMax = measuredHeight;
                } else {
                    iMax = Math.max(iMax, measuredHeight);
                }
                childAt.layout(i15, paddingTop, i15 + measuredWidth, measuredHeight + paddingTop);
                i15 += measuredWidth + this.f15180H;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        measureChildren(i11, i12);
        int paddingLeft = size - (getPaddingLeft() + getPaddingRight());
        int childCount = getChildCount();
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int i18 = this.f15184L;
            if (i18 > 0 && i13 > 0 && i13 + 1 >= i18) {
                break;
            }
            View childAt = getChildAt(i17);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (childAt.getVisibility() != 8) {
                int i19 = i14 + measuredWidth;
                if (i19 <= paddingLeft || this.f15184L == 1) {
                    measuredHeight = Math.max(i16, measuredHeight);
                    measuredWidth = i19;
                } else {
                    i15 += i16 + this.f15181I;
                    i13++;
                }
                i14 = measuredWidth + this.f15180H;
                i16 = measuredHeight;
            }
        }
        int paddingTop = i15 + i16 + this.f15181I + getPaddingTop() + getPaddingBottom();
        int paddingLeft2 = i13 == 0 ? i14 + getPaddingLeft() + getPaddingRight() : size;
        if (mode != 1073741824) {
            size = paddingLeft2;
        }
        if (mode2 != 1073741824) {
            size2 = paddingTop;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setTags(savedState.f15213b);
        C4385g c4385gM18360A = m18360A(savedState.f15214c);
        if (c4385gM18360A != null) {
            c4385gM18360A.m18375f(true);
        }
        if (getInputTag() != null) {
            getInputTag().setText(savedState.f15215d);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15213b = getTags();
        savedState.f15214c = getCheckedTagIndex();
        if (getInputTag() != null) {
            savedState.f15215d = getInputTag().getText().toString();
        }
        return savedState;
    }

    public void setMaxLines(int i11) {
        if (i11 >= 0) {
            this.f15184L = i11;
        }
    }

    public void setOnTagChangeListener(InterfaceC4382d interfaceC4382d) {
    }

    @Deprecated
    public void setOnTagClickListener(InterfaceC4383e interfaceC4383e) {
    }

    public void setTags(List<String> list) {
        setTags((String[]) list.toArray(new String[list.size()]));
    }

    /* renamed from: v */
    public void m18363v() {
        m18364w(null);
    }

    /* renamed from: w */
    public void m18364w(String str) {
        if (getInputTag() != null) {
            throw new IllegalStateException("Already has a INPUT tag in group.");
        }
        C4385g c4385g = new C4385g(getContext(), 2, str);
        c4385g.setOnClickListener(this.f15185M);
        addView(c4385g);
    }

    /* renamed from: x */
    public void m18365x(CharSequence charSequence) {
        C4385g c4385g = new C4385g(getContext(), 1, charSequence);
        c4385g.setOnClickListener(this.f15185M);
        addView(c4385g);
    }

    /* renamed from: y */
    public void m18366y(C4385g c4385g) {
        removeView(c4385g);
    }

    /* renamed from: z */
    public float m18367z(float f11) {
        return TypedValue.applyDimension(1, f11, getResources().getDisplayMetrics());
    }

    public void setOnTagClickListener(InterfaceC4384f interfaceC4384f) {
    }

    public void setTags(String... strArr) {
        removeAllViews();
        for (String str : strArr) {
            m18365x(str);
        }
        if (this.f15203r) {
            m18363v();
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4378a();

        /* renamed from: a */
        public int f15212a;

        /* renamed from: b */
        public String[] f15213b;

        /* renamed from: c */
        public int f15214c;

        /* renamed from: d */
        public String f15215d;

        /* renamed from: com.alibaba.felin.core.tag.TagGroup$SavedState$a */
        public static class C4378a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            int i11 = parcel.readInt();
            this.f15212a = i11;
            String[] strArr = new String[i11];
            this.f15213b = strArr;
            parcel.readStringArray(strArr);
            this.f15214c = parcel.readInt();
            this.f15215d = parcel.readString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            int length = this.f15213b.length;
            this.f15212a = length;
            parcel.writeInt(length);
            parcel.writeStringArray(this.f15213b);
            parcel.writeInt(this.f15214c);
            parcel.writeString(this.f15215d);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
