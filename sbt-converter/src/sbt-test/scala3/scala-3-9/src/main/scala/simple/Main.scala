package simple

object Main {
  def main(args: Array[String]): Unit = {
    val escaped = typings.escapeHtml.mod("<b>Scala 3.9</b>")
    println(escaped)
    assert(escaped == "&lt;b&gt;Scala 3.9&lt;/b&gt;", s"unexpected output: $escaped")
  }
}
