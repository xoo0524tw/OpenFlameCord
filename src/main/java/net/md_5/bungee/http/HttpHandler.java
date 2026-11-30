package net.md_5.bungee.http;

import dev._2lstudios.flamecord.FlameCord;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.LastHttpContent;
import java.nio.charset.Charset;
import lombok.Generated;
import net.md_5.bungee.api.Callback;

public class HttpHandler extends SimpleChannelInboundHandler<HttpObject> {
   private final Callback<String> callback;
   private final StringBuilder buffer = new StringBuilder(640);

   public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
      String reason = cause.getClass().getSimpleName();
      if (FlameCord.getInstance().getFlameCordConfiguration().getAntibotFirewalledExceptions().contains(reason)) {
         FlameCord.getInstance().getAddressDataManager().getAddressData(ctx.channel().remoteAddress()).firewall(reason);
      }

      try {
         this.callback.done(null, cause);
      } finally {
         ctx.channel().pipeline().remove(this);
         ctx.channel().close();
      }

   }

   protected void channelRead0(ChannelHandlerContext ctx, HttpObject msg) throws Exception {
      if (msg instanceof HttpResponse response) {
         int responseCode = response.status().code();
         if (responseCode == HttpResponseStatus.NO_CONTENT.code()) {
            this.done(ctx);
            return;
         }

         if (responseCode != HttpResponseStatus.OK.code()) {
            throw new IllegalStateException("Expected HTTP response 200 OK, got " + String.valueOf(response.status()));
         }
      }

      if (msg instanceof HttpContent content) {
         this.buffer.append(content.content().toString(Charset.forName("UTF-8")));
         if (msg instanceof LastHttpContent) {
            this.done(ctx);
         }
      }

   }

   private void done(ChannelHandlerContext ctx) {
      try {
         this.callback.done(this.buffer.toString(), (Throwable)null);
      } finally {
         ctx.channel().pipeline().remove(this);
         ctx.channel().close();
      }

   }

   @Generated
   public HttpHandler(Callback<String> callback) {
      this.callback = callback;
   }
}
