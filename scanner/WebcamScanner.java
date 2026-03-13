package scanner;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;

import com.google.zxing.*;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;

import javax.swing.*;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.Dimension;

import java.awt.image.BufferedImage;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class WebcamScanner {

    public static String scan() {

        Webcam webcam = null;
        JFrame window = null;

        try {

            webcam = Webcam.getDefault();

            if(webcam == null){
                JOptionPane.showMessageDialog(null,"No webcam detected");
                return null;
            }

            webcam.setViewSize(new Dimension(640,480));
            webcam.open();

            final int[] laserY = {0};

            WebcamPanel panel = new WebcamPanel(webcam){

                private static final long serialVersionUID = 1L;

                @Override
                protected void paintComponent(Graphics g){

                    super.paintComponent(g);

                    Graphics2D g2 = (Graphics2D) g;

                    int w = getWidth();
                    int h = getHeight();

                    int boxWidth = 380;
                    int boxHeight = 160;

                    int x = (w-boxWidth)/2;
                    int y = (h-boxHeight)/2;

                    // dark overlay
                    g2.setColor(new Color(0,0,0,140));
                    g2.fillRect(0,0,w,y);
                    g2.fillRect(0,y,x,boxHeight);
                    g2.fillRect(x+boxWidth,y,w-(x+boxWidth),boxHeight);
                    g2.fillRect(0,y+boxHeight,w,h-(y+boxHeight));

                    // scan box
                    g2.setColor(Color.RED);
                    g2.setStroke(new BasicStroke(3));
                    g2.drawRect(x,y,boxWidth,boxHeight);

                    // corners
                    int c = 25;
                    g2.setStroke(new BasicStroke(5));

                    g2.drawLine(x,y,x+c,y);
                    g2.drawLine(x,y,x,y+c);

                    g2.drawLine(x+boxWidth,y,x+boxWidth-c,y);
                    g2.drawLine(x+boxWidth,y,x+boxWidth,y+c);

                    g2.drawLine(x,y+boxHeight,x+c,y+boxHeight);
                    g2.drawLine(x,y+boxHeight,x,y+boxHeight-c);

                    g2.drawLine(x+boxWidth,y+boxHeight,x+boxWidth-c,y+boxHeight);
                    g2.drawLine(x+boxWidth,y+boxHeight,x+boxWidth,y+boxHeight-c);

                    // laser line
                    g2.setStroke(new BasicStroke(2));
                    g2.drawLine(x,y+laserY[0],x+boxWidth,y+laserY[0]);

                    // slower animation
                    
                    laserY[0]+=1;

                    if(laserY[0] > boxHeight)
                        laserY[0] = 0;

                    repaint();
                }
            };

            panel.setMirrored(true);

            window = new JFrame("Scan Barcode");
            window.add(panel);
            window.setSize(800,600);
            window.setLocationRelativeTo(null);
            window.setVisible(true);

            Map<DecodeHintType,Object> hints = new HashMap<>();

            hints.put(DecodeHintType.TRY_HARDER,true);

            hints.put(
                DecodeHintType.POSSIBLE_FORMATS,
                Arrays.asList(
                    BarcodeFormat.EAN_13,
                    BarcodeFormat.EAN_8,
                    BarcodeFormat.CODE_128,
                    BarcodeFormat.UPC_A
                )
            );

            MultiFormatReader reader = new MultiFormatReader();
            reader.setHints(hints);

            while(true){

                if(!window.isVisible())
                    break;

                BufferedImage image = webcam.getImage();

                if(image == null)
                    continue;

                int width = image.getWidth();
                int height = image.getHeight();

                int boxWidth = 380;
                int boxHeight = 160;

                int x = (width-boxWidth)/2;
                int y = (height-boxHeight)/2;

                BufferedImage cropped =
                        image.getSubimage(x,y,boxWidth,boxHeight);

                LuminanceSource source =
                        new BufferedImageLuminanceSource(cropped);

                BinaryBitmap bitmap =
                        new BinaryBitmap(
                                new HybridBinarizer(source)
                        );

                try{

                    Result result =
                            reader.decodeWithState(bitmap);

                    return result.getText();

                }catch(NotFoundException e){
                }

            }

        }catch(Exception e){
            e.printStackTrace();
        }
        finally{

            if(webcam!=null && webcam.isOpen())
                webcam.close();

            if(window!=null)
                window.dispose();
        }

        return null;
    }
}