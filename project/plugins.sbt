addSbtPlugin("com.github.sbt" % "sbt-release" % "1.5.0")
addSbtPlugin("ch.epfl.scala" % "sbt-version-policy" % "3.3.0")
addSbtPlugin("pl.project13.scala" % "sbt-jmh" % "0.3.5")

addSbtPlugin("com.twitter" % "scrooge-sbt-plugin" % "22.12.0")
addSbtPlugin("com.gu" % "sbt-scrooge-typescript" % "4.0.2")

addDependencyTreePlugin

// Patch the build tool graph without changing published library dependencies.
dependencyOverrides += "org.codehaus.plexus" % "plexus-utils" % "3.6.1"
