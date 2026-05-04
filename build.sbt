name := """newDemoBackend3"""
organization := "com.example"

version := "1.0-SNAPSHOT"

lazy val root = (project in file(".")).enablePlugins(PlayScala)

scalaVersion := "3.3.1"


libraryDependencies ++= Seq(
	guice,
	"org.scalatestplus.play" %% "scalatestplus-play" % "7.0.2" % Test,
	"org.playframework" %% "play-slick" % "6.2.0",
	"org.playframework" %% "play-slick-evolutions" % "6.2.0",
	"org.postgresql" % "postgresql" % "42.7.10"
)

// Adds additional packages into Twirl
//TwirlKeys.templateImports += "com.example.controllers._"

// Adds additional packages into conf/routes
// play.sbt.routes.RoutesKeys.routesImport += "com.example.binders._"
