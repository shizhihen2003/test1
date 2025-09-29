package defpackage;

import android.widget.ListView;

/* loaded from: classes.dex */
public class p21 extends ha {
    public final ListView w;

    public p21(ListView listView) {
        super(listView);
        this.w = listView;
    }

    @Override // defpackage.ha
    public boolean a(int i) {
        return false;
    }

    @Override // defpackage.ha
    public boolean b(int i) {
        ListView listView = this.w;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.ha
    public void j(int i, int i2) {
        q21.b(this.w, i2);
    }
}
