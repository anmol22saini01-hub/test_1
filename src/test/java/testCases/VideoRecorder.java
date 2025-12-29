package testCases;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.file.Files;

import javax.imageio.ImageIO;

import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.javacv.FFmpegFrameRecorder;
import org.bytedeco.javacv.Java2DFrameConverter;

import io.qameta.allure.Allure;

public class VideoRecorder {

    private static FFmpegFrameRecorder recorder;
    private static Robot robot;
    private static Rectangle screenRect;
    private static boolean isRecording = false;

    public static void startRecording() throws Exception {

        screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
        robot = new Robot();

        File folder = new File("videos");
        if (!folder.exists()) folder.mkdirs();

        recorder = new FFmpegFrameRecorder("videos/test.mp4",
                screenRect.width, screenRect.height);
        recorder.setVideoCodec(avcodec.AV_CODEC_ID_H264);
        recorder.setFrameRate(10);
        recorder.setVideoBitrate(800000);
        recorder.start();

        isRecording = true;

        Thread thread = new Thread(() -> {
            Java2DFrameConverter converter = new Java2DFrameConverter();

            while (isRecording) {
                try {
                    BufferedImage image = robot.createScreenCapture(screenRect);
                    recorder.record(converter.convert(image));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        thread.start();
    }

    public static void stopRecordingAndAttach() throws Exception {

        isRecording = false;
        Thread.sleep(300);

        recorder.stop();
        recorder.release();

        // Attach to Allure
        File video = new File("videos/test.mp4");
        byte[] bytes = Files.readAllBytes(video.toPath());

        Allure.addAttachment(
                "Execution Video",
                "video/mp4",
                new ByteArrayInputStream(bytes),
                ".mp4"
        );
    }
}
