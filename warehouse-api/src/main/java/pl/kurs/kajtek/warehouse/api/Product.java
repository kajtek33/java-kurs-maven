package pl.kurs.kajtek.warehouse.api;

/*
 * PRÓBA IMPORTU Z CORE DO API (PUNKT 15)
 *
 * Komunikat błędu:
 * Product.java:[2,37] package pl.kurs.kajtek.warehouse.core does not exist
 *
 * Dlaczego to dobrze:
 * core zależy od api, więc gdyby api zależało też od core, powstałaby zależność cykliczna i Maven by odmówił zbudowania projektu.
 * api zawiera tylko rekordy i interfejsy, czyli to, co serwisy obiecują, a core zawiera to, jak są zaimplementowane.
Dzięki temu api jest niezależne od modułu core i można np. podmienić implementację bez ruszania api.
 */

import java.math.BigDecimal;

public record Product(String name, BigDecimal price) {
}
