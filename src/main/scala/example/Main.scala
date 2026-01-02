package example

import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.annotations.Param
import org.openjdk.jmh.annotations.State
import org.openjdk.jmh.annotations.Scope
import org.openjdk.jmh.annotations.Setup

import scala.annotation.threadUnsafe

@State(Scope.Benchmark)
class Main {
  @Param(Array("10", "100", "1000", "10000"))
  var size: Int = 0

  var a1: Array[Byte] = compiletime.uninitialized
  var a2: Array[Byte] = compiletime.uninitialized

  @Setup
  def setup(): Unit = {
    a1 = new Array[Byte](size)
    scala.util.Random.nextBytes(a1)
    a2 = a1.clone().dropRight(1)
  }

  @Benchmark
  def new_impl: Boolean = {
    import Main.newStartsWith
    val x = a1.newStartsWith(a2)
    assert(x)
    x
  }

  @Benchmark
  def old_impl: Boolean = {
    val x = a1.startsWith(a2)
    assert(x)
    x
  }
}


object Main {
  extension [A](xs: Array[A]) {
    def newStartsWith[B >: A](that: Array[B], offset: Int = 0): Boolean = {
      val safeOffset = offset.max(0)
      val thatl = that.length
      if (thatl > xs.length - safeOffset) {
        thatl == 0
      } else if (offset >= 0 && xs.length < offset) {
        (xs, that) match {
          case (x: Array[Int], y: Array[Int]) =>
            java.util.Arrays.mismatch(x, offset, x.length, y, 0, y.length) == y.length
          case (x: Array[Double], y: Array[Double]) =>
            java.util.Arrays.mismatch(x, offset, x.length, y, 0, y.length) == y.length
          case (x: Array[Long], y: Array[Long]) =>
            java.util.Arrays.mismatch(x, offset, x.length, y, 0, y.length) == y.length
          case (x: Array[Float], y: Array[Float]) =>
            java.util.Arrays.mismatch(x, offset, x.length, y, 0, y.length) == y.length
          case (x: Array[Char], y: Array[Char]) =>
            java.util.Arrays.mismatch(x, offset, x.length, y, 0, y.length) == y.length
          case (x: Array[Byte], y: Array[Byte]) =>
            java.util.Arrays.mismatch(x, offset, x.length, y, 0, y.length) == y.length
          case (x: Array[Short], y: Array[Short]) =>
            java.util.Arrays.mismatch(x, offset, x.length, y, 0, y.length) == y.length
          case (x: Array[Boolean], y: Array[Boolean]) =>
            java.util.Arrays.mismatch(x, offset, x.length, y, 0, y.length) == y.length
          case _ =>
            // TODO
            ???
        }
      } else {
        var i = 0
        while (i < thatl) {
          if (xs(i + safeOffset) != that(i)) return false
          i += 1
        }
        true
      }
    }
  }
}
