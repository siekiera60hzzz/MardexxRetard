package ua.mardexx.retard.ui;

import java.util.ArrayList;
import java.util.List;

/** Original xs: 400 ms opacity, 200 ms width; removal collapses width after opacity ends. */
final class ThemeSwatches {
    static final class Swatch {
        Themes.Theme theme;
        final UiValue fade=new UiValue(0,400),size=new UiValue(0,200);
        float x,y,width,alpha;
        boolean removed;
        Swatch(Themes.Theme theme){this.theme=theme;}
    }
    private final List<Swatch> items=new ArrayList<>();
    private float contentHeight;

    void reset(){items.clear();contentHeight=0;}
    float update(List<Themes.Theme> themes,float x,float y,float scroll) {
        for(var item:items) {
            var found=themes.stream().filter(theme->theme.name().equals(item.theme.name())).findFirst();
            item.removed=found.isEmpty();found.ifPresent(theme->item.theme=theme);
        }
        for(var theme:themes)if(items.stream().noneMatch(item->item.theme.name().equals(theme.name())))items.add(new Swatch(theme));
        for(var it=items.iterator();it.hasNext();) {
            var item=it.next();float fade=item.fade.value(item.removed?0:1);
            float size=item.size.value(!item.removed || fade>0?1:0);
            item.width=10*size;item.alpha=fade*size;
            if(item.removed && fade==0 && size==0)it.remove();
        }
        float cursor=0,row=0;
        for(var item:items) {
            // cC wraps against the animated width, keeping the original one-unit gap.
            if(cursor+1+item.width>110){row+=11;cursor=0;}
            item.x=x+cursor;item.y=y+row;cursor+=item.width+1;
        }
        contentHeight=items.isEmpty()?0:row+10;
        float actualScroll=Math.clamp(scroll,0,Math.max(0,contentHeight-20));
        for(var item:items)item.y-=actualScroll;
        return actualScroll;
    }
    List<Swatch> items(){return items;}
    float maxScroll(){return Math.max(0,contentHeight-20);}
    Themes.Theme at(float mx,float my) {
        for(var item:items)if(!item.removed && mx>=item.x && mx<item.x+item.width && my>=item.y && my<item.y+10)return item.theme;
        for(var item:items)if(!item.removed && mx>=item.x && mx<item.x+10 && my>=item.y && my<item.y+10)return item.theme;
        return null;
    }
}
