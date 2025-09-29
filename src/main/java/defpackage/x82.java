package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import com.hyphenate.util.ImageUtils;
import defpackage.n9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class x82 {
    public final String c;
    public final sh d;
    public final sl e;
    public final fa0 f;
    public final hb0 g;
    public final int h;
    public final boolean i;
    public boolean k;
    public boolean l;
    public w92 m;
    public final t40 o;
    public final List a = new ArrayList();
    public final Map b = new HashMap();
    public final Map j = new HashMap();
    public Map n = new HashMap();
    public final mx1 p = new mx1();

    public x82(Context context, String str, bn bnVar, sh shVar) throws rn {
        this.k = false;
        this.l = false;
        String str2 = (String) rn1.g(str);
        this.c = str2;
        this.d = (sh) rn1.g(shVar);
        this.f = new fa0(str);
        this.g = new hb0();
        this.o = t40.b(context);
        try {
            sl slVarC = bnVar.c(str2);
            this.e = slVarC;
            Integer num = (Integer) slVarC.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.h = num != null ? num.intValue() : 2;
            this.i = x();
            int[] iArr = (int[]) slVarC.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 3) {
                        this.k = true;
                    } else if (i == 6) {
                        this.l = true;
                    }
                }
            }
            h();
            i();
            a();
        } catch (mk e) {
            throw sn.a(e);
        }
    }

    public z82 A(int i, Size size) {
        return z82.f(i, size, this.m);
    }

    public final void a() {
    }

    public boolean b(List list) {
        Iterator it = this.a.iterator();
        boolean zD = false;
        while (it.hasNext() && !(zD = ((y82) it.next()).d(list))) {
        }
        return zD;
    }

    public final Size[] c(int i) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.e.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
        }
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(i);
        if (outputSizes != null) {
            Size[] sizeArrD = d(outputSizes, i);
            Arrays.sort(sizeArrD, new hu(true));
            return sizeArrD;
        }
        throw new IllegalArgumentException("Can not get supported output size for the format: " + i);
    }

    public final Size[] d(Size[] sizeArr, int i) {
        List listE = e(i);
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        arrayList.removeAll(listE);
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    public final List e(int i) {
        List list = (List) this.j.get(Integer.valueOf(i));
        if (list != null) {
            return list;
        }
        List listA = this.f.a(i);
        this.j.put(Integer.valueOf(i), listA);
        return listA;
    }

    public final Size f(int i) {
        Size size = (Size) this.b.get(Integer.valueOf(i));
        if (size != null) {
            return size;
        }
        Size sizeM = m(i);
        this.b.put(Integer.valueOf(i), sizeM);
        return sizeM;
    }

    public final Size g(Size size, int i) {
        return (size == null || !w(i)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    public final void h() {
        this.a.addAll(sk0.a(this.h, this.k, this.l));
        this.a.addAll(this.g.a(this.c, this.h));
    }

    public final void i() {
        this.m = w92.a(new Size(ImageUtils.SCALE_IMAGE_WIDTH, 480), this.o.d(), n());
    }

    public final Size[] j(int i) {
        Size[] sizeArr = (Size[]) this.n.get(Integer.valueOf(i));
        if (sizeArr != null) {
            return sizeArr;
        }
        Size[] sizeArrC = c(i);
        this.n.put(Integer.valueOf(i), sizeArrC);
        return sizeArrC;
    }

    public final List k(List list) {
        Iterator it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= ((List) it.next()).size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / ((List) list.get(0)).size();
        int i2 = size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            List list2 = (List) list.get(i3);
            for (int i4 = 0; i4 < size; i4++) {
                ((List) arrayList.get(i4)).add((Size) list2.get((i4 % i2) / size2));
            }
            if (i3 < list.size() - 1) {
                i2 = size2;
                size2 /= ((List) list.get(i3 + 1)).size();
            }
        }
        return arrayList;
    }

    public final Size[] l(int i, fq0 fq0Var) {
        Size[] sizeArr = null;
        List listL = fq0Var.l(null);
        if (listL != null) {
            Iterator it = listL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair pair = (Pair) it.next();
                if (((Integer) pair.first).intValue() == i) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
        }
        if (sizeArr == null) {
            return sizeArr;
        }
        Size[] sizeArrD = d(sizeArr, i);
        Arrays.sort(sizeArrD, new hu(true));
        return sizeArrD;
    }

    public Size m(int i) {
        return (Size) Collections.max(Arrays.asList(j(i)), new hu());
    }

    public final Size n() throws NumberFormatException {
        try {
            int i = Integer.parseInt(this.c);
            CamcorderProfile camcorderProfileA = this.d.b(i, 1) ? this.d.a(i, 1) : null;
            return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : o(i);
        } catch (NumberFormatException unused) {
            return p();
        }
    }

    public final Size o(int i) {
        Size size = y42.c;
        CamcorderProfile camcorderProfileA = this.d.b(i, 10) ? this.d.a(i, 10) : this.d.b(i, 8) ? this.d.a(i, 8) : this.d.b(i, 12) ? this.d.a(i, 12) : this.d.b(i, 6) ? this.d.a(i, 6) : this.d.b(i, 5) ? this.d.a(i, 5) : this.d.b(i, 4) ? this.d.a(i, 4) : null;
        return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : size;
    }

    public final Size p() {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.e.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
        }
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return y42.c;
        }
        Arrays.sort(outputSizes, new hu(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = y42.d;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return y42.c;
    }

    public Map q(List list, List list2) {
        HashMap map;
        y();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((aa) it.next()).d());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(z82.f(((nj2) it2.next()).p(), new Size(ImageUtils.SCALE_IMAGE_WIDTH, 480), this.m));
        }
        if (!b(arrayList)) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.c + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + list2);
        }
        List listU = u(list2);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = listU.iterator();
        while (it3.hasNext()) {
            arrayList2.add(r((nj2) list2.get(((Integer) it3.next()).intValue())));
        }
        Iterator it4 = k(arrayList2).iterator();
        while (true) {
            if (!it4.hasNext()) {
                map = null;
                break;
            }
            List list3 = (List) it4.next();
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((aa) it5.next()).d());
            }
            for (int i = 0; i < list3.size(); i++) {
                arrayList3.add(z82.f(((nj2) list2.get(((Integer) listU.get(i)).intValue())).p(), (Size) list3.get(i), this.m));
            }
            if (b(arrayList3)) {
                map = new HashMap();
                Iterator it6 = list2.iterator();
                while (it6.hasNext()) {
                    nj2 nj2Var = (nj2) it6.next();
                    map.put(nj2Var, (Size) list3.get(listU.indexOf(Integer.valueOf(list2.indexOf(nj2Var)))));
                }
            }
        }
        if (map != null) {
            return map;
        }
        throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.c + " and Hardware level: " + this.h + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
    }

    public List r(nj2 nj2Var) {
        int iP = nj2Var.p();
        fq0 fq0Var = (fq0) nj2Var;
        Size[] sizeArrL = l(iP, fq0Var);
        if (sizeArrL == null) {
            sizeArrL = j(iP);
        }
        ArrayList arrayList = new ArrayList();
        Size sizeI = fq0Var.i(null);
        Size sizeM = m(iP);
        if (sizeI == null || y42.a(sizeM) < y42.a(sizeI)) {
            sizeI = sizeM;
        }
        Arrays.sort(sizeArrL, new hu(true));
        Size sizeT = t(fq0Var);
        Size size = y42.b;
        int iA = y42.a(size);
        if (y42.a(sizeI) < iA) {
            size = y42.a;
        } else if (sizeT != null && y42.a(sizeT) < iA) {
            size = sizeT;
        }
        for (Size size2 : sizeArrL) {
            if (y42.a(size2) <= y42.a(sizeI) && y42.a(size2) >= y42.a(size) && !arrayList.contains(size2)) {
                arrayList.add(size2);
            }
        }
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Can not get supported output size under supported maximum for the format: " + iP);
        }
        Rational rationalS = s(fq0Var);
        if (sizeT == null) {
            sizeT = fq0Var.q(null);
        }
        ArrayList arrayList2 = new ArrayList();
        new HashMap();
        if (rationalS == null) {
            arrayList2.addAll(arrayList);
            if (sizeT != null) {
                z(arrayList2, sizeT);
            }
        } else {
            Map mapV = v(arrayList);
            if (sizeT != null) {
                Iterator it = mapV.keySet().iterator();
                while (it.hasNext()) {
                    z((List) mapV.get((Rational) it.next()), sizeT);
                }
            }
            ArrayList arrayList3 = new ArrayList(mapV.keySet());
            Collections.sort(arrayList3, new n9.a(rationalS));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                for (Size size3 : (List) mapV.get((Rational) it2.next())) {
                    if (!arrayList2.contains(size3)) {
                        arrayList2.add(size3);
                    }
                }
            }
        }
        return this.p.a(z82.d(nj2Var.p()), arrayList2);
    }

    public final Rational s(fq0 fq0Var) {
        Rational rational;
        int iA = new sb2().a(this.c, this.e);
        if (iA == 0) {
            rational = this.i ? n9.a : n9.b;
        } else if (iA == 1) {
            rational = this.i ? n9.c : n9.d;
        } else {
            if (iA == 2) {
                Size sizeF = f(256);
                return new Rational(sizeF.getWidth(), sizeF.getHeight());
            }
            if (iA != 3) {
                return null;
            }
            Size sizeT = t(fq0Var);
            if (!fq0Var.z()) {
                if (sizeT != null) {
                    return new Rational(sizeT.getWidth(), sizeT.getHeight());
                }
                return null;
            }
            int iB = fq0Var.B();
            if (iB == 0) {
                rational = this.i ? n9.a : n9.b;
            } else {
                if (iB != 1) {
                    b41.c("SupportedSurfaceCombination", "Undefined target aspect ratio: " + iB);
                    return null;
                }
                rational = this.i ? n9.c : n9.d;
            }
        }
        return rational;
    }

    public final Size t(fq0 fq0Var) {
        return g(fq0Var.s(null), fq0Var.I(0));
    }

    public final List u(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iA = ((nj2) it.next()).A(0);
            if (!arrayList2.contains(Integer.valueOf(iA))) {
                arrayList2.add(Integer.valueOf(iA));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                nj2 nj2Var = (nj2) it3.next();
                if (iIntValue == nj2Var.A(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(nj2Var)));
                }
            }
        }
        return arrayList;
    }

    public final Map v(List list) {
        HashMap map = new HashMap();
        map.put(n9.a, new ArrayList());
        map.put(n9.c, new ArrayList());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = null;
            for (Rational rational2 : map.keySet()) {
                if (n9.a(size, rational2)) {
                    List list2 = (List) map.get(rational2);
                    if (!list2.contains(size)) {
                        list2.add(size);
                    }
                    rational = rational2;
                }
            }
            if (rational == null) {
                map.put(new Rational(size.getWidth(), size.getHeight()), new ArrayList(Collections.singleton(size)));
            }
        }
        return map;
    }

    public final boolean w(int i) {
        Integer num = (Integer) this.e.a(CameraCharacteristics.SENSOR_ORIENTATION);
        rn1.h(num, "Camera HAL in bad state, unable to retrieve the SENSOR_ORIENTATION");
        int iB = gn.b(i);
        Integer num2 = (Integer) this.e.a(CameraCharacteristics.LENS_FACING);
        rn1.h(num2, "Camera HAL in bad state, unable to retrieve the LENS_FACING");
        int iA = gn.a(iB, num.intValue(), 1 == num2.intValue());
        return iA == 90 || iA == 270;
    }

    public final boolean x() {
        Size size = (Size) this.e.a(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
        return size == null || size.getWidth() >= size.getHeight();
    }

    public final void y() {
        this.o.e();
        if (this.m == null) {
            i();
        } else {
            this.m = w92.a(this.m.b(), this.o.d(), this.m.d());
        }
    }

    public final void z(List list, Size size) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            int i4 = i;
            i = i3;
            if (i >= list.size()) {
                break;
            }
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() < size.getWidth() || size2.getHeight() < size.getHeight()) {
                break;
            }
            if (i4 >= 0) {
                arrayList.add((Size) list.get(i4));
            }
            i2 = i + 1;
        }
        list.removeAll(arrayList);
    }
}
