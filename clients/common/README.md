# WEEX Common Types and Utilities for Java Connectors

[![Open Issues](https://img.shields.io/github/issues/weex-labs/weex-connector-java)](https://github.com/weex-labs/weex-connector-java/issues)
![Java Version](https://img.shields.io/badge/Java-%3E%3D11-brightgreen)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

`weex-common` is a utility module for WEEX modular connectors, providing shared configuration, signing, transport, error handling, JSON utilities, and WebSocket helpers for the Spot and Contract SDKs.

## Installation

This module is currently consumed from a repository build. From the repository root, install the shared module with:

```bash
mvn -q -f pom.xml -pl clients/common -am install
```

It can then be referenced with:

```xml
<dependency>
  <groupId>com.weex.connector.client</groupId>
  <artifactId>weex-common</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

Repository: [weex-labs/weex-connector-java](https://github.com/weex-labs/weex-connector-java)

## Features

- Shared configuration and signature models reused by both Spot and Contract connectors.
- Reusable transport, response, exception, and JSON helpers.
- Base WebSocket runtime with reconnect and subscription replay support.

## Contributing

Contributions are welcome.

1. Open an issue before making shared runtime changes.
2. Keep reusable behavior in `clients/common`.
3. Update connector README files or tests when shared behavior changes.

## License

See the [LICENSE](../../LICENSE) file for licensing details.
