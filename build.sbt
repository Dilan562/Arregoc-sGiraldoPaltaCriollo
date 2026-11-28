ThisBuild / scalaVersion := "3.3.4"
ThisBuild / version      := "0.1.0"

lazy val root = (project in file("."))
  .settings(
    name := "ReconstruccionCadenas",
    libraryDependencies ++= Seq(
      // Colecciones paralelas (.par)
      "org.scala-lang.modules" %% "scala-parallel-collections" % "1.0.4",
      // Medición de tiempos para la evaluación comparativa
      ("com.storm-enroute" %% "scalameter-core" % "0.21").cross(CrossVersion.for3Use2_13),
      // Pruebas
      "org.scalameta" %% "munit" % "1.0.2" % Test
    ),
    fork := true
  )
