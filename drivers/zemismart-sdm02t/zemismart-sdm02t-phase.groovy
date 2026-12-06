/**
 *  Zemismart SDM02T Phase Meter — Hubitat child driver
 *  Versão: 1.0.0 — Build: 2026-12-06
 *  Autor: Ricardo Nogueira Garcia
 *  Repositório: https://github.com/rngarcia/hubitat
 *  Gostou? Buy me a beer: https://www.paypal.com/donate/?business=rngarcia%40gmail.com&currency_code=USD
 *
 *  Dispositivo filho criado pelo driver "Zemismart SDM02T 2-Phase Energy Meter"
 *  (uma perna/clamp, L1 ou L2) com o nome personalizado escolhido nas preferências
 *  do pai. Não tem comandos nem preferências: só recebe eventos do pai.
 *
 *  Changelog:
 *  v1.0.0 (2026-12-06) - RNG
 *    - Versão inicial: power, energy, voltage e amperage de uma perna
 *
 *  Licensed under the Apache License, Version 2.0
 */
metadata {
    definition(
        name: "Zemismart SDM02T Phase Meter",
        namespace: "rng",
        author: "Ricardo Nogueira Garcia",
        importUrl: "https://raw.githubusercontent.com/rngarcia/hubitat/main/drivers/zemismart-sdm02t/zemismart-sdm02t-phase.groovy"
    ) {
        capability 'PowerMeter'
        capability 'EnergyMeter'
        capability 'VoltageMeasurement'
        capability 'CurrentMeter'
        capability 'Sensor'
    }
}

// Eventos enviados pelo pai: child.parse([[name:'power', value:123, unit:'W']])
void parse(List<Map> events) {
    events?.each { Map e ->
        if (e?.name in ['power', 'energy', 'voltage', 'amperage']) sendEvent(e)
    }
}

void parse(String description) {
    log.warn "${device.displayName}: parse(String) inesperado: ${description}"
}
