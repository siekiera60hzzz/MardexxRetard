package ua.mardexx.retard.visual;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.scores.DisplaySlot;
import org.joml.Matrix4f;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.ui.UiFont;
import ua.mardexx.retard.ui.VisualUi;
import java.util.*;

/** CatLean NameTags layout adapted from the supplied 26.2 build to Fabric 1.21.11.
 * OnlineUsersService badges are intentionally absent: they require CatLean's service.
 */
public final class TagsFeature {
    private static Modules.Entry module;
    private static Modules.Option names, hpMode, hpSource, armor;
    private static Modules.Option gameMode, ping, hp, distance, pops, enchants, handsOnly, potions, shulkers, owners, spawners;
    private static Modules.Option fill, outline, friendFill, friendOutline;
    private static final Map<UUID,Integer> POPS=new HashMap<>();
    private static final List<net.minecraft.core.BlockPos> SPAWNERS=new ArrayList<>();
    private record FriendButton(String name,float x,float y) {}
    private static final List<FriendButton> BUTTONS=new ArrayList<>();
    private static Object world;
    private static int ticks;
    private static final EquipmentSlot[] ARMOR={EquipmentSlot.FEET,EquipmentSlot.LEGS,EquipmentSlot.CHEST,EquipmentSlot.HEAD};
    private TagsFeature() {}
    public static void init() {
        module=Modules.implement("Tags");
        names=module.choice("catlean.nameMode","Name mode","Full","Default","Full","Semi");
        gameMode=component("gamemode","Game mode",false); ping=component("ping","Ping",false);
        hp=component("hp","Health",true); distance=component("distance","Distance",true);
        pops=component("pops","Totem pops",true); enchants=component("enchants","Enchantments",true);
        handsOnly=component("handsOnly","Only hand enchantments",false).visibleWhen(()->enchants.enabled());
        potions=component("potions","Potions",true); shulkers=component("shulkers","Shulker preview",true);
        module.group("catlean.components","Components",List.of(gameMode,ping,hp,distance,pops,enchants,handsOnly,potions,shulkers));
        owners=component("owner","Entity owners",false); spawners=component("spawners","Spawners",false);
        module.group("catlean.selection","Selection",List.of(owners,spawners));
        fill=module.color("catlean.fill","Fill color",0xff969696);
        outline=module.color("catlean.outline","Outline color",0xffffffff);
        friendFill=module.color("catlean.friendFill","Friend fill color",0xff969696);
        friendOutline=module.color("catlean.friendOutline","Friend outline color",0xff00ff00);
        armor=module.choice("catlean.armor","Armor mode","Full","None","Full","Durability");
        hpMode=module.choice("catlean.healthMode","Health mode","Number","Number","Hearts","Dots");
        hpSource=module.choice("catlean.healthSource","Health source","Entity","Entity","ScoreBoard","PlayerList");
    }
    private static Modules.Option component(String key,String label,boolean initial){return module.bool("catlean."+key,label,initial);}
    public static boolean enabled(){return module!=null && module.enabled();}
    public static boolean matchesEntity(Minecraft mc,Entity e){
        return enabled() && mc.player!=null && e instanceof Player && e.isAlive()
            && (e!=mc.player || !mc.options.getCameraType().isFirstPerson() || ThirdPersonFeature.enabled());
    }
    public static boolean hidesVanillaNameTag(Entity e){return matchesEntity(Minecraft.getInstance(),e);}
    public static void onTotemPop(Entity e){if(e instanceof Player && enabled())POPS.merge(e.getUUID(),1,Integer::sum);}
    public static void onTick(Minecraft mc){
        if(world!=mc.level){world=mc.level;POPS.clear();SPAWNERS.clear();BUTTONS.clear();ticks=0;}
        if(!enabled() || mc.level==null || mc.player==null){BUTTONS.clear();return;}
        for(Player p:mc.level.players())if(!p.isAlive())POPS.remove(p.getUUID());
        if(++ticks%20==0){
            SPAWNERS.clear();
            if(spawners.enabled()){
                int cx=mc.player.chunkPosition().x,cz=mc.player.chunkPosition().z;
                int radius=Math.min(8,mc.options.renderDistance().get());
                for(int x=cx-radius;x<=cx+radius;x++)for(int z=cz-radius;z<=cz+radius;z++)
                    if(mc.level.hasChunk(x,z))for(var be:mc.level.getChunk(x,z).getBlockEntities().values())
                        if(be instanceof SpawnerBlockEntity)SPAWNERS.add(be.getBlockPos().immutable());
            }
        }
    }
    public static void renderHud(GuiGraphics g,float partial){
        BUTTONS.clear();Minecraft mc=Minecraft.getInstance();
        if(!enabled() || mc.player==null || mc.level==null || mc.options.hideGui)return;
        Matrix4f matrix=VisualRender.createProjViewMatrix(mc,partial);
        List<Player> players=new ArrayList<>(mc.level.players());
        players.sort(Comparator.comparingDouble((Player p)->mc.player.distanceToSqr(p)).reversed());
        for(Player p:players)if(matchesEntity(mc,p)){
            var point=project(mc,matrix,p.getPosition(partial).add(0,p.getEyeHeight()+(hpMode.selected("Number")?.4:.55),0));
            if(point!=null && point.z()>=-1 && point.z()<=1)drawPlayer(g,mc,p,point.x(),point.y());
        }
        if(owners.enabled())for(Entity e:mc.level.entitiesForRendering()){
            Entity owner=e instanceof Projectile pr?pr.getOwner():e instanceof TamableAnimal pet?pet.getOwner():e instanceof net.minecraft.world.entity.animal.equine.Horse horse?horse.getOwner():null;
            if(owner!=null){var pt=project(mc,matrix,e.getPosition(partial).add(0,e.getBbHeight()+.4,0));
                if(pt!=null && pt.z()>=-1 && pt.z()<=1)plate(g,Component.literal("by "+owner.getName().getString()),pt.x(),pt.y(),false);}
        }
        if(spawners.enabled())for(var pos:SPAWNERS){
            if(!(mc.level.getBlockEntity(pos) instanceof SpawnerBlockEntity be))continue;
            var pt=project(mc,matrix,net.minecraft.world.phys.Vec3.atCenterOf(pos).add(0,1,0));
            if(pt!=null && pt.z()>=-1 && pt.z()<=1){
                Entity entity=be.getSpawner().getOrCreateDisplayEntity(mc.level,pos);
                int delay=((ua.mardexx.retard.mixin.visual.SpawnerAccess)be.getSpawner()).mardexx$spawnDelay();
                boolean loot=be.getSpawner().getSpin()==0 && be.getSpawner().getOSpin()==0 && delay==20;
                String suffix=loot?" loot!":String.format(Locale.ROOT," %.1fs",delay/20f);
                plate(g,Component.literal(entity==null?"Spawner":entity.getName().getString()+suffix),pt.x(),pt.y(),false);
            }
        }
    }
    private static VisualRender.ScreenPoint project(Minecraft mc,Matrix4f matrix,net.minecraft.world.phys.Vec3 pos){
        return VisualRender.project(pos,VisualRender.cameraPos(mc),matrix,mc.getWindow().getGuiScaledWidth(),mc.getWindow().getGuiScaledHeight());
    }
    private static UiFont font(){return UiFont.catlean(true);}
    private static float plate(GuiGraphics g,Component text,float x,float y,boolean friend){
        float width=font().width(text);
        int bg=(friend?friendFill:fill).argb();bg=(bg&0xffffff)|((int)((bg>>>24)*.75)<<24);
        VisualUi.window(g,x-width/2-2,y-13,width+4,12,3,bg,(friend?friendOutline:outline).argb());
        font().draw(g,text,x-width/2,y-13,0xffffffff);return width;
    }
    private static void drawPlayer(GuiGraphics g,Minecraft mc,Player p,float x,float y){
        boolean friend=FriendFeatures.isFriend(p.getScoreboardName());
        var label=Component.empty();var info=mc.getConnection()==null?null:mc.getConnection().getPlayerInfo(p.getUUID());
        if(gameMode.enabled())label.append(Component.literal(info==null?"[BOT] ":switch(info.getGameMode()){
            case SURVIVAL->"[S] ";case CREATIVE->"[C] ";case SPECTATOR->"[SP] ";case ADVENTURE->"[A] ";}).withStyle(ChatFormatting.GRAY));
        if(ping.enabled() && info!=null)label.append(Component.literal(info.getLatency()+"ms ").withStyle(info.getLatency()<100?ChatFormatting.GREEN:info.getLatency()<200?ChatFormatting.YELLOW:ChatFormatting.RED));
        String name=names.selected("Semi")?p.getGameProfile().name():p.getDisplayName().getString();
        name=normalizeName(name);
        if(names.selected("Default"))p.getDisplayName().visit((style,text)->{
            label.append(Component.literal(normalizeName(text)).setStyle(style));return Optional.empty();
        },net.minecraft.network.chat.Style.EMPTY);
        else label.append(Component.literal(name).withStyle(ChatFormatting.WHITE));
        float health=health(p);
        if(hp.enabled() && hpMode.selected("Number"))label.append(Component.literal(" "+roundedHealth(health)).withStyle(health>15?ChatFormatting.GREEN:health>7?ChatFormatting.YELLOW:ChatFormatting.RED));
        if(distance.enabled())label.append(Component.literal(String.format(Locale.ROOT," %.1fm",mc.player.distanceTo(p))).withStyle(ChatFormatting.GRAY));
        if(pops.enabled() && POPS.getOrDefault(p.getUUID(),0)>0)label.append(Component.literal(" -"+POPS.get(p.getUUID())).withStyle(ChatFormatting.RED));
        float width=plate(g,label,x,y,friend);
        if(mc.screen instanceof ChatScreen){
            float bx=x+width/2+5,by=y-13;
            VisualUi.window(g,bx,by,12,12,3,0xaa303030,friend?0xff00ff00:0xffffffff);
            font().draw(g,friend?"-":"+",bx+3,by,0xffffffff);BUTTONS.add(new FriendButton(p.getScoreboardName(),bx,by));
        }
        if(hp.enabled() && !hpMode.selected("Number"))healthIcons(g,p.getHealth()+p.getAbsorptionAmount(),p.getAbsorptionAmount(),x,y+1);
        if(!armor.selected("None"))gear(g,mc,p,x,y);
        float extra=potions.enabled()?effects(g,p,x,y-58):0;
        if(shulkers.enabled() && mc.screen==null){
            ItemStack held=isShulker(p.getMainHandItem())?p.getMainHandItem():p.getOffhandItem();
            if(isShulker(held))shulker(g,mc,held,x,y-99-extra);
        }
    }
    public static String normalizeName(String value){
        String from="ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘꞯʀꜱᴛᴜᴠᴡʏᴢ",to="ABCDEFGHIJKLMNOPQRSTUVWYZ";
        StringBuilder out=new StringBuilder();String stripped=ChatFormatting.stripFormatting(value);
        for(char c:(stripped==null?"":stripped).toCharArray()){int i=from.indexOf(c);out.append(i<0?c:to.charAt(i));}return out.toString();
    }
    public static String roundedHealth(float value){
        if(!Float.isFinite(value))value=1;
        return new java.math.BigDecimal(Float.toString(value)).setScale(1,java.math.RoundingMode.HALF_UP).toPlainString();
    }
    private static float health(Player p){
        float result=p.getHealth()+p.getAbsorptionAmount();
        if(!hpSource.selected("Entity")){
            var sb=p.level().getScoreboard();var obj=sb.getDisplayObjective(hpSource.selected("ScoreBoard")?DisplaySlot.BELOW_NAME:DisplaySlot.LIST);
            if(obj!=null){var score=sb.getPlayerScoreInfo(p,obj);if(score!=null)result=score.value();}
        }
        return Float.isFinite(result)?Math.max(0,result):1;
    }
    private static void gear(GuiGraphics g,Minecraft mc,Player p,float x,float y){
        List<ItemStack> items=new ArrayList<>();boolean full=armor.selected("Full");
        if(full)items.add(p.getOffhandItem());for(var slot:ARMOR)items.add(p.getItemBySlot(slot));if(full)items.add(p.getMainHandItem());
        float left=x-items.size()*9;
        for(int i=0;i<items.size();i++){
            var st=items.get(i);if(st.isEmpty())continue;float ix=left+i*18;
            if(full){g.pose().pushMatrix();try{g.pose().translate(ix,y-33);g.pose().scale(1.1f,1.1f);g.renderFakeItem(st,0,0);g.renderItemDecorations(mc.font,st,0,0);}finally{g.pose().popMatrix();}}
            else if(st.isDamageableItem()){int pct=Math.max(0,Math.round((1-st.getDamageValue()/(float)st.getMaxDamage())*100));UiFont.catlean(false).centered(g,pct+"%",ix+8,y-28,pct>50?0xff55ff55:pct>20?0xffffff55:0xffff5555);}
            if(enchants.enabled() && (!handsOnly.enabled() || full&&(i==0 || i==items.size()-1))){
                var es=st.getOrDefault(DataComponents.ENCHANTMENTS,net.minecraft.world.item.enchantment.ItemEnchantments.EMPTY);int row=0;
                for(var entry:es.entrySet()){
                    String key=entry.getKey().unwrapKey().map(k->k.identifier().getPath()).orElse("");
                    String abbr=switch(key){case "blast_protection"->"B";case "protection"->"P";case "sharpness"->"S";case "efficiency"->"E";case "unbreaking"->"U";case "power"->"PO";case "thorns"->"T";default->"";};
                    if(!abbr.isEmpty())UiFont.catlean(false).centered(g,abbr+entry.getIntValue(),ix+8,y-45-row++*8,0xffffffff);
                }
            }
        }
    }
    private static float effects(GuiGraphics g,Player p,float x,float y){
        var effects=new ArrayList<>(p.getActiveEffects());effects.sort(Comparator.reverseOrder());
        float left=x-effects.size()*12.5f;
        for(int i=0;i<effects.size();i++){
            var e=effects.get(i);float ix=left+i*25;
            String key=e.getEffect().unwrapKey().map(k->k.identifier().getPath()).orElse("empty");
            g.blitSprite(RenderPipelines.GUI_TEXTURED,Identifier.withDefaultNamespace("mob_effect/"+key),(int)ix,(int)y,18,18,0xffffffff);
            UiFont.catlean(false).centered(g,e.isInfiniteDuration()?"INF":duration(e.getDuration()),ix+9,y-8,0xffffffff);
            if(e.getAmplifier()>0)UiFont.catlean(false).centered(g,roman(e.getAmplifier()+1),ix+9,y-16,0xffffffff);
        }
        return effects.isEmpty()?0:40;
    }
    public static String duration(int ticks){int s=Math.max(0,ticks/20);return String.format(Locale.ROOT,"%d:%02d",s/60,s%60);}
    private static String roman(int n){return switch(n){case 1->"I";case 2->"II";case 3->"III";case 4->"IV";case 5->"V";default->Integer.toString(n);};}
    private static boolean isShulker(ItemStack st){return st.getItem() instanceof BlockItem b && b.getBlock() instanceof ShulkerBoxBlock;}
    private static void shulker(GuiGraphics g,Minecraft mc,ItemStack st,float x,float y){
        var contents=st.get(DataComponents.CONTAINER);if(contents==null)return;
        VisualUi.window(g,x-85,y,169,60,3,0xdd303030,0xff969696);
        var items=contents.stream().limit(27).toList();
        for(int i=0;i<items.size();i++){int ix=(int)(x-82+i%9*18),iy=(int)(y+3+i/9*18);g.renderFakeItem(items.get(i),ix,iy);g.renderItemDecorations(mc.font,items.get(i),ix,iy);}
    }
    private static void healthIcons(GuiGraphics g,float total,float absorption,float x,float y){
        float base=Math.max(0,total-absorption);int count=Math.min(40,(int)Math.ceil(total/2));
        for(int i=0;i<count;i++){
            int ix=(int)(x-44+i%10*9),iy=(int)(y+i/10*10);float remaining=total-i*2;boolean gold=i*2>=base;
            if(hpMode.selected("Dots"))VisualUi.window(g,ix+2,iy+2,5,5,2,gold?0xffffcc33:remaining>=2?0xffff5555:0xff883333,0);
            else{g.blitSprite(RenderPipelines.GUI_TEXTURED,Identifier.withDefaultNamespace("hud/heart/container"),ix,iy,9,9,0xffffffff);
                String sprite=gold?(remaining>=2?"absorbing_full":"absorbing_half"):(remaining>=2?"full":"half");
                g.blitSprite(RenderPipelines.GUI_TEXTURED,Identifier.withDefaultNamespace("hud/heart/"+sprite),ix,iy,9,9,0xffffffff);}
        }
    }
    public static boolean onMouse(int button,int action){
        Minecraft mc=Minecraft.getInstance();if(!enabled() || !(mc.screen instanceof ChatScreen) || button!=0 || action!=1)return false;
        double x=mc.mouseHandler.xpos()*mc.getWindow().getGuiScaledWidth()/mc.getWindow().getScreenWidth();
        double y=mc.mouseHandler.ypos()*mc.getWindow().getGuiScaledHeight()/mc.getWindow().getScreenHeight();
        for(var b:BUTTONS)if(x>=b.x && x<=b.x+12 && y>=b.y && y<=b.y+12){if(FriendFeatures.isFriend(b.name))FriendFeatures.removeFriend(b.name);else FriendFeatures.addFriend(b.name);return true;}return false;
    }
}
