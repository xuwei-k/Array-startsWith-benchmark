scalaVersion := "3.8.0-RC5"

enablePlugins(JmhPlugin)

scalacOptions ++= Seq(
  "-deprecation"
)

libraryDependencies += "org.scalacheck" %% "scalacheck" % "1.19.0" % Test
