import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;
import javax.swing.JOptionPane;

public class Sound {
final private AudioFormat audioFormat;
final private DataLine.Info dataInfo;
// Sound object constructor
public Sound(){
audioFormat = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, 44100, 16,2,4,44100,false);
dataInfo = new DataLine.Info(TargetDataLine.class, audioFormat);
    if(!AudioSystem.isLineSupported(dataInfo))
    {
      System.out.println("Not Supported");  
    }
}
// Records an audio clip and saves it to a .wav file
public void record(int filePathSlot)
{

    try(TargetDataLine targetLine = (TargetDataLine)AudioSystem.getLine(dataInfo)) {
        targetLine.open();
        
        JOptionPane.showMessageDialog(null, "Hit ok to start recording");
        targetLine.start();
        
        Thread audioRecorderThread = new Thread()
        {
            @Override public void run()
            {
                AudioInputStream recordingStream = new AudioInputStream(targetLine);
                File outputFile = new File("record" + filePathSlot + ".wav");
                try
                {
                    AudioSystem.write(recordingStream,AudioFileFormat.Type.WAVE, outputFile);
                    
                }
                catch(IOException ex)
                {
                    System.out.println(ex);
                }
                System.out.println("Stopped recording");
                
            }
        };
        audioRecorderThread.start();
        JOptionPane.showMessageDialog(null, "Hit ok to stop recording");
        targetLine.stop();
    } catch(LineUnavailableException ex)
    {
        System.out.println(ex);
    }
}
//Plays the audio file from the specified slot
public void playSound(int s)

{
    
    try
{
        int filePathSlot = s;
    File soundFile = new File("record"+filePathSlot+".wav");
    AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
    Clip audioClip = AudioSystem.getClip();
    audioClip.open(audioStream);
    audioClip.start();
    JOptionPane.showMessageDialog(null, "Hit ok to stop playback");
    audioClip.stop();
}
catch(UnsupportedAudioFileException | IOException | LineUnavailableException ex)
{
    System.out.println(ex);
}}
}