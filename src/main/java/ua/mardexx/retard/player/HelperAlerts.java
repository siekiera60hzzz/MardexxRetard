package ua.mardexx.retard.player;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.sound.sampled.*;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundSource;

/** Original local event WAVs and background-window desktop notices. */
final class HelperAlerts {
    static void sound(String name,float amount) {
        float volume=Minecraft.getInstance().options.getSoundSourceVolume(SoundSource.MASTER);
        if(volume<=0)return;
        Thread.ofVirtual().start(()->{
            try(var data=HelperAlerts.class.getResourceAsStream("/assets/mardexx/sounds/"+name+".wav")) {
                if(data==null)return;
                try(var original=AudioSystem.getAudioInputStream(new java.io.BufferedInputStream(data))) {
                        var clip=AudioSystem.getClip();
                        try {
                            clip.open(original);
                            if(clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                                var gain=(FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
                                float sourceGain=gain.getMinimum()+amount*(gain.getMaximum()-gain.getMinimum());
                                gain.setValue(Math.clamp(sourceGain+(float)(20*Math.log10(volume)),gain.getMinimum(),gain.getMaximum()));
                            }
                            clip.addLineListener(event->{if(event.getType()==LineEvent.Type.STOP)clip.close();});clip.start();
                        } catch(Exception e){clip.close();throw e;}
                }
            }catch(Exception e){org.slf4j.LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).debug("Helper event sound unavailable",e);}
        });
    }
    static void desktop(String message) {
        if(Minecraft.getInstance().isWindowActive() || GraphicsEnvironment.isHeadless() || !SystemTray.isSupported())return;
        EventQueue.invokeLater(()->{
            var image=new BufferedImage(16,16,BufferedImage.TYPE_INT_ARGB);var graphics=image.createGraphics();
            graphics.setColor(new Color(0xc580f4));graphics.drawString("N",3,12);graphics.dispose();
            var icon=new TrayIcon(image,ua.mardexx.retard.ClientBrand.NAME);icon.setImageAutoSize(true);
            try {SystemTray.getSystemTray().add(icon);icon.displayMessage(ua.mardexx.retard.ClientBrand.NAME,message,TrayIcon.MessageType.INFO);}
            catch(AWTException e){org.slf4j.LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).debug("Desktop notification unavailable",e);}
            finally{SystemTray.getSystemTray().remove(icon);}
        });
    }
    private HelperAlerts() {}
}
