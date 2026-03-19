package org.gradle.accessors.dm;

import org.gradle.api.NonNullApi;
import org.gradle.api.artifacts.MinimalExternalModuleDependency;
import org.gradle.plugin.use.PluginDependency;
import org.gradle.api.artifacts.ExternalModuleDependencyBundle;
import org.gradle.api.artifacts.MutableVersionConstraint;
import org.gradle.api.provider.Provider;
import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.ProviderFactory;
import org.gradle.api.internal.catalog.AbstractExternalDependencyFactory;
import org.gradle.api.internal.catalog.DefaultVersionCatalog;
import java.util.Map;
import org.gradle.api.internal.attributes.ImmutableAttributesFactory;
import org.gradle.api.internal.artifacts.dsl.CapabilityNotationParser;
import javax.inject.Inject;

/**
 * A catalog of dependencies accessible via the `libs` extension.
 */
@NonNullApi
public class LibrariesForLibs extends AbstractExternalDependencyFactory {

    private final AbstractExternalDependencyFactory owner = this;
    private final Bucket4jLibraryAccessors laccForBucket4jLibraryAccessors = new Bucket4jLibraryAccessors(owner);
    private final JakartaLibraryAccessors laccForJakartaLibraryAccessors = new JakartaLibraryAccessors(owner);
    private final JjwtLibraryAccessors laccForJjwtLibraryAccessors = new JjwtLibraryAccessors(owner);
    private final JsonLibraryAccessors laccForJsonLibraryAccessors = new JsonLibraryAccessors(owner);
    private final JunitLibraryAccessors laccForJunitLibraryAccessors = new JunitLibraryAccessors(owner);
    private final LogbackLibraryAccessors laccForLogbackLibraryAccessors = new LogbackLibraryAccessors(owner);
    private final MarvinLibraryAccessors laccForMarvinLibraryAccessors = new MarvinLibraryAccessors(owner);
    private final MicrometerLibraryAccessors laccForMicrometerLibraryAccessors = new MicrometerLibraryAccessors(owner);
    private final MockitoLibraryAccessors laccForMockitoLibraryAccessors = new MockitoLibraryAccessors(owner);
    private final MysqlLibraryAccessors laccForMysqlLibraryAccessors = new MysqlLibraryAccessors(owner);
    private final OpensearchLibraryAccessors laccForOpensearchLibraryAccessors = new OpensearchLibraryAccessors(owner);
    private final QuerydslLibraryAccessors laccForQuerydslLibraryAccessors = new QuerydslLibraryAccessors(owner);
    private final SpringLibraryAccessors laccForSpringLibraryAccessors = new SpringLibraryAccessors(owner);
    private final VersionAccessors vaccForVersionAccessors = new VersionAccessors(providers, config);
    private final BundleAccessors baccForBundleAccessors = new BundleAccessors(objects, providers, config, attributesFactory, capabilityNotationParser);
    private final PluginAccessors paccForPluginAccessors = new PluginAccessors(providers, config);

    @Inject
    public LibrariesForLibs(DefaultVersionCatalog config, ProviderFactory providers, ObjectFactory objects, ImmutableAttributesFactory attributesFactory, CapabilityNotationParser capabilityNotationParser) {
        super(config, providers, objects, attributesFactory, capabilityNotationParser);
    }

        /**
         * Creates a dependency provider for h2 (com.h2database:h2)
     * with no version specified
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getH2() {
            return create("h2");
    }

        /**
         * Creates a dependency provider for httpclient5 (org.apache.httpcomponents.client5:httpclient5)
     * with version '5.4.4'.
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getHttpclient5() {
            return create("httpclient5");
    }

        /**
         * Creates a dependency provider for httpcore5 (org.apache.httpcomponents.core5:httpcore5)
     * with version '5.3.4'.
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getHttpcore5() {
            return create("httpcore5");
    }

        /**
         * Creates a dependency provider for jcifs (jcifs:jcifs)
     * with version '1.3.17'.
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getJcifs() {
            return create("jcifs");
    }

        /**
         * Creates a dependency provider for lombok (org.projectlombok:lombok)
     * with versionRef 'lombok'.
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getLombok() {
            return create("lombok");
    }

        /**
         * Creates a dependency provider for springdoc (org.springdoc:springdoc-openapi-starter-webmvc-ui)
     * with version '2.8.8'.
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getSpringdoc() {
            return create("springdoc");
    }

        /**
         * Creates a dependency provider for thumbnailator (net.coobird:thumbnailator)
     * with versionRef 'thumbnailator'.
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getThumbnailator() {
            return create("thumbnailator");
    }

    /**
     * Returns the group of libraries at bucket4j
     */
    public Bucket4jLibraryAccessors getBucket4j() {
        return laccForBucket4jLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jakarta
     */
    public JakartaLibraryAccessors getJakarta() {
        return laccForJakartaLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jjwt
     */
    public JjwtLibraryAccessors getJjwt() {
        return laccForJjwtLibraryAccessors;
    }

    /**
     * Returns the group of libraries at json
     */
    public JsonLibraryAccessors getJson() {
        return laccForJsonLibraryAccessors;
    }

    /**
     * Returns the group of libraries at junit
     */
    public JunitLibraryAccessors getJunit() {
        return laccForJunitLibraryAccessors;
    }

    /**
     * Returns the group of libraries at logback
     */
    public LogbackLibraryAccessors getLogback() {
        return laccForLogbackLibraryAccessors;
    }

    /**
     * Returns the group of libraries at marvin
     */
    public MarvinLibraryAccessors getMarvin() {
        return laccForMarvinLibraryAccessors;
    }

    /**
     * Returns the group of libraries at micrometer
     */
    public MicrometerLibraryAccessors getMicrometer() {
        return laccForMicrometerLibraryAccessors;
    }

    /**
     * Returns the group of libraries at mockito
     */
    public MockitoLibraryAccessors getMockito() {
        return laccForMockitoLibraryAccessors;
    }

    /**
     * Returns the group of libraries at mysql
     */
    public MysqlLibraryAccessors getMysql() {
        return laccForMysqlLibraryAccessors;
    }

    /**
     * Returns the group of libraries at opensearch
     */
    public OpensearchLibraryAccessors getOpensearch() {
        return laccForOpensearchLibraryAccessors;
    }

    /**
     * Returns the group of libraries at querydsl
     */
    public QuerydslLibraryAccessors getQuerydsl() {
        return laccForQuerydslLibraryAccessors;
    }

    /**
     * Returns the group of libraries at spring
     */
    public SpringLibraryAccessors getSpring() {
        return laccForSpringLibraryAccessors;
    }

    /**
     * Returns the group of versions at versions
     */
    public VersionAccessors getVersions() {
        return vaccForVersionAccessors;
    }

    /**
     * Returns the group of bundles at bundles
     */
    public BundleAccessors getBundles() {
        return baccForBundleAccessors;
    }

    /**
     * Returns the group of plugins at plugins
     */
    public PluginAccessors getPlugins() {
        return paccForPluginAccessors;
    }

    public static class Bucket4jLibraryAccessors extends SubDependencyFactory {

        public Bucket4jLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (com.bucket4j:bucket4j-core)
         * with version '8.7.0'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("bucket4j.core");
        }

    }

    public static class JakartaLibraryAccessors extends SubDependencyFactory {

        public JakartaLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for annotation (jakarta.annotation:jakarta.annotation-api)
         * with no version specified
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getAnnotation() {
                return create("jakarta.annotation");
        }

            /**
             * Creates a dependency provider for persistence (jakarta.persistence:jakarta.persistence-api)
         * with no version specified
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getPersistence() {
                return create("jakarta.persistence");
        }

    }

    public static class JjwtLibraryAccessors extends SubDependencyFactory {

        public JjwtLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (io.jsonwebtoken:jjwt-api)
         * with version '0.12.3'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("jjwt.api");
        }

            /**
             * Creates a dependency provider for impl (io.jsonwebtoken:jjwt-impl)
         * with version '0.12.3'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getImpl() {
                return create("jjwt.impl");
        }

            /**
             * Creates a dependency provider for jackson (io.jsonwebtoken:jjwt-jackson)
         * with version '0.12.3'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJackson() {
                return create("jjwt.jackson");
        }

    }

    public static class JsonLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {

        public JsonLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for json (org.json:json)
         * with version '20231013'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("json");
        }

            /**
             * Creates a dependency provider for simple (com.googlecode.json-simple:json-simple)
         * with version '1.1.1'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getSimple() {
                return create("json.simple");
        }

            /**
             * Creates a dependency provider for smart (net.minidev:json-smart)
         * with version '2.4.11'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getSmart() {
                return create("json.smart");
        }

    }

    public static class JunitLibraryAccessors extends SubDependencyFactory {

        public JunitLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jupiter (org.junit.jupiter:junit-jupiter)
         * with versionRef 'junit'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJupiter() {
                return create("junit.jupiter");
        }

    }

    public static class LogbackLibraryAccessors extends SubDependencyFactory {
        private final LogbackJsonLibraryAccessors laccForLogbackJsonLibraryAccessors = new LogbackJsonLibraryAccessors(owner);

        public LogbackLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jackson (ch.qos.logback.contrib:logback-jackson)
         * with version '0.1.5'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJackson() {
                return create("logback.jackson");
        }

        /**
         * Returns the group of libraries at logback.json
         */
        public LogbackJsonLibraryAccessors getJson() {
            return laccForLogbackJsonLibraryAccessors;
        }

    }

    public static class LogbackJsonLibraryAccessors extends SubDependencyFactory {

        public LogbackJsonLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for classic (ch.qos.logback.contrib:logback-json-classic)
         * with version '0.1.5'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getClassic() {
                return create("logback.json.classic");
        }

    }

    public static class MarvinLibraryAccessors extends SubDependencyFactory {

        public MarvinLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (com.github.downgoon:marvin)
         * with version '1.5.5'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("marvin.core");
        }

            /**
             * Creates a dependency provider for plugins (com.github.downgoon:MarvinPlugins)
         * with version '1.5.5'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getPlugins() {
                return create("marvin.plugins");
        }

    }

    public static class MicrometerLibraryAccessors extends SubDependencyFactory {

        public MicrometerLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for prometheus (io.micrometer:micrometer-registry-prometheus)
         * with no version specified
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getPrometheus() {
                return create("micrometer.prometheus");
        }

    }

    public static class MockitoLibraryAccessors extends SubDependencyFactory {

        public MockitoLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.mockito:mockito-core)
         * with version '5.+'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("mockito.core");
        }

    }

    public static class MysqlLibraryAccessors extends SubDependencyFactory {

        public MysqlLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for connector (com.mysql:mysql-connector-j)
         * with version '9.3.0'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getConnector() {
                return create("mysql.connector");
        }

    }

    public static class OpensearchLibraryAccessors extends SubDependencyFactory {
        private final OpensearchRestLibraryAccessors laccForOpensearchRestLibraryAccessors = new OpensearchRestLibraryAccessors(owner);

        public OpensearchLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at opensearch.rest
         */
        public OpensearchRestLibraryAccessors getRest() {
            return laccForOpensearchRestLibraryAccessors;
        }

    }

    public static class OpensearchRestLibraryAccessors extends SubDependencyFactory {

        public OpensearchRestLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for client (org.opensearch.client:opensearch-rest-client)
         * with version '3.0.0'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getClient() {
                return create("opensearch.rest.client");
        }

    }

    public static class QuerydslLibraryAccessors extends SubDependencyFactory {

        public QuerydslLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for apt (io.github.openfeign.querydsl:querydsl-apt)
         * with versionRef 'querydsl'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApt() {
                return create("querydsl.apt");
        }

            /**
             * Creates a dependency provider for jpa (io.github.openfeign.querydsl:querydsl-jpa)
         * with versionRef 'querydsl'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJpa() {
                return create("querydsl.jpa");
        }

    }

    public static class SpringLibraryAccessors extends SubDependencyFactory {
        private final SpringBatchLibraryAccessors laccForSpringBatchLibraryAccessors = new SpringBatchLibraryAccessors(owner);
        private final SpringBootLibraryAccessors laccForSpringBootLibraryAccessors = new SpringBootLibraryAccessors(owner);

        public SpringLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for restdocs (org.springframework.restdocs:spring-restdocs-mockmvc)
         * with no version specified
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getRestdocs() {
                return create("spring.restdocs");
        }

        /**
         * Returns the group of libraries at spring.batch
         */
        public SpringBatchLibraryAccessors getBatch() {
            return laccForSpringBatchLibraryAccessors;
        }

        /**
         * Returns the group of libraries at spring.boot
         */
        public SpringBootLibraryAccessors getBoot() {
            return laccForSpringBootLibraryAccessors;
        }

    }

    public static class SpringBatchLibraryAccessors extends SubDependencyFactory {

        public SpringBatchLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for test (org.springframework.batch:spring-batch-test)
         * with no version specified
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getTest() {
                return create("spring.batch.test");
        }

    }

    public static class SpringBootLibraryAccessors extends SubDependencyFactory {
        private final SpringBootDataLibraryAccessors laccForSpringBootDataLibraryAccessors = new SpringBootDataLibraryAccessors(owner);
        private final SpringBootStarterLibraryAccessors laccForSpringBootStarterLibraryAccessors = new SpringBootStarterLibraryAccessors(owner);

        public SpringBootLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for actuator (org.springframework.boot:spring-boot-starter-actuator)
         * with versionRef 'spring.boot'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getActuator() {
                return create("spring.boot.actuator");
        }

            /**
             * Creates a dependency provider for batch (org.springframework.boot:spring-boot-starter-batch)
         * with versionRef 'spring.boot'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getBatch() {
                return create("spring.boot.batch");
        }

            /**
             * Creates a dependency provider for logging (org.springframework.boot:spring-boot-starter-logging)
         * with versionRef 'spring.boot'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getLogging() {
                return create("spring.boot.logging");
        }

            /**
             * Creates a dependency provider for validation (org.springframework.boot:spring-boot-starter-validation)
         * with versionRef 'spring.boot'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getValidation() {
                return create("spring.boot.validation");
        }

            /**
             * Creates a dependency provider for webflux (org.springframework.boot:spring-boot-starter-webflux)
         * with versionRef 'spring.boot'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getWebflux() {
                return create("spring.boot.webflux");
        }

        /**
         * Returns the group of libraries at spring.boot.data
         */
        public SpringBootDataLibraryAccessors getData() {
            return laccForSpringBootDataLibraryAccessors;
        }

        /**
         * Returns the group of libraries at spring.boot.starter
         */
        public SpringBootStarterLibraryAccessors getStarter() {
            return laccForSpringBootStarterLibraryAccessors;
        }

    }

    public static class SpringBootDataLibraryAccessors extends SubDependencyFactory {

        public SpringBootDataLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jpa (org.springframework.boot:spring-boot-starter-data-jpa)
         * with versionRef 'spring.boot'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJpa() {
                return create("spring.boot.data.jpa");
        }

    }

    public static class SpringBootStarterLibraryAccessors extends SubDependencyFactory {

        public SpringBootStarterLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for test (org.springframework.boot:spring-boot-starter-test)
         * with versionRef 'spring.boot'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getTest() {
                return create("spring.boot.starter.test");
        }

            /**
             * Creates a dependency provider for web (org.springframework.boot:spring-boot-starter-web)
         * with versionRef 'spring.boot'.
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getWeb() {
                return create("spring.boot.starter.web");
        }

    }

    public static class VersionAccessors extends VersionFactory  {

        private final QuerydslVersionAccessors vaccForQuerydslVersionAccessors = new QuerydslVersionAccessors(providers, config);
        private final SpringVersionAccessors vaccForSpringVersionAccessors = new SpringVersionAccessors(providers, config);
        public VersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: junit (5.13.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJunit() { return getVersion("junit"); }

            /**
             * Returns the version associated to this alias: lombok (1.18.24)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getLombok() { return getVersion("lombok"); }

            /**
             * Returns the version associated to this alias: thumbnailator (0.4.19)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getThumbnailator() { return getVersion("thumbnailator"); }

        /**
         * Returns the group of versions at versions.querydsl
         */
        public QuerydslVersionAccessors getQuerydsl() {
            return vaccForQuerydslVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.spring
         */
        public SpringVersionAccessors getSpring() {
            return vaccForSpringVersionAccessors;
        }

    }

    public static class QuerydslVersionAccessors extends VersionFactory  implements VersionNotationSupplier {

        public QuerydslVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the version associated to this alias: querydsl (6.11)
         * If the version is a rich version and that its not expressible as a
         * single version string, then an empty string is returned.
         * This version was declared in catalog libs.versions.toml
         */
        public Provider<String> asProvider() { return getVersion("querydsl"); }

            /**
             * Returns the version associated to this alias: querydsl.jpa (jpa)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJpa() { return getVersion("querydsl.jpa"); }

    }

    public static class SpringVersionAccessors extends VersionFactory  {

        public SpringVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: spring.boot (3.5.7)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getBoot() { return getVersion("spring.boot"); }

            /**
             * Returns the version associated to this alias: spring.dependency (1.1.7)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getDependency() { return getVersion("spring.dependency"); }

    }

    public static class BundleAccessors extends BundleFactory {

        public BundleAccessors(ObjectFactory objects, ProviderFactory providers, DefaultVersionCatalog config, ImmutableAttributesFactory attributesFactory, CapabilityNotationParser capabilityNotationParser) { super(objects, providers, config, attributesFactory, capabilityNotationParser); }

    }

    public static class PluginAccessors extends PluginFactory {
        private final SpringPluginAccessors paccForSpringPluginAccessors = new SpringPluginAccessors(providers, config);

        public PluginAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Creates a plugin provider for sentry to the plugin id 'io.sentry.jvm.gradle'
             * with version '5.1.0'.
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getSentry() { return createPlugin("sentry"); }

            /**
             * Creates a plugin provider for sonarqube to the plugin id 'org.sonarqube'
             * with version '5.1.0.4882'.
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getSonarqube() { return createPlugin("sonarqube"); }

            /**
             * Creates a plugin provider for spotless to the plugin id 'com.diffplug.spotless'
             * with version '6.13.0'.
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getSpotless() { return createPlugin("spotless"); }

        /**
         * Returns the group of plugins at plugins.spring
         */
        public SpringPluginAccessors getSpring() {
            return paccForSpringPluginAccessors;
        }

    }

    public static class SpringPluginAccessors extends PluginFactory {

        public SpringPluginAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Creates a plugin provider for spring.boot to the plugin id 'org.springframework.boot'
             * with versionRef 'spring.boot'.
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getBoot() { return createPlugin("spring.boot"); }

            /**
             * Creates a plugin provider for spring.dependency to the plugin id 'io.spring.dependency-management'
             * with versionRef 'spring.dependency'.
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getDependency() { return createPlugin("spring.dependency"); }

    }

}
