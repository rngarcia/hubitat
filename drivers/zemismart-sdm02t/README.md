# Zemismart SDM02T Energy Meter — Hubitat driver

[![Buy me a beer](https://img.shields.io/badge/Buy%20me%20a%20beer-PayPal-f5a623?logo=paypal&logoColor=white)](https://www.paypal.com/donate/?business=rngarcia%40gmail.com&currency_code=USD)

Zigbee driver for the Zemismart SDM02T 2-phase energy meter (Tuya), built from DP sniffing: per-phase voltage, current, power and energy.

## Installation

**Hubitat Package Manager:** Install → Search by Keywords, search for `Zemismart SDM02T Energy Meter`. Or Install → From a URL with:
`https://raw.githubusercontent.com/rngarcia/hubitat/main/drivers/zemismart-sdm02t/packageManifest.json`

**Manual:** Drivers Code → New Driver → Import, paste `https://raw.githubusercontent.com/rngarcia/hubitat/main/drivers/zemismart-sdm02t/zemismart-sdm02t.groovy` and Save. Later updates use the same **Import** button.

## Custom names for L1 / L2 (v1.5.0)

Hubitat attribute names are fixed, so each leg gets its own **child device** with the name you choose:

1. Install the child driver **Zemismart SDM02T Phase Meter** (HPM installs it together with the package; manually, import `zemismart-sdm02t-phase.groovy`).
2. On the meter device, fill **Nome da perna L1** and/or **Nome da perna L2** (e.g. `Geladeira + Cervejeira`, `Rack`) and Save Preferences.
3. Each child exposes `power`, `energy`, `voltage` and `amperage` for that leg only. Clearing the name removes the child.

With **Filhos: somar importada+exportada** on (default), the child's `energy` is imported + exported of that leg and `power`/`amperage` are absolute values, which handles clamps installed backwards. The parent's L1/L2 attributes and totals are unchanged.

## Support

If this driver is useful to you, you can [buy me a beer](https://www.paypal.com/donate/?business=rngarcia%40gmail.com&currency_code=USD) 🍺.

## License

Apache License 2.0. See [LICENSE](../../LICENSE).
