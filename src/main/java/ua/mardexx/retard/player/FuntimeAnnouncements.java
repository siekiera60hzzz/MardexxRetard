package ua.mardexx.retard.player;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.*;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.player.mixin.HelperBossAccess;

/** Recovered fi/fR event points, iu mine announcements and iq ban messages. */
public final class FuntimeAnnouncements {
    public record Waypoint(String name,Vec3 position,long expiresAt,String server) {}
    public record Mine(String name,int seconds,int observedAt) {
        public int remainingSeconds(){return Math.max(0,seconds-(ticks-observedAt)/20);}
    }
    private record Task(int at,Runnable action) {}
    private static final Pattern EVENT=Pattern.compile("\\[([^]]+)].*?(-?\\d+)\\s+(-?\\d+)\\s+(-?\\d+)",Pattern.DOTALL);
    private static final Pattern TIME=Pattern.compile("(\\d+):(\\d+)");
    private static final Pattern NEXT=Pattern.compile("Следующая: (.+)");
    private static final Pattern REASON=Pattern.compile("по причине:\\s*(.+)");
    private static final UUID MINE_BAR=UUID.nameUUIDFromBytes("MardexxClientBossInfo".getBytes(StandardCharsets.UTF_8));
    private static final List<Waypoint> waypoints=new ArrayList<>();
    private static final List<Task> tasks=new ArrayList<>();
    private static Mine mine;
    private static String lastMine="";
    private static int ticks;
    public static void init() {
        ClientReceiveMessageEvents.GAME.register((message,overlay)->{if(!overlay)message(message);});
        ClientSendMessageEvents.COMMAND.register(FuntimeAnnouncements::command);
        ClientTickEvents.END_CLIENT_TICK.register(FuntimeAnnouncements::tick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler,mc)->{mine=null;lastMine="";});
    }
    public static List<Waypoint> waypoints() {
        String server=server();
        return waypoints.stream().filter(point->point.expiresAt>System.currentTimeMillis() && point.server.equals(server)).toList();
    }
    public static Mine mine(){return mine;}
    public static void coordinateEvent(String name,int x,int y,int z,String module) {
        String origin=server();later(2,()->{
            long count=waypoints.stream().filter(point->point.name.contains(name)).count();
            waypoints.add(new Waypoint(count==0?name:name+" ("+count+")",new Vec3(x,y,z),System.currentTimeMillis()+480000,origin));
            FuntimeEvents.notify(module,Component.literal("'"+name+"' spawned on server ("+x+", "+y+", "+z+") (Waypoint expires in 10 minutes)"),8000);
            HelperAlerts.sound("event",.9f);
        });
    }
    public static void namedEvent(String name,String module) {later(2,()->{FuntimeEvents.notify(module,Component.literal("'"+name+"' spawned on server "),10000);HelperAlerts.sound("event_second",.9f);});}
    private static String server(){var data=Minecraft.getInstance().getCurrentServer();return data==null?"localhost":data.ip.toLowerCase(Locale.ROOT);}
    private static void later(int delay,Runnable action){tasks.add(new Task(ticks+delay,action));}
    private static void tick(Minecraft mc) {
        ticks++;
        var due=tasks.stream().filter(task->task.at<=ticks).toList();tasks.removeAll(due);
        for(var task:due)task.action.run();
        waypoints.removeIf(point->point.expiresAt<System.currentTimeMillis());
        if(FuntimeHelper.enabled() && FuntimeHelper.MINES.enabled() && mc.level!=null)scanMine(mc);
    }
    private static void message(Component component) {
        if(!FuntimeHelper.enabled())return;
        String lower=component.getString().toLowerCase(Locale.ROOT);
        if(FuntimeHelper.autoPoint() && lower.contains("╔")) {
            if(lower.contains("появился на координатах")) {
                var matcher=EVENT.matcher(lower.replace(";","").replace("\n",""));
                if(matcher.find() && !matcher.group(1).contains("загадочный маяк")) {
                    String name=title(matcher.group(1));
                    try {
                        int x=Integer.parseInt(matcher.group(2)),y=Integer.parseInt(matcher.group(3)),z=Integer.parseInt(matcher.group(4));
                        String origin=server();
                        later(2,()->{
                            long count=waypoints.stream().filter(point->point.name.contains(name)).count();
                            String label=count==0?name:name+" ("+count+")";
                            waypoints.add(new Waypoint(label,new Vec3(x,y,z),System.currentTimeMillis()+480000,origin));
                            FuntimeEvents.notify(Component.literal("'"+name+"' spawned on server ("+x+", "+y+", "+z+") (Waypoint expires in 10 minutes)"),8000);
                            HelperAlerts.sound("event",.9f);
                        });
                    } catch(NumberFormatException ignored) {} // Malformed server text must not break packet handling.
                }
            } else if(lower.contains("/darena") || lower.contains("/warp")) {
                var matcher=EVENT.matcher(lower.replace(";"," ").replace("\n"," "));
                if(matcher.find()) {String name=title(matcher.group(1));later(2,()->{FuntimeEvents.notify(Component.literal("'"+name+"' spawned on server "),10000);HelperAlerts.sound("event_second",.9f);});}
            }
        }
        if(FuntimeHelper.BANS.enabled() && lower.trim().endsWith("забанен [подробнее]")) {
            var details=banHover(component,0);
            if(details!=null) {
                HelperAlerts.desktop(details.getString());
                FuntimeEvents.notify(details,5000);
            }
        }
    }
    static String title(String name) {
        return switch (name.toLowerCase(Locale.ROOT)) {
            case "мифическая" -> "Mythic";
            case "легендарная" -> "Legendary";
            case "обычная" -> "Common";
            case "метеорит" -> "Meteorite";
            case "загадочный маяк" -> "Mysterious Beacon";
            case "маяк убийца" -> "Killer Beacon";
            case "метеоритный дождь" -> "Meteor Shower";
            case "мистический алтарь" -> "Mystic Altar";
            case "мистический сундук" -> "Mystic Chest";
            case "вулкан" -> "Volcano";
            default -> name.isEmpty() ? name : Character.toUpperCase(name.charAt(0)) + name.substring(1);
        };
    }
    private static Component banHover(Component node,int depth) {
        if(depth>20)return null;
        if(node.getStyle().getHoverEvent() instanceof HoverEvent.ShowText hover) {
            var lines=hover.value().getSiblings();
            if(lines.size()>=4 && lines.getFirst().getString().equals("[БАН]")
                    && !(FuntimeHelper.IGNORE_AC.enabled() && lines.get(3).getString().toLowerCase(Locale.ROOT).contains("[funac]"))) {
                var text=Component.empty();for(int i=0;i<4;i++)text.append(lines.get(i));return text;
            }
        }
        for(var child:node.getSiblings()){var found=banHover(child,depth+1);if(found!=null)return found;}
        return null;
    }
    public static void disconnected(Component reason) {
        if(!FuntimeHelper.enabled() || !FuntimeHelper.SELF_BAN.enabled())return;
        String lower=reason.getString().toLowerCase(Locale.ROOT);
        if(!lower.contains("вы забанены!"))return;
        var matcher=REASON.matcher(lower);
        if(matcher.find())HelperAlerts.desktop("You were banned for: "+matcher.group(1).trim());
    }
    private static void command(String command) {
        var mc=Minecraft.getInstance();
        if(!FuntimeHelper.enabled() || !FuntimeHelper.EVENT_TIMER.enabled() || FuntimeHelper.inPvp() || mc.player==null
                || !(command.equals("hub") || command.equals("lobby")))return;
        String anarchy="";
        var objective=mc.level.getScoreboard().getDisplayObjective(net.minecraft.world.scores.DisplaySlot.SIDEBAR);
        if(objective!=null) {
            String title=objective.getDisplayName().getString();
            if(title.contains("Гриферский-") || title.contains("Анархия-"))anarchy=title.substring(title.lastIndexOf('-')+1);
        }
        final String serverNumber=anarchy;
        for(var bar:((HelperBossAccess)mc.gui.getBossOverlay()).mardexx$events().values()) {
            String digits=bar.getName().getString().replaceAll("\\D","");
            try {
                int seconds=Integer.parseInt(digits);
                if(seconds<=20 || seconds>Integer.MAX_VALUE/20)continue;
                FuntimeEvents.notify(Component.literal("Event countdown saved: "+seconds+" sec."),5000);
                later((seconds-10)*20,()->{
                    String text="Time to join the event! (Anarchy: "+serverNumber+", 10 seconds left)";
                    FuntimeEvents.notify(Component.literal(text),5000);HelperAlerts.desktop(text);HelperAlerts.sound("event",1);
                });
            } catch(NumberFormatException ignored) {}
        }
    }
    private static void scanMine(Minecraft mc) {
        String name=null,time=null;
        for(var entity:mc.level.entitiesForRendering())if(entity instanceof ArmorStand && entity.getCustomName()!=null) {
            String text=entity.getCustomName().getString();var next=NEXT.matcher(text);
            if(next.find())name=next.group(1);
            if(TIME.matcher(text).find())time=text;
        }
        if(name==null || time==null)return;
        String lower=name.toLowerCase(Locale.ROOT);
        boolean selected=lower.contains("легендарная")?FuntimeHelper.LEGENDARY_MINE.enabled():lower.contains("мифическая")?FuntimeHelper.MYTHICAL_MINE.enabled():lower.contains("обычная") && FuntimeHelper.NORMAL_MINE.enabled();
        if(!selected)return;
        var matcher=TIME.matcher(time);if(!matcher.find())return;
        int seconds;
        try {seconds=Math.addExact(Math.multiplyExact(Integer.parseInt(matcher.group(1)),60),Integer.parseInt(matcher.group(2)));}
        catch(ArithmeticException | NumberFormatException ignored){return;}
        String signature=name+":"+seconds;
        if(signature.equals(lastMine))return;
        name=title(name);
        lastMine=signature;mine=new Mine(name,seconds,ticks);
        var title=Component.literal(name+" Auto-Mine in: "+time);
        var bar=new BossEvent(MINE_BAR,title,BossEvent.BossBarColor.BLUE,BossEvent.BossBarOverlay.PROGRESS) {};
        bar.setProgress(Math.clamp(seconds/500f,0,1));mc.gui.getBossOverlay().update(ClientboundBossEventPacket.createAddPacket(bar));
        if(seconds<=5 || seconds==10 || seconds==20) {
            FuntimeEvents.notify(title,8000);if(seconds>5)HelperAlerts.desktop(title.getString());
        }
        if(seconds<=5)HelperAlerts.sound("mine",switch(seconds){case 1->.99f;case 2->.98f;case 3->.94f;case 4->.92f;default->.9f;});
    }
    private FuntimeAnnouncements() {}
}
