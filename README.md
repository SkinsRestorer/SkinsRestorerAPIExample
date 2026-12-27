# SkinsRestorerAPIExample

Build a Bukkit plugin that uses the SkinsRestorer API. The example compiles against the published 15.12.6 API. The 15.12.7 plugin uses the same API sources and has no separate 15.12.7 release artifact on CodeMC.

## Requirements

- JDK 25 for the build. The API JAR uses Java 25 class files. The example plugin targets Java 21.
- Maven

## Try the example

1. Run `mvn -B verify` in the repository root.
2. Install SkinsRestorer 15.12.7 and the example JAR from `target/` in a disposable Bukkit server's `plugins/` directory. The server provides the API at runtime.
3. Start the server and check that both plugins load. Join as an operator and run `/api` to see the available commands.

## Documentation

- [SkinsRestorer Developer Docs](https://skinsrestorer.net/docs/development/api)
- [SkinsRestorer JavaDocs](https://jd.skinsrestorer.net)

## Contributing and support

Read [the contribution guide](CONTRIBUTING.md) for development and review.
Use [the support guide](SUPPORT.md) for questions and issue routing.
