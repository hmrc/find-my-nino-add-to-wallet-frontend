import sbt.*

object AppDependencies {

  private val mongoVersion     = "2.15.0"
  private val playVersion      = "play-30"
  private val scaWrapperVersion = "6.7.0"

  val compile: Seq[ModuleID] = Seq(
    play.sbt.PlayImport.ws,
    "uk.gov.hmrc.mongo"            %% s"hmrc-mongo-$playVersion"                    % mongoVersion,
    "org.apache.xmlgraphics"        % "fop"                                         % "2.12",
    "org.apache.xmlgraphics"        % "fop-pdf-images"                              % "2.12",
    "org.typelevel"                %% "cats-core"                                   % "2.13.0",
    "uk.gov.hmrc"                  %% s"sca-wrapper-$playVersion"                   % scaWrapperVersion
  )

  val test: Seq[ModuleID] = Seq(
    "org.scalatestplus"   %% "scalacheck-1-18"                 % "3.2.19.0",
    "uk.gov.hmrc"         %% s"sca-wrapper-test-$playVersion"  % scaWrapperVersion,
    "uk.gov.hmrc.mongo"   %% s"hmrc-mongo-test-$playVersion"   % mongoVersion,
    "com.vladsch.flexmark" % "flexmark-all"                    % "0.64.8"
  ).map(_ % "test")

  def apply(): Seq[ModuleID] = compile ++ test
}
