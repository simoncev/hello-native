ThisBuild / scalaVersion := "3.8.3"

lazy val root = (project in file("."))
  .enablePlugins(ScalaNativePlugin)   // <-- THIS is missing
  .settings(
    name := "scala-native-hello",
    idePackagePrefix := Some("com.genrep.scala"),

    // Optional but recommended config
    nativeConfig ~= { c =>
      c.withMode(scala.scalanative.build.Mode.debug)
        .withLTO(scala.scalanative.build.LTO.none)
    }
  )
