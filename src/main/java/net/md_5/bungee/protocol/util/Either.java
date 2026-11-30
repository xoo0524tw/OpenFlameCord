package net.md_5.bungee.protocol.util;

import java.util.function.Function;
import lombok.Generated;

public final class Either<L, R> {
   private final L left;
   private final R right;

   public boolean isLeft() {
      return this.left != null;
   }

   public boolean isRight() {
      return this.right != null;
   }

   public static <L, R> Either<L, R> left(L left) {
      return new Either<>(left, null);
   }

   public static <L, R> Either<L, R> right(R right) {
      return new Either<>(null, right);
   }

   public L getLeftOrCompute(Function<R, L> function) {
      return (L)(this.isLeft() ? this.left : function.apply(this.right));
   }

   public R getRightOrCompute(Function<L, R> function) {
      return (R)(this.isRight() ? this.right : function.apply(this.left));
   }

   @Generated
   public L getLeft() {
      return this.left;
   }

   @Generated
   public R getRight() {
      return this.right;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Either)) {
         return false;
      } else {
         Either<?, ?> other = (Either)o;
         Object this$left = this.getLeft();
         Object other$left = other.getLeft();
         if (this$left == null) {
            if (other$left != null) {
               return false;
            }
         } else if (!this$left.equals(other$left)) {
            return false;
         }

         Object this$right = this.getRight();
         Object other$right = other.getRight();
         if (this$right == null) {
            if (other$right != null) {
               return false;
            }
         } else if (!this$right.equals(other$right)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $left = this.getLeft();
      result = result * 59 + ($left == null ? 43 : $left.hashCode());
      Object $right = this.getRight();
      result = result * 59 + ($right == null ? 43 : $right.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getLeft());
      return "Either(left=" + var10000 + ", right=" + String.valueOf(this.getRight()) + ")";
   }

   @Generated
   private Either(L left, R right) {
      this.left = left;
      this.right = right;
   }
}
