/* A user project on Scala 3.9.0. Scala 3.8+ ships a versioned `scala-library`, and the converter must compile the
 * generated code with it, not with the Scala 2.13 one (see `Versions.Scala.usesScala3Stdlib`). */

/* A cache inside the test folder, so that the converter converts the typings in each run. It compiles them with
 * Scala 3.9.0 when the local Ivy repository does not have the jar yet, for example on a new CI runner. */
Global / stDir := file("st-cache").getAbsoluteFile

lazy val testProject =
  project
    .in(file("."))
    .enablePlugins(ScalablyTypedConverterPlugin)
    .settings(
      scalaVersion := "3.9.0",
      Compile / stNpmDependencies ++= Seq(
        "escape-html" -> "1.0.3",
        "@types/escape-html" -> "1.0.4",
      ),
      stStdlib := List("es5"),
      scalaJSUseMainModuleInitializer := true,
      scalaJSLinkerConfig ~= (_.withModuleKind(ModuleKind.CommonJSModule)),
    )
