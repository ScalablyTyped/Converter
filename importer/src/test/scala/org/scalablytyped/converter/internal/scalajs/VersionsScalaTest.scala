package org.scalablytyped.converter.internal.scalajs

import org.scalatest.funsuite.AnyFunSuite

/* The sbt plugin compiles the generated code with the Scala version of the user's project.
 * These tests pin which standard library that compiler gets for each Scala version. */
class VersionsScalaTest extends AnyFunSuite {
  private val org = "org.scala-lang"

  test("Scala 2.13 uses its own scala-library") {
    val scala = Versions.Scala("2.13.18")
    assert(!scala.usesScala3Stdlib)
    assert(scala.library == Dep.Java(org, "scala-library", "2.13.18"))
    assert(scala.dottyLibrary.isEmpty)
  }

  test("Scala 3.3 uses the Scala 2.13 scala-library and scala3-library") {
    val scala = Versions.Scala("3.3.6")
    assert(!scala.usesScala3Stdlib)
    assert(scala.library == Versions.Scala213.library)
    assert(scala.dottyLibrary.contains(Dep.Java(org, "scala3-library", "3.3.6")))
  }

  test("Scala 3.7 still uses the Scala 2.13 scala-library") {
    val scala = Versions.Scala("3.7.4")
    assert(!scala.usesScala3Stdlib)
    assert(scala.library == Versions.Scala213.library)
  }

  test("Scala 3.8 uses the scala-library of the same version") {
    val scala = Versions.Scala("3.8.4")
    assert(scala.usesScala3Stdlib)
    assert(scala.library == Dep.Java(org, "scala-library", "3.8.4"))
  }

  test("Scala 3.9.0 uses the scala-library of the same version") {
    val scala = Versions.Scala("3.9.0")
    assert(scala.usesScala3Stdlib)
    assert(scala.library == Dep.Java(org, "scala-library", "3.9.0"))
    assert(scala.dottyLibrary.contains(Dep.Java(org, "scala3-library", "3.9.0")))
    assert(scala.compiler == Dep.Scala(org, "scala3-compiler", "3.9.0"))
    assert(scala.compilerBridge.contains(Dep.Java(org, "scala3-sbt-bridge", "3.9.0")))
    assert(scala.binVersion == "3")
  }

  test("a Scala 3.10 release candidate uses the scala-library of the same version") {
    val scala = Versions.Scala("3.10.0-RC1")
    assert(scala.usesScala3Stdlib)
    assert(scala.library == Dep.Java(org, "scala-library", "3.10.0-RC1"))
  }
}
