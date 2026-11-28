# musicbrainz-ws2-client

Java clients for the [MusicBrainz Web Service v2](https://musicbrainz.org/doc/MusicBrainz_API) (`/ws/2/`), with one module per HTTP library.

Not affiliated with MetaBrainz.

## Clone

The XML bindings come from the [metabrainz/mmd-schema](https://github.com/metabrainz/mmd-schema) git submodule, so clone with it:

```
$ git clone --recurse-submodules git@github.com:jinahya/musicbrainz-ws2-client.git
```

or, in an existing clone:

```
$ git submodule update --init
```

Without it, the build fails early with a message saying so.

## Modules

| Module                                      | What                                                                     |
|---------------------------------------------|--------------------------------------------------------------------------|
| `musicbrainz-ws2-client-bom`                | Versions of all modules                                                  |
| `musicbrainz-ws2-client-brainz-mmd2-jaxb`   | `org.musicbrainz.mmd2` JAXB classes, compiled from `mmd-schema/brainz-mmd2-jaxb` |
| `musicbrainz-ws2-client-core`               | Transport-agnostic API: requests, rate limiting, User-Agent, errors      |
| `musicbrainz-ws2-client-test`               | Test kit: contract tests each transport extends                          |
| `musicbrainz-ws2-client-java-net`           | `java.net.URLConnection`                                                 |
| `musicbrainz-ws2-client-java-net-http`      | `java.net.http.HttpClient`                                               |
| `musicbrainz-ws2-client-apache-httpclient5` | Apache HttpClient 5                                                      |
| `musicbrainz-ws2-client-okhttp`             | OkHttp                                                                   |
| `musicbrainz-ws2-client-jersey`             | Jakarta REST client (Jersey)                                             |
| `musicbrainz-ws2-client-spring-resttemplate`| Spring `RestTemplate`                                                    |
| `musicbrainz-ws2-client-spring-restclient`  | Spring `RestClient`                                                      |
| `musicbrainz-ws2-client-spring-webclient`   | Spring `WebClient`                                                       |

## Updating the bindings

The submodule is pinned to a specific upstream commit. To move it:

```
$ cd mmd-schema && git fetch && git checkout <commit> && cd ..
$ mvn clean install
$ git add mmd-schema
```

## Licenses

* This project: Apache-2.0.
* `musicbrainz-ws2-client-brainz-mmd2-jaxb`: the schema is CC BY-SA 2.5 and the generated classes are LGPL, as declared upstream.
