package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.facebook.common.time.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class dg2 implements Cloneable {
    static final boolean DBG = false;
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private ArrayList<ng2> mEndValuesList;
    private f mEpicenterCallback;
    private q8 mNameOverrides;
    jg2 mPropagation;
    private ArrayList<ng2> mStartValuesList;
    private static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    private static final gk1 STRAIGHT_PATH_MOTION = new a();
    private static ThreadLocal<q8> sRunningAnimators = new ThreadLocal<>();
    private String mName = getClass().getName();
    private long mStartDelay = -1;
    long mDuration = -1;
    private TimeInterpolator mInterpolator = null;
    ArrayList<Integer> mTargetIds = new ArrayList<>();
    ArrayList<View> mTargets = new ArrayList<>();
    private ArrayList<String> mTargetNames = null;
    private ArrayList<Class<?>> mTargetTypes = null;
    private ArrayList<Integer> mTargetIdExcludes = null;
    private ArrayList<View> mTargetExcludes = null;
    private ArrayList<Class<?>> mTargetTypeExcludes = null;
    private ArrayList<String> mTargetNameExcludes = null;
    private ArrayList<Integer> mTargetIdChildExcludes = null;
    private ArrayList<View> mTargetChildExcludes = null;
    private ArrayList<Class<?>> mTargetTypeChildExcludes = null;
    private og2 mStartValues = new og2();
    private og2 mEndValues = new og2();
    kg2 mParent = null;
    private int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    boolean mCanRemoveViews = false;
    ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    private int mNumInstances = 0;
    private boolean mPaused = false;
    private boolean mEnded = false;
    private ArrayList<g> mListeners = null;
    private ArrayList<Animator> mAnimators = new ArrayList<>();
    private gk1 mPathMotion = STRAIGHT_PATH_MOTION;

    public class a extends gk1 {
        @Override // defpackage.gk1
        public Path getPath(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ q8 a;

        public b(q8 q8Var) {
            this.a = q8Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.remove(animator);
            dg2.this.mCurrentAnimators.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            dg2.this.mCurrentAnimators.add(animator);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            dg2.this.end();
            animator.removeListener(this);
        }
    }

    public static class d {
        public View a;
        public String b;
        public ng2 c;
        public uo2 d;
        public dg2 e;

        public d(View view, String str, dg2 dg2Var, uo2 uo2Var, ng2 ng2Var) {
            this.a = view;
            this.b = str;
            this.c = ng2Var;
            this.d = uo2Var;
            this.e = dg2Var;
        }
    }

    public static class e {
        public static ArrayList a(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
            }
            return arrayList;
        }

        public static ArrayList b(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(obj);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    public static abstract class f {
        public abstract Rect a(dg2 dg2Var);
    }

    public interface g {
        void onTransitionCancel(dg2 dg2Var);

        void onTransitionEnd(dg2 dg2Var);

        void onTransitionPause(dg2 dg2Var);

        void onTransitionResume(dg2 dg2Var);

        void onTransitionStart(dg2 dg2Var);
    }

    public static void b(og2 og2Var, View view, ng2 ng2Var) {
        og2Var.a.put(view, ng2Var);
        int id = view.getId();
        if (id >= 0) {
            if (og2Var.b.indexOfKey(id) >= 0) {
                og2Var.b.put(id, null);
            } else {
                og2Var.b.put(id, view);
            }
        }
        String strK = tl2.K(view);
        if (strK != null) {
            if (og2Var.d.containsKey(strK)) {
                og2Var.d.put(strK, null);
            } else {
                og2Var.d.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (og2Var.c.g(itemIdAtPosition) < 0) {
                    tl2.B0(view, true);
                    og2Var.c.j(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) og2Var.c.e(itemIdAtPosition);
                if (view2 != null) {
                    tl2.B0(view2, false);
                    og2Var.c.j(itemIdAtPosition, null);
                }
            }
        }
    }

    public static boolean c(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList f(ArrayList arrayList, Object obj, boolean z) {
        return obj != null ? z ? e.a(arrayList, obj) : e.b(arrayList, obj) : arrayList;
    }

    public static q8 i() {
        q8 q8Var = sRunningAnimators.get();
        if (q8Var != null) {
            return q8Var;
        }
        q8 q8Var2 = new q8();
        sRunningAnimators.set(q8Var2);
        return q8Var2;
    }

    public static boolean j(int i) {
        return i >= 1 && i <= 4;
    }

    public static boolean k(ng2 ng2Var, ng2 ng2Var2, String str) {
        Object obj = ng2Var.a.get(str);
        Object obj2 = ng2Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public final void a(q8 q8Var, q8 q8Var2) {
        for (int i = 0; i < q8Var.size(); i++) {
            ng2 ng2Var = (ng2) q8Var.m(i);
            if (isValidTarget(ng2Var.b)) {
                this.mStartValuesList.add(ng2Var);
                this.mEndValuesList.add(null);
            }
        }
        for (int i2 = 0; i2 < q8Var2.size(); i2++) {
            ng2 ng2Var2 = (ng2) q8Var2.m(i2);
            if (isValidTarget(ng2Var2.b)) {
                this.mEndValuesList.add(ng2Var2);
                this.mStartValuesList.add(null);
            }
        }
    }

    public dg2 addListener(g gVar) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(gVar);
        return this;
    }

    public dg2 addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    public void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(getStartDelay() + animator.getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new c());
        animator.start();
    }

    public void cancel() {
        for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
            this.mCurrentAnimators.get(size).cancel();
        }
        ArrayList<g> arrayList = this.mListeners;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((g) arrayList2.get(i)).onTransitionCancel(this);
        }
    }

    public abstract void captureEndValues(ng2 ng2Var);

    public void capturePropagationValues(ng2 ng2Var) {
    }

    public abstract void captureStartValues(ng2 ng2Var);

    public void captureValues(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        q8 q8Var;
        clearValues(z);
        if ((this.mTargetIds.size() > 0 || this.mTargets.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.mTargetIds.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(this.mTargetIds.get(i).intValue());
                if (viewFindViewById != null) {
                    ng2 ng2Var = new ng2(viewFindViewById);
                    if (z) {
                        captureStartValues(ng2Var);
                    } else {
                        captureEndValues(ng2Var);
                    }
                    ng2Var.c.add(this);
                    capturePropagationValues(ng2Var);
                    if (z) {
                        b(this.mStartValues, viewFindViewById, ng2Var);
                    } else {
                        b(this.mEndValues, viewFindViewById, ng2Var);
                    }
                }
            }
            for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
                View view = this.mTargets.get(i2);
                ng2 ng2Var2 = new ng2(view);
                if (z) {
                    captureStartValues(ng2Var2);
                } else {
                    captureEndValues(ng2Var2);
                }
                ng2Var2.c.add(this);
                capturePropagationValues(ng2Var2);
                if (z) {
                    b(this.mStartValues, view, ng2Var2);
                } else {
                    b(this.mEndValues, view, ng2Var2);
                }
            }
        } else {
            d(viewGroup, z);
        }
        if (z || (q8Var = this.mNameOverrides) == null) {
            return;
        }
        int size = q8Var.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.mStartValues.d.remove((String) this.mNameOverrides.i(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.mStartValues.d.put((String) this.mNameOverrides.m(i4), view2);
            }
        }
    }

    public void clearValues(boolean z) {
        if (z) {
            this.mStartValues.a.clear();
            this.mStartValues.b.clear();
            this.mStartValues.c.a();
        } else {
            this.mEndValues.a.clear();
            this.mEndValues.b.clear();
            this.mEndValues.c.a();
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, ng2 ng2Var, ng2 ng2Var2) {
        return null;
    }

    public void createAnimators(ViewGroup viewGroup, og2 og2Var, og2 og2Var2, ArrayList<ng2> arrayList, ArrayList<ng2> arrayList2) {
        View view;
        Animator animator;
        ng2 ng2Var;
        int i;
        Animator animator2;
        ng2 ng2Var2;
        q8 q8VarI = i();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            ng2 ng2Var3 = arrayList.get(i2);
            ng2 ng2Var4 = arrayList2.get(i2);
            if (ng2Var3 != null && !ng2Var3.c.contains(this)) {
                ng2Var3 = null;
            }
            if (ng2Var4 != null && !ng2Var4.c.contains(this)) {
                ng2Var4 = null;
            }
            if ((ng2Var3 != null || ng2Var4 != null) && (ng2Var3 == null || ng2Var4 == null || isTransitionRequired(ng2Var3, ng2Var4))) {
                Animator animatorCreateAnimator = createAnimator(viewGroup, ng2Var3, ng2Var4);
                if (animatorCreateAnimator != null) {
                    if (ng2Var4 != null) {
                        View view2 = ng2Var4.b;
                        String[] transitionProperties = getTransitionProperties();
                        if (transitionProperties != null && transitionProperties.length > 0) {
                            ng2Var2 = new ng2(view2);
                            ng2 ng2Var5 = (ng2) og2Var2.a.get(view2);
                            if (ng2Var5 != null) {
                                int i3 = 0;
                                while (i3 < transitionProperties.length) {
                                    Map map = ng2Var2.a;
                                    Animator animator3 = animatorCreateAnimator;
                                    String str = transitionProperties[i3];
                                    map.put(str, ng2Var5.a.get(str));
                                    i3++;
                                    animatorCreateAnimator = animator3;
                                    transitionProperties = transitionProperties;
                                }
                            }
                            Animator animator4 = animatorCreateAnimator;
                            int size2 = q8VarI.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    animator2 = animator4;
                                    break;
                                }
                                d dVar = (d) q8VarI.get((Animator) q8VarI.i(i4));
                                if (dVar.c != null && dVar.a == view2 && dVar.b.equals(getName()) && dVar.c.equals(ng2Var2)) {
                                    animator2 = null;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            animator2 = animatorCreateAnimator;
                            ng2Var2 = null;
                        }
                        view = view2;
                        animator = animator2;
                        ng2Var = ng2Var2;
                    } else {
                        view = ng2Var3.b;
                        animator = animatorCreateAnimator;
                        ng2Var = null;
                    }
                    if (animator != null) {
                        i = size;
                        q8VarI.put(animator, new d(view, getName(), this, en2.d(viewGroup), ng2Var));
                        this.mAnimators.add(animator);
                    }
                    i2++;
                    size = i;
                }
                i = size;
                i2++;
                size = i;
            }
            i = size;
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator5 = this.mAnimators.get(sparseIntArray.keyAt(i5));
                animator5.setStartDelay((sparseIntArray.valueAt(i5) - Clock.MAX_TIME) + animator5.getStartDelay());
            }
        }
    }

    public final void d(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.mTargetIdExcludes;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.mTargetExcludes;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.mTargetTypeExcludes;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.mTargetTypeExcludes.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    ng2 ng2Var = new ng2(view);
                    if (z) {
                        captureStartValues(ng2Var);
                    } else {
                        captureEndValues(ng2Var);
                    }
                    ng2Var.c.add(this);
                    capturePropagationValues(ng2Var);
                    if (z) {
                        b(this.mStartValues, view, ng2Var);
                    } else {
                        b(this.mEndValues, view, ng2Var);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.mTargetChildExcludes;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.mTargetTypeChildExcludes;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.mTargetTypeChildExcludes.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                d(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    public final ArrayList e(ArrayList arrayList, int i, boolean z) {
        return i > 0 ? z ? e.a(arrayList, Integer.valueOf(i)) : e.b(arrayList, Integer.valueOf(i)) : arrayList;
    }

    public void end() {
        int i = this.mNumInstances - 1;
        this.mNumInstances = i;
        if (i == 0) {
            ArrayList<g> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((g) arrayList2.get(i2)).onTransitionEnd(this);
                }
            }
            for (int i3 = 0; i3 < this.mStartValues.c.m(); i3++) {
                View view = (View) this.mStartValues.c.n(i3);
                if (view != null) {
                    tl2.B0(view, false);
                }
            }
            for (int i4 = 0; i4 < this.mEndValues.c.m(); i4++) {
                View view2 = (View) this.mEndValues.c.n(i4);
                if (view2 != null) {
                    tl2.B0(view2, false);
                }
            }
            this.mEnded = true;
        }
    }

    public dg2 excludeChildren(View view, boolean z) {
        this.mTargetChildExcludes = h(this.mTargetChildExcludes, view, z);
        return this;
    }

    public dg2 excludeTarget(View view, boolean z) {
        this.mTargetExcludes = h(this.mTargetExcludes, view, z);
        return this;
    }

    public void forceToEnd(ViewGroup viewGroup) {
        q8 q8VarI = i();
        int size = q8VarI.size();
        if (viewGroup == null || size == 0) {
            return;
        }
        uo2 uo2VarD = en2.d(viewGroup);
        q8 q8Var = new q8(q8VarI);
        q8VarI.clear();
        for (int i = size - 1; i >= 0; i--) {
            d dVar = (d) q8Var.m(i);
            if (dVar.a != null && uo2VarD != null && uo2VarD.equals(dVar.d)) {
                ((Animator) q8Var.i(i)).end();
            }
        }
    }

    public final ArrayList g(ArrayList arrayList, Class cls, boolean z) {
        return cls != null ? z ? e.a(arrayList, cls) : e.b(arrayList, cls) : arrayList;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Rect getEpicenter() {
        f fVar = this.mEpicenterCallback;
        if (fVar == null) {
            return null;
        }
        return fVar.a(this);
    }

    public f getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.mEndValuesList;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.mStartValuesList;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        return r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.ng2 getMatchedTransitionValues(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            kg2 r0 = r5.mParent
            if (r0 == 0) goto L9
            ng2 r6 = r0.getMatchedTransitionValues(r6, r7)
            return r6
        L9:
            if (r7 == 0) goto Le
            java.util.ArrayList<ng2> r0 = r5.mStartValuesList
            goto L10
        Le:
            java.util.ArrayList<ng2> r0 = r5.mEndValuesList
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = 0
        L19:
            if (r3 >= r2) goto L2c
            java.lang.Object r4 = r0.get(r3)
            ng2 r4 = (defpackage.ng2) r4
            if (r4 != 0) goto L24
            return r1
        L24:
            android.view.View r4 = r4.b
            if (r4 != r6) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            r3 = -1
        L2d:
            if (r3 < 0) goto L3d
            if (r7 == 0) goto L34
            java.util.ArrayList<ng2> r6 = r5.mEndValuesList
            goto L36
        L34:
            java.util.ArrayList<ng2> r6 = r5.mStartValuesList
        L36:
            java.lang.Object r6 = r6.get(r3)
            r1 = r6
            ng2 r1 = (defpackage.ng2) r1
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg2.getMatchedTransitionValues(android.view.View, boolean):ng2");
    }

    public String getName() {
        return this.mName;
    }

    public gk1 getPathMotion() {
        return this.mPathMotion;
    }

    public jg2 getPropagation() {
        return null;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    public List<Class<?>> getTargetTypes() {
        return this.mTargetTypes;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public ng2 getTransitionValues(View view, boolean z) {
        kg2 kg2Var = this.mParent;
        if (kg2Var != null) {
            return kg2Var.getTransitionValues(view, z);
        }
        return (ng2) (z ? this.mStartValues : this.mEndValues).a.get(view);
    }

    public final ArrayList h(ArrayList arrayList, View view, boolean z) {
        return view != null ? z ? e.a(arrayList, view) : e.b(arrayList, view) : arrayList;
    }

    public boolean isTransitionRequired(ng2 ng2Var, ng2 ng2Var2) {
        if (ng2Var == null || ng2Var2 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties == null) {
            Iterator it = ng2Var.a.keySet().iterator();
            while (it.hasNext()) {
                if (k(ng2Var, ng2Var2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : transitionProperties) {
            if (!k(ng2Var, ng2Var2, str)) {
            }
        }
        return false;
        return true;
    }

    public boolean isValidTarget(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.mTargetTypeExcludes.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null && tl2.K(view) != null && this.mTargetNameExcludes.contains(tl2.K(view))) {
            return false;
        }
        if ((this.mTargetIds.size() == 0 && this.mTargets.size() == 0 && (((arrayList = this.mTargetTypes) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetNames) == null || arrayList2.isEmpty()))) || this.mTargetIds.contains(Integer.valueOf(id)) || this.mTargets.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.mTargetNames;
        if (arrayList6 != null && arrayList6.contains(tl2.K(view))) {
            return true;
        }
        if (this.mTargetTypes != null) {
            for (int i2 = 0; i2 < this.mTargetTypes.size(); i2++) {
                if (this.mTargetTypes.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void l(q8 q8Var, q8 q8Var2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) sparseArray.valueAt(i);
            if (view2 != null && isValidTarget(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i))) != null && isValidTarget(view)) {
                ng2 ng2Var = (ng2) q8Var.get(view2);
                ng2 ng2Var2 = (ng2) q8Var2.get(view);
                if (ng2Var != null && ng2Var2 != null) {
                    this.mStartValuesList.add(ng2Var);
                    this.mEndValuesList.add(ng2Var2);
                    q8Var.remove(view2);
                    q8Var2.remove(view);
                }
            }
        }
    }

    public final void m(q8 q8Var, q8 q8Var2) {
        ng2 ng2Var;
        for (int size = q8Var.size() - 1; size >= 0; size--) {
            View view = (View) q8Var.i(size);
            if (view != null && isValidTarget(view) && (ng2Var = (ng2) q8Var2.remove(view)) != null && isValidTarget(ng2Var.b)) {
                this.mStartValuesList.add((ng2) q8Var.k(size));
                this.mEndValuesList.add(ng2Var);
            }
        }
    }

    public final void n(q8 q8Var, q8 q8Var2, q41 q41Var, q41 q41Var2) {
        View view;
        int iM = q41Var.m();
        for (int i = 0; i < iM; i++) {
            View view2 = (View) q41Var.n(i);
            if (view2 != null && isValidTarget(view2) && (view = (View) q41Var2.e(q41Var.i(i))) != null && isValidTarget(view)) {
                ng2 ng2Var = (ng2) q8Var.get(view2);
                ng2 ng2Var2 = (ng2) q8Var2.get(view);
                if (ng2Var != null && ng2Var2 != null) {
                    this.mStartValuesList.add(ng2Var);
                    this.mEndValuesList.add(ng2Var2);
                    q8Var.remove(view2);
                    q8Var2.remove(view);
                }
            }
        }
    }

    public final void o(q8 q8Var, q8 q8Var2, q8 q8Var3, q8 q8Var4) {
        View view;
        int size = q8Var3.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) q8Var3.m(i);
            if (view2 != null && isValidTarget(view2) && (view = (View) q8Var4.get(q8Var3.i(i))) != null && isValidTarget(view)) {
                ng2 ng2Var = (ng2) q8Var.get(view2);
                ng2 ng2Var2 = (ng2) q8Var2.get(view);
                if (ng2Var != null && ng2Var2 != null) {
                    this.mStartValuesList.add(ng2Var);
                    this.mEndValuesList.add(ng2Var2);
                    q8Var.remove(view2);
                    q8Var2.remove(view);
                }
            }
        }
    }

    public final void p(og2 og2Var, og2 og2Var2) {
        q8 q8Var = new q8(og2Var.a);
        q8 q8Var2 = new q8(og2Var2.a);
        int i = 0;
        while (true) {
            int[] iArr = this.mMatchOrder;
            if (i >= iArr.length) {
                a(q8Var, q8Var2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                m(q8Var, q8Var2);
            } else if (i2 == 2) {
                o(q8Var, q8Var2, og2Var.d, og2Var2.d);
            } else if (i2 == 3) {
                l(q8Var, q8Var2, og2Var.b, og2Var2.b);
            } else if (i2 == 4) {
                n(q8Var, q8Var2, og2Var.c, og2Var2.c);
            }
            i++;
        }
    }

    public void pause(View view) {
        if (this.mEnded) {
            return;
        }
        for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
            a6.b(this.mCurrentAnimators.get(size));
        }
        ArrayList<g> arrayList = this.mListeners;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((g) arrayList2.get(i)).onTransitionPause(this);
            }
        }
        this.mPaused = true;
    }

    public void playTransition(ViewGroup viewGroup) {
        d dVar;
        this.mStartValuesList = new ArrayList<>();
        this.mEndValuesList = new ArrayList<>();
        p(this.mStartValues, this.mEndValues);
        q8 q8VarI = i();
        int size = q8VarI.size();
        uo2 uo2VarD = en2.d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = (Animator) q8VarI.i(i);
            if (animator != null && (dVar = (d) q8VarI.get(animator)) != null && dVar.a != null && uo2VarD.equals(dVar.d)) {
                ng2 ng2Var = dVar.c;
                View view = dVar.a;
                ng2 transitionValues = getTransitionValues(view, true);
                ng2 matchedTransitionValues = getMatchedTransitionValues(view, true);
                if (transitionValues == null && matchedTransitionValues == null) {
                    matchedTransitionValues = (ng2) this.mEndValues.a.get(view);
                }
                if ((transitionValues != null || matchedTransitionValues != null) && dVar.e.isTransitionRequired(ng2Var, matchedTransitionValues)) {
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        q8VarI.remove(animator);
                    }
                }
            }
        }
        createAnimators(viewGroup, this.mStartValues, this.mEndValues, this.mStartValuesList, this.mEndValuesList);
        runAnimators();
    }

    public final void q(Animator animator, q8 q8Var) {
        if (animator != null) {
            animator.addListener(new b(q8Var));
            animate(animator);
        }
    }

    public dg2 removeListener(g gVar) {
        ArrayList<g> arrayList = this.mListeners;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(gVar);
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
        return this;
    }

    public dg2 removeTarget(View view) {
        this.mTargets.remove(view);
        return this;
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
                    a6.c(this.mCurrentAnimators.get(size));
                }
                ArrayList<g> arrayList = this.mListeners;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                    int size2 = arrayList2.size();
                    for (int i = 0; i < size2; i++) {
                        ((g) arrayList2.get(i)).onTransitionResume(this);
                    }
                }
            }
            this.mPaused = false;
        }
    }

    public void runAnimators() {
        start();
        q8 q8VarI = i();
        Iterator<Animator> it = this.mAnimators.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (q8VarI.containsKey(next)) {
                start();
                q(next, q8VarI);
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void setCanRemoveViews(boolean z) {
        this.mCanRemoveViews = z;
    }

    public dg2 setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public void setEpicenterCallback(f fVar) {
        this.mEpicenterCallback = fVar;
    }

    public dg2 setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.mMatchOrder = DEFAULT_MATCH_ORDER;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!j(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (c(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.mMatchOrder = (int[]) iArr.clone();
    }

    public void setPathMotion(gk1 gk1Var) {
        if (gk1Var == null) {
            this.mPathMotion = STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = gk1Var;
        }
    }

    public void setPropagation(jg2 jg2Var) {
    }

    public dg2 setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    public void start() {
        if (this.mNumInstances == 0) {
            ArrayList<g> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((g) arrayList2.get(i)).onTransitionStart(this);
                }
            }
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public String toString() {
        return toString("");
    }

    public dg2 addTarget(int i) {
        if (i != 0) {
            this.mTargetIds.add(Integer.valueOf(i));
        }
        return this;
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public dg2 mo39clone() {
        try {
            dg2 dg2Var = (dg2) super.clone();
            dg2Var.mAnimators = new ArrayList<>();
            dg2Var.mStartValues = new og2();
            dg2Var.mEndValues = new og2();
            dg2Var.mStartValuesList = null;
            dg2Var.mEndValuesList = null;
            return dg2Var;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public dg2 excludeChildren(int i, boolean z) {
        this.mTargetIdChildExcludes = e(this.mTargetIdChildExcludes, i, z);
        return this;
    }

    public dg2 excludeTarget(int i, boolean z) {
        this.mTargetIdExcludes = e(this.mTargetIdExcludes, i, z);
        return this;
    }

    public dg2 removeTarget(int i) {
        if (i != 0) {
            this.mTargetIds.remove(Integer.valueOf(i));
        }
        return this;
    }

    public String toString(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.mDuration != -1) {
            str2 = str2 + "dur(" + this.mDuration + ") ";
        }
        if (this.mStartDelay != -1) {
            str2 = str2 + "dly(" + this.mStartDelay + ") ";
        }
        if (this.mInterpolator != null) {
            str2 = str2 + "interp(" + this.mInterpolator + ") ";
        }
        if (this.mTargetIds.size() <= 0 && this.mTargets.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.mTargetIds.size() > 0) {
            for (int i = 0; i < this.mTargetIds.size(); i++) {
                if (i > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.mTargetIds.get(i);
            }
        }
        if (this.mTargets.size() > 0) {
            for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.mTargets.get(i2);
            }
        }
        return str3 + ")";
    }

    public dg2 addTarget(String str) {
        if (this.mTargetNames == null) {
            this.mTargetNames = new ArrayList<>();
        }
        this.mTargetNames.add(str);
        return this;
    }

    public dg2 excludeChildren(Class<?> cls, boolean z) {
        this.mTargetTypeChildExcludes = g(this.mTargetTypeChildExcludes, cls, z);
        return this;
    }

    public dg2 excludeTarget(String str, boolean z) {
        this.mTargetNameExcludes = f(this.mTargetNameExcludes, str, z);
        return this;
    }

    public dg2 removeTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public dg2 excludeTarget(Class<?> cls, boolean z) {
        this.mTargetTypeExcludes = g(this.mTargetTypeExcludes, cls, z);
        return this;
    }

    public dg2 removeTarget(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.mTargetTypes;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public dg2 addTarget(Class<?> cls) {
        if (this.mTargetTypes == null) {
            this.mTargetTypes = new ArrayList<>();
        }
        this.mTargetTypes.add(cls);
        return this;
    }
}
