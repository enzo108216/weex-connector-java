# WEEX Java Connectors

[![Open Issues](https://img.shields.io/github/issues/weex-labs/weex-connector-java)](https://github.com/weex-labs/weex-connector-java/issues)
![Java Version](https://img.shields.io/badge/Java-%3E%3D11-brightgreen)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

Collection of modular, auto-generated Java connectors for WEEX APIs.

## Prerequisites

Before using the connectors, ensure you have:

- Java 11 or later
- Maven 3.8 or later

## Available Connectors

- [weex-common](./clients/common) - Shared runtime utilities for configuration, signing, transport, errors, JSON, and WebSocket support.
- [weex-spot-sdk](./clients/spot) - Spot trading connector.
- [weex-contract-sdk](./clients/contract) - Contract trading connector.

## Documentation

For detailed information, refer to:

- [WEEX Spot API Documentation](https://www.weex.com/api-doc/spot)
- [WEEX Contract API Documentation](https://www.weex.com/api-doc/contract)
- [WEEX Java Common Runtime](./clients/common/README.md)
- [WEEX Java Spot Connector](./clients/spot/README.md)
- [WEEX Java Contract Connector](./clients/contract/README.md)

Repository: [weex-labs/weex-connector-java](https://github.com/weex-labs/weex-connector-java)

Connector-specific scope notes, staging guidance, and runnable examples are documented in each client README.

## Installation

Each connector is maintained as a separate Maven module inside this repository. These modules are not published to Maven Central yet, so install them into your local Maven repository from the repository root:

```bash
mvn -q -f pom.xml install
```

The Spot and Contract connectors can then be referenced with:

```xml
<dependency>
  <groupId>com.weex.connector.client</groupId>
  <artifactId>weex-spot-sdk</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>

<dependency>
  <groupId>com.weex.connector.client</groupId>
  <artifactId>weex-contract-sdk</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

## Contributing

Since this repository contains generated SDK code, we recommend you:

1. Open an issue before proposing API surface changes or reporting generator mismatches.
2. Keep shared runtime changes in [clients/common](./clients/common).
3. Update the affected README, examples, and tests together when public behavior changes.

## Types of Signature Generator

The current WEEX Java connectors expose a single signing mode:

- `HMAC` - Use of API key, secret key, and passphrase.

```java
import com.weex.connector.client.common.ClientConfiguration;
import com.weex.connector.client.common.SignatureConfiguration;
import com.weex.connector.client.spot.rest.api.SpotRestApi;

SignatureConfiguration signatureConfiguration = new SignatureConfiguration()
        .setApiKey(System.getenv("WEEX_API_KEY"))
        .setSecretKey(System.getenv("WEEX_API_SECRET"))
        .setPassphrase(System.getenv("WEEX_API_PASSPHRASE"));

ClientConfiguration clientConfiguration = new ClientConfiguration()
        .setBaseUrl(System.getenv("WEEX_BASE_URL"));

SpotRestApi spotRestApi = new SpotRestApi(clientConfiguration, signatureConfiguration);
```

The recommended setup is still to create clients from environment variables:

```java
import com.weex.connector.client.contract.WeexContractClient;
import com.weex.connector.client.spot.WeexSpotClient;

WeexSpotClient spotClient = WeexSpotClient.fromEnv();
WeexContractClient contractClient = WeexContractClient.fromEnv();
```

## How to Use WebSocket Connection Pool

### Websocket API

The current WEEX Java connectors manage one WebSocket API connection per client instance. A public connection-pool toggle like the Binance Java connector is not exposed yet.

If you need higher concurrency, create multiple client instances and manage pooling at the application layer.

### Websocket Streams

The current WEEX Java connectors also manage one public stream connection per client instance.

If you need parallel stream consumers, create multiple client instances and manage pooling at the application layer.

## How to Use a Proxy

### REST API

The current public configuration surface does not expose dedicated REST proxy settings.

If proxy support becomes a requirement, add it through the shared runtime in [clients/common](./clients/common) and document the new configuration fields in the affected client README.

### Websocket API

The current public configuration surface does not expose dedicated WebSocket API proxy settings.

If proxy support becomes a requirement, add it through the shared runtime in [clients/common](./clients/common) and document the new configuration fields in the affected client README.

### Websocket Streams

The current public configuration surface does not expose dedicated WebSocket Streams proxy settings.

If proxy support becomes a requirement, add it through the shared runtime in [clients/common](./clients/common) and document the new configuration fields in the affected client README.

## Examples

- [WEEX Java Spot Connector](./clients/spot/README.md)
- [WEEX Java Contract Connector](./clients/contract/README.md)
- [Spot Live CLI](./clients/spot/src/main/java/com/weex/connector/client/spot/tools/LiveCli.java)
- [Contract Live CLI](./clients/contract/src/main/java/com/weex/connector/client/contract/tools/LiveCli.java)

## License

See the [LICENSE](./LICENSE) file for licensing details.
