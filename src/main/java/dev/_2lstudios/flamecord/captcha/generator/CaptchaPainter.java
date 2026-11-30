package dev._2lstudios.flamecord.captcha.generator;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.util.Random;

public class CaptchaPainter {
   private final int width = 128;
   private final int height = 128;
   private Color background;
   private final Random rnd;

   public CaptchaPainter() {
      this.background = Color.WHITE;
      this.rnd = new Random();
   }

   public void setBackground(Color background) {
      if (background != null) {
         this.background = background;
      }

   }

   public BufferedImage draw(Font font, Color fGround, String text) {
      if (font == null) {
         throw new IllegalArgumentException("Font can not be null.");
      } else if (fGround == null) {
         throw new IllegalArgumentException("Foreground color can not be null.");
      } else if (text != null && text.length() >= 1) {
         BufferedImage img = this.createImage();
         Graphics g = img.getGraphics();

         try {
            Graphics2D g2 = this.configureGraphics(g, font, fGround);
            this.draw(g2, text);
         } finally {
            g.dispose();
         }

         img = this.postProcess(img);
         return img;
      } else {
         throw new IllegalArgumentException("No text given.");
      }
   }

   protected BufferedImage createImage() {
      return new BufferedImage(128, 128, 5);
   }

   protected Graphics2D configureGraphics(Graphics g, Font font, Color fGround) {
      if (!(g instanceof Graphics2D g2)) {
         throw new IllegalStateException("Graphics (" + String.valueOf(g) + ") that is not an instance of Graphics2D.");
      } else {
         this.configureGraphicsQuality(g2);
         g2.setColor(fGround);
         g2.setBackground(this.background);
         g2.setFont(font);
         g2.clearRect(0, 0, 128, 128);
         return g2;
      }
   }

   protected void configureGraphicsQuality(Graphics2D g2) {
      g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      g2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g2.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
      g2.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
      g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
      g2.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
      g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
   }

   protected void draw(Graphics2D g, String text) {
      GlyphVector vector = g.getFont().createGlyphVector(g.getFontRenderContext(), text);
      this.transform(g, text, vector);
      Rectangle bounds = vector.getPixelBounds((FontRenderContext)null, 0.0F, 128.0F);
      float bw = (float)bounds.getWidth();
      float bh = (float)bounds.getHeight();
      boolean outlineEnabled = true;
      float wr = 128.0F / bw * (this.rnd.nextFloat() / 20.0F + 0.89F) * 1.0F;
      float hr = 128.0F / bh * (this.rnd.nextFloat() / 20.0F + 0.68F) * 1.0F;
      g.translate((double)((128.0F - bw * wr) / 2.0F), (double)((128.0F - bh * hr) / 2.0F));
      g.scale((double)wr, (double)hr);
      float bx = (float)bounds.getX();
      float by = (float)bounds.getY();
      g.draw(vector.getOutline(Math.signum(this.rnd.nextFloat() - 0.5F) * 1.0F * 128.0F / 200.0F - bx, Math.signum(this.rnd.nextFloat() - 0.5F) * 1.0F * 128.0F / 70.0F + 128.0F - by));
      g.drawGlyphVector(vector, -bx, 128.0F - by);
   }

   protected void transform(Graphics2D g, String text, GlyphVector v) {
      int glyphNum = v.getNumGlyphs();
      Point2D prePos = null;
      Rectangle2D preBounds = null;
      double rotateCur = (this.rnd.nextDouble() - (double)0.5F) * Math.PI / (double)8.0F;
      double rotateStep = Math.signum(rotateCur) * (this.rnd.nextDouble() * (double)3.0F * Math.PI / (double)8.0F / (double)glyphNum);
      boolean rotateEnabled = true;

      for(int fi = 0; fi < glyphNum; ++fi) {
         AffineTransform tr = AffineTransform.getRotateInstance(rotateCur);
         if (this.rnd.nextDouble() < (double)0.25F) {
            rotateStep *= (double)-1.0F;
         }

         rotateCur += rotateStep;
         v.setGlyphTransform(fi, tr);
         Point2D pos = v.getGlyphPosition(fi);
         Rectangle2D bounds = v.getGlyphVisualBounds(fi).getBounds2D();
         Point2D newPos;
         if (prePos == null) {
            newPos = new Point2D.Double(pos.getX() - bounds.getX(), pos.getY());
         } else {
            newPos = new Point2D.Double(preBounds.getMaxX() + pos.getX() - bounds.getX() - Math.min(preBounds.getWidth(), bounds.getWidth()) * (this.rnd.nextDouble() / (double)20.0F + 0.27), pos.getY());
         }

         v.setGlyphPosition(fi, newPos);
         prePos = newPos;
         preBounds = v.getGlyphVisualBounds(fi).getBounds2D();
      }

   }

   protected BufferedImage postProcess(BufferedImage img) {
      Rippler.AxisConfig vertical = new Rippler.AxisConfig(this.rnd.nextDouble() * (double)2.0F * Math.PI, ((double)1.0F + this.rnd.nextDouble() * (double)2.0F) * Math.PI, (double)img.getHeight() / (double)10.0F);
      Rippler.AxisConfig horizontal = new Rippler.AxisConfig(this.rnd.nextDouble() * (double)2.0F * Math.PI, ((double)2.0F + this.rnd.nextDouble() * (double)2.0F) * Math.PI, (double)img.getWidth() / (double)100.0F);
      Rippler op = new Rippler(vertical, horizontal);
      img = op.filter(img, this.createImage());
      float[] blurArray = new float[9];
      this.fillBlurArray(blurArray);
      ConvolveOp blur = new ConvolveOp(new Kernel(3, 3, blurArray), 1, (RenderingHints)null);
      img = blur.filter(img, this.createImage());
      return img;
   }

   protected void fillBlurArray(float[] array) {
      float sum = 0.0F;

      for(int fi = 0; fi < array.length; ++fi) {
         array[fi] = this.rnd.nextFloat();
         sum += array[fi];
      }

      for(int fi = 0; fi < array.length; ++fi) {
         array[fi] /= sum;
      }

   }
}
