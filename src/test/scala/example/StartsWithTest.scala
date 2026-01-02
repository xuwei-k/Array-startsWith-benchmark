package example

import org.scalacheck.*
import example.Main.newStartsWith

object StartsWithTest extends Properties("test") {
  override def overrideParameters(p: Test.Parameters): Test.Parameters = {
    p.withMinSuccessfulTests(1000000)
  }

  property("a") = Prop.forAllNoShrink { (a1: List[Int], a2: List[Int], i: Byte) =>
    try {
      a1.toArray.newStartsWith(a2.toArray, i) == a1.toArray.startsWith(a2.toArray, i)
    } catch {
      case e: Throwable =>
        e.printStackTrace()
        throw e
    }
  }
}