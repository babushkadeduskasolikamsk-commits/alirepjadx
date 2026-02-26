package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.airbnb.lottie.model.CubicCurveData;
import java.util.ArrayList;
import java.util.List;
import p669v6.AbstractC22411d;
import p669v6.AbstractC22416i;

/* loaded from: classes3.dex */
public class ShapeData {
    private boolean closed;
    private final List<CubicCurveData> curves;
    private PointF initialPoint;

    public ShapeData(PointF pointF, boolean z11, List<CubicCurveData> list) {
        this.initialPoint = pointF;
        this.closed = z11;
        this.curves = new ArrayList(list);
    }

    public List<CubicCurveData> getCurves() {
        return this.curves;
    }

    public PointF getInitialPoint() {
        return this.initialPoint;
    }

    public void interpolateBetween(ShapeData shapeData, ShapeData shapeData2, @FloatRange float f11) {
        if (this.initialPoint == null) {
            this.initialPoint = new PointF();
        }
        this.closed = shapeData.isClosed() || shapeData2.isClosed();
        if (shapeData.getCurves().size() != shapeData2.getCurves().size()) {
            AbstractC22411d.m71478c("Curves must have the same number of control points. Shape 1: " + shapeData.getCurves().size() + "\tShape 2: " + shapeData2.getCurves().size());
        }
        int iMin = Math.min(shapeData.getCurves().size(), shapeData2.getCurves().size());
        if (this.curves.size() < iMin) {
            for (int size = this.curves.size(); size < iMin; size++) {
                this.curves.add(new CubicCurveData());
            }
        } else if (this.curves.size() > iMin) {
            for (int size2 = this.curves.size() - 1; size2 >= iMin; size2--) {
                List<CubicCurveData> list = this.curves;
                list.remove(list.size() - 1);
            }
        }
        PointF initialPoint = shapeData.getInitialPoint();
        PointF initialPoint2 = shapeData2.getInitialPoint();
        setInitialPoint(AbstractC22416i.m71516i(initialPoint.x, initialPoint2.x, f11), AbstractC22416i.m71516i(initialPoint.y, initialPoint2.y, f11));
        for (int size3 = this.curves.size() - 1; size3 >= 0; size3--) {
            CubicCurveData cubicCurveData = shapeData.getCurves().get(size3);
            CubicCurveData cubicCurveData2 = shapeData2.getCurves().get(size3);
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF controlPoint2 = cubicCurveData.getControlPoint2();
            PointF vertex = cubicCurveData.getVertex();
            PointF controlPoint12 = cubicCurveData2.getControlPoint1();
            PointF controlPoint22 = cubicCurveData2.getControlPoint2();
            PointF vertex2 = cubicCurveData2.getVertex();
            this.curves.get(size3).setControlPoint1(AbstractC22416i.m71516i(controlPoint1.x, controlPoint12.x, f11), AbstractC22416i.m71516i(controlPoint1.y, controlPoint12.y, f11));
            this.curves.get(size3).setControlPoint2(AbstractC22416i.m71516i(controlPoint2.x, controlPoint22.x, f11), AbstractC22416i.m71516i(controlPoint2.y, controlPoint22.y, f11));
            this.curves.get(size3).setVertex(AbstractC22416i.m71516i(vertex.x, vertex2.x, f11), AbstractC22416i.m71516i(vertex.y, vertex2.y, f11));
        }
    }

    public boolean isClosed() {
        return this.closed;
    }

    public void setClosed(boolean z11) {
        this.closed = z11;
    }

    public void setInitialPoint(float f11, float f12) {
        if (this.initialPoint == null) {
            this.initialPoint = new PointF();
        }
        this.initialPoint.set(f11, f12);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.curves.size() + "closed=" + this.closed + '}';
    }

    public ShapeData() {
        this.curves = new ArrayList();
    }
}
